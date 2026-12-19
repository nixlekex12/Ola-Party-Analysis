package com.ycloud.mediafilters;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.os.Environment;
import com.ycloud.facedetection.a;
import com.ycloud.mediacodec.VideoEncoderConfig;
import com.ycloud.mediacodec.VideoEncoderType;
import com.ycloud.mediacodec.videocodec.HardSurfaceEncoder;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.ByteBufferPool;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.base.taskexecutor.hook.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class VideoEncoderGroupFilter extends AbstractYYMediaFilter implements IEncoderListener {
    private int framecnt;
    private Bitmap mColorPaletteBitmap;
    private Canvas mColorPaletteCanvas;
    private boolean mColorPaletteInited;
    private int[] mColors;
    private boolean mDrawSTMobilePoint;
    private AtomicBoolean mEnable;
    private boolean mEnableColorTable;
    VideoEncoderConfig mEncodeCfg;
    private IEncodeFilter mEncoderFilter;
    private IEncoderListener mEncoderListener;
    String mFileNamePrefix;
    private MediaFilterContext mFilterContext;
    private AtomicBoolean mInited;
    YYMediaFilter mOutputFilter;
    private Paint mPaint;
    private boolean mRecordMode;
    private RectF mRect;
    protected int mResolutionModifyInterval;
    private int mSnapIndex;
    String mSnapShotPath;
    private ByteBufferPool mSnapshotPool;
    private Typeface mTypeface;

    public VideoEncoderGroupFilter(MediaFilterContext r4, boolean r5) {
        this.mInited = new AtomicBoolean(false);
        this.mEnable = new AtomicBoolean(false);
        this.mEncodeCfg = null;
        this.mRecordMode = false;
        this.mEnableColorTable = false;
        this.mDrawSTMobilePoint = false;
        this.mSnapshotPool = null;
        this.mOutputFilter = new YYMediaFilter();
        this.mResolutionModifyInterval = 0;
        this.mEncoderListener = null;
        this.mColorPaletteInited = false;
        this.mColorPaletteBitmap = null;
        this.mColorPaletteCanvas = null;
        this.mRect = null;
        this.mPaint = null;
        this.mTypeface = null;
        this.mColors = new int[]{-16777216, -7829368, -1, -65536, -16711936, -16776961, -256, -16711681, -65281};
        this.framecnt = 0;
        this.mSnapIndex = 0;
        this.mSnapShotPath = Environment.getExternalStorageDirectory().getPath() + "/YYImage";
        this.mFileNamePrefix = "STSnap";
        this.mFilterContext = r4;
        this.mRecordMode = r5;
    }

    static /* synthetic */ int access$000(VideoEncoderGroupFilter r0) {
        return r0.mSnapIndex;
    }

    static /* synthetic */ int access$008(VideoEncoderGroupFilter r2) {
        int r0 = r2.mSnapIndex;
        r2.mSnapIndex = r0 + 1;
        return r0;
    }

    private IEncodeFilter createEncoder(VideoEncoderConfig r3) {
        VideoEncoderType r0 = r3.mEncodeType;
        if (r0 != VideoEncoderType.HARD_ENCODER_H264) goto L9;
        if (HardSurfaceEncoder.isAvailable() == false) goto L17;
        return new H264HardwareEncoderFilter(this.mFilterContext);
    L17:
        return new X264SoftEncoderFilter(this.mFilterContext, this.mRecordMode);
    L9:
        if (r0 != VideoEncoderType.SOFT_ENCODER_X264) goto L12;
        return new X264SoftEncoderFilter(this.mFilterContext, this.mRecordMode);
    L12:
        if (r0 == VideoEncoderType.HARD_ENCODER_H265) goto L19;
        c.e(this, "[Encoder]codec type is not support, codeId=" + r3.mEncodeType);
        return null;
    L19:
        return new H265HardwareEncoderFilter(this.mFilterContext);
    }

    private void drawColorPaletteToSample(YYMediaSample r17) {
        if (r17.mTextureTarget == 3553) goto L6;
        return;
    L6:
        if (this.mColorPaletteInited == true) goto L9;
        initColorPaletteTools(r17.mEncodeWidth, r17.mEncodeHeight);
        this.mColorPaletteInited = true;
    L9:
        if (this.mDrawSTMobilePoint == false) goto L11;
        drawSTMobilePoint(r17);
    L20:
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, r17.mTextureId);
        GLUtils.texImage2D(3553, 0, this.mColorPaletteBitmap, 0);
        return;
    L11:
        int r2 = this.mColors.length;
        int r6 = r17.mEncodeWidth;
        int r7 = r17.mEncodeHeight;
        int r8 = r7 / r2;
        int r9 = (r6 / 2) + 0;
        int r10 = (r7 / r2) / 2;
        int r11 = 0;
        int r12 = 0;
    L12:
        if (r11 >= r2) goto L19;
        this.mPaint.setColor(this.mColors[r11]);
        this.mRect.set(0, r12, r6, r8);
        this.mColorPaletteCanvas.drawRect(this.mRect, this.mPaint);
        r11 = r11 + 1;
        if (r11 >= r2) goto L16;
        this.mPaint.setColor(this.mColors[r11]);
    L16:
        if (r11 != r2) goto L18;
        this.mPaint.setColor(this.mColors[0]);
    L18:
        this.mColorPaletteCanvas.drawText("0x " + this.framecnt, r9, r12 + r10, this.mPaint);
        int r3 = r17.mEncodeHeight;
        r12 = r12 + (r3 / r2);
        r8 = r8 + (r3 / r2);
        goto L12
    L19:
        this.framecnt++;
        goto L20
    }

    private void drawSTMobilePoint(YYMediaSample r5) {
        this.mColorPaletteCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
        a.m(this.mFilterContext.getAndroidContext()).g(r5.mWidth, r5.mHeight, this.mColorPaletteCanvas, this.mPaint);
    }

    private void initColorPaletteTools(int r3, int r4) {
        if (this.mColorPaletteBitmap != null) goto L6;
        this.mColorPaletteBitmap = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
    L6:
        if (this.mColorPaletteCanvas != null) goto L9;
        this.mColorPaletteCanvas = new Canvas(this.mColorPaletteBitmap);
    L9:
        if (this.mTypeface != null) goto L12;
        this.mTypeface = Typeface.create("sans", 1);
    L12:
        if (this.mPaint != null) goto L15;
        Paint r0 = new Paint();
        this.mPaint = r0;
        r0.setAntiAlias(true);
        this.mPaint.setTypeface(this.mTypeface);
        this.mPaint.setTextSize(20.0f);
    L15:
        if (this.mRect != null) goto L18;
        this.mRect = new RectF();
    L18:
        if (this.mEnableColorTable == true) goto L20;
        return;
    L20:
        if (this.mDrawSTMobilePoint == false) goto L24;
        this.mSnapshotPool = new ByteBufferPool(3, (r3 * r4) * 4);
        return;
    }

    private ByteBuffer loadImageToBuffer(YYMediaSample r12) {
        int r0 = r12.mFrameBufferId;
        if (r0 >= 0) goto L14;
        return null;
    L14:
        ByteBuffer r2 = this.mSnapshotPool.newByteBuffer();     // Catch: Throwable -> L11
        if (r2 == null) goto L9;
        r2.clear();     // Catch: Throwable -> L11
        r2.order(ByteOrder.LITTLE_ENDIAN);     // Catch: Throwable -> L11
        GLES20.glBindFramebuffer(36160, r0);     // Catch: Throwable -> L11
        GLES20.glReadPixels(0, 0, r12.mWidth, r12.mHeight, 6408, 5121, r2);     // Catch: Throwable -> L11
        GLES20.glBindFramebuffer(36160, 0);     // Catch: Throwable -> L11
        return r2;
    L9:
        c.i(IMediaFilter.TAG, "snapShot snapshotPool is empty");     // Catch: Throwable -> L11
    L13:
        return null;
    L11:
        th = move-exception;
        c.d(IMediaFilter.TAG, "snapshot error:" + th.toString());
        goto L13
    }

    private void saveToFile(final Bitmap r4) {
        f.h(new f(new AnonymousClass1(this, r4), "\u200bcom.ycloud.mediafilters.VideoEncoderGroupFilter", "com.ycloud.mediafilters.VideoEncoderGroupFilter#saveToFile"), "\u200bcom.ycloud.mediafilters.VideoEncoderGroupFilter").start();
    }

    public void adjustBitRate(int r2) {
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 == null) goto L6;
        r0.adjustBitRate(r2);
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mInited.get() == true) goto L5;
        return;
    L5:
        this.mInited.set(false);
        stopEncode();
        if (this.mEnableColorTable == true) goto L8;
        return;
    L8:
        if (this.mColorPaletteInited == false) goto L15;
        Bitmap r0 = this.mColorPaletteBitmap;
        if (r0 == null) goto L12;
        r0.recycle();
    L12:
        this.mColorPaletteBitmap = null;
        this.mColorPaletteCanvas = null;
        this.mRect = null;
        this.mPaint = null;
        this.mColorPaletteInited = false;
        return;
    }

    public AbstractYYMediaFilter getOutputFilter() {
        return this.mOutputFilter;
    }

    public void init() {
        if (this.mInited.get() == false) goto L5;
        return;
    L5:
        this.mInited.set(true);
    }

    public boolean isEnable() {
        return this.mEnable.get();
    }

    @Override // com.ycloud.mediafilters.IEncoderListener
    public void onEncodeEncParam(String r2) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeEncParam(r2);
        return;
    }

    @Override // com.ycloud.mediafilters.IEncoderListener
    public void onEncodeFirstFrame() {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeFirstFrame();
        return;
    }

    @Override // com.ycloud.mediafilters.IEncoderListener
    public void onEncodeFrameData(byte[] r1, int r2, long r3, long r5, int r7, VideoEncoderType r8) {
    }

    @Override // com.ycloud.mediafilters.IEncoderListener
    public void onEncodeResolution(int r2, int r3) {
        IEncoderListener r0 = this.mEncoderListener;
        if (r0 == null) goto L6;
        r0.onEncodeResolution(r2, r3);
        return;
    }

    @Override // com.ycloud.mediafilters.IEncoderListener
    public void onEncodeStat(int r1, int r2) {
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r2, Object r3) {
        if (this.mInited.get() == true) goto L5;
    L13:
        return false;
    L5:
        if (this.mEnable.get() == false) goto L13;
        if (r2.mDeliverToEncoder == false) goto L13;
        if (this.mEnableColorTable == false) goto L12;
        drawColorPaletteToSample(r2);
    L12:
        c.b(this, "[Encoder]encoder: processMediaSample");
        deliverToDownStream(r2);
        goto L13
    }

    public void requestSyncFrame() {
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 == null) goto L6;
        r0.requestSyncFrame();
        return;
    }

    public void setEncoderListener(IEncoderListener r1) {
        this.mEncoderListener = r1;
    }

    public void setNetworkBitrateSuggest(int r1) {
    }

    public boolean startEncode(VideoEncoderConfig r7) {
        this.mEncodeCfg = new VideoEncoderConfig(r7);
        IEncodeFilter r0 = createEncoder(r7);
        if (r0 != null) goto L6;
        c.e(this, "[Encoder]no encoder match the encoderConfig:" + r7.toString());
        return false;
    L6:
        int r2 = 0;
    L7:
        int r3 = r2 + 1;
        if (r2 >= 3) goto L13;
        if (r0.startEncode() == true) goto L11;
        c.j(this, "[Encoder]startEncode failed");
        r0.stopEncode();
        r0.deInit();
        r2 = r3;
        goto L7
    L11:
        c.j(this, "[Encoder]startEncode success");
        boolean r4 = true;
    L15:
        if (r4 == false) goto L17;
    L23:
        if (r0 == null) goto L26;
        this.mEncoderFilter = r0;
        addDownStream(r0);
        this.mEncoderFilter.addDownStream(this.mOutputFilter);
        this.mEncoderFilter.setEncoderListener(this);
        r0.getEncoderFilterType();
        this.mEnable.set(true);
        c.j(this, "[Encoder]startEncode encoderConfig:" + r7.toString());
        return true;
    L26:
        return false;
    L17:
        if (r0.getEncoderFilterType() != VideoEncoderType.HARD_ENCODER_H264) goto L22;
        r0 = new X264SoftEncoderFilter(this.mFilterContext, this.mRecordMode);
        if (r0.startEncode() == false) goto L21;
        c.j(this, "[Encoder]hardware h264 encoder switch to software 264 encoder succeed!!");
        goto L23
    L21:
        c.j(this, "[Encoder]hardware h264 encoder switch to software 264 encoder fail!!");
    L22:
        r0 = null;
        goto L23
    L13:
        r4 = false;
        goto L15
    }

    public void stopEncode() {
        c.j(this, "[Encoder]stopEncode");
        this.mEnable.set(false);
        IEncodeFilter r0 = this.mEncoderFilter;
        if (r0 == null) goto L6;
        r0.setEncoderListener(null);
        this.mEncoderFilter.stopEncode();
        this.mEncoderFilter.removeAllDownStream();
        removeDownStream(this.mEncoderFilter);
        this.mEncoderFilter.deInit();
        this.mEncoderFilter = null;
        return;
    }
}
