package com.ycloud.mediafilters;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ycloud.api.common.g;
import com.ycloud.api.config.AspectRatioType;
import com.ycloud.api.videorecord.c;
import com.ycloud.api.videorecord.f;
import com.ycloud.toolbox.gles.b;
import com.ycloud.toolbox.gles.model.a;
import com.ycloud.toolbox.gles.utils.d;
import com.ycloud.toolbox.gles.utils.e;
import com.ycloud.toolbox.video.VideoModeUtils;
import com.ycloud.ymrmodel.YYMediaSample;
import com.yy.base.taskexecutor.hook.h;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class PreviewFilter extends AbstractYYMediaFilter {
    private boolean bEffect;
    private AspectRatioType mAspect;
    private c mAspectRatioListener;
    private int mClipHeight;
    private int mClipWidth;
    private int mCurrentHeight;
    private int mCurrentWidht;
    private int mCurrentXOffset;
    private int mCurrentYOffset;
    private final AspectRatioType mDefaultAspect;
    private int mEffectStep;
    private MediaFilterContext mFilterContext;
    private e mFrameBuffer;
    private AtomicBoolean mInited;
    private int mInputHeight;
    private int mInputWidth;
    private int mLastHeight;
    private boolean mLastTimerState;
    private int mLastWidth;
    private int mLastXOffset;
    private int mLastYOffset;
    private YYMediaSample mLastYYMediaSample;
    private boolean mPreviewFlipX;
    private com.ycloud.toolbox.gles.render.e mPreviewRenderer;
    private f mPreviewSnapshotListener;
    private boolean mPreviewStart;
    private b mPreviewWindowSurface;
    private ExecutorService mSingleThreadExecutor;
    private int mSurfaceHeight;
    private a mSurfaceObjectInfo;
    public AtomicBoolean mSurfaceValid;
    private int mSurfaceWidth;
    private int mTargetHeight;
    private int mTargetWidth;
    private int mTargetXOffset;
    private int mTargetYOffset;
    private Timer mTimer;
    private boolean mTimerStop;
    private TimerTask mTimerTask;
    private VideoModeUtils.VideoMode mVideoMode;
    private int mViewHeight;
    private int mViewWidth;
    private int mViewX;
    private int mViewY;
    private int mXOffset;
    private int mYOffset;

    /* JADX INFO: renamed from: com.ycloud.mediafilters.PreviewFilter$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$ycloud$api$config$AspectRatioType = null;

        static {
            int[] r0 = new int[AspectRatioType.values().length];
            $SwitchMap$com$ycloud$api$config$AspectRatioType = r0;
            r0[AspectRatioType.ASPECT_RATIO_1_1.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            $SwitchMap$com$ycloud$api$config$AspectRatioType[AspectRatioType.ASPECT_RATIO_16_9.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            $SwitchMap$com$ycloud$api$config$AspectRatioType[AspectRatioType.ASPECT_RATIO_4_3.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    public PreviewFilter(MediaFilterContext r4) {
        AspectRatioType r0 = AspectRatioType.ASPECT_RATIO_4_3;
        this.mDefaultAspect = r0;
        this.mSurfaceValid = new AtomicBoolean(false);
        this.mInited = new AtomicBoolean(false);
        this.mSurfaceObjectInfo = null;
        this.mPreviewWindowSurface = null;
        this.mPreviewRenderer = null;
        this.mViewWidth = 0;
        this.mViewHeight = 0;
        this.mViewX = 0;
        this.mViewY = 0;
        this.mSurfaceWidth = 0;
        this.mSurfaceHeight = 0;
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
        this.mPreviewStart = false;
        this.mAspect = r0;
        this.mAspectRatioListener = null;
        this.mTargetWidth = 0;
        this.mTargetHeight = 0;
        this.mCurrentWidht = 0;
        this.mCurrentHeight = 0;
        this.mLastWidth = 0;
        this.mLastHeight = 0;
        this.mTargetXOffset = 0;
        this.mTargetYOffset = 0;
        this.mCurrentXOffset = 0;
        this.mCurrentYOffset = 0;
        this.mLastXOffset = 0;
        this.mLastYOffset = 0;
        this.mEffectStep = 8;
        this.mTimer = null;
        this.mTimerTask = null;
        this.mTimerStop = true;
        this.mLastTimerState = true;
        this.mPreviewSnapshotListener = null;
        this.mXOffset = 0;
        this.mYOffset = 0;
        this.mSingleThreadExecutor = null;
        this.bEffect = true;
        this.mPreviewFlipX = false;
        this.mVideoMode = VideoModeUtils.VideoMode.AspectFill;
        this.mFilterContext = r4;
    }

    static /* synthetic */ boolean access$000(PreviewFilter r0) {
        return r0.mTimerStop;
    }

    static /* synthetic */ void access$100(PreviewFilter r0) {
        r0.updataAspectRatio();
    }

    static /* synthetic */ void access$200(PreviewFilter r0, a r1) {
        r0.handleSurfaceChanged(r1);
    }

    static /* synthetic */ void access$300(PreviewFilter r0) {
        r0.handleSurfaceDestroy();
    }

    static /* synthetic */ void access$400(PreviewFilter r0, int r1, String r2) {
        r0.notifyResult(r1, r2);
    }

    private boolean checkClipRatioChanged(int r3, int r4, int r5, int r6) {
        if (this.mInputWidth == r3) goto L5;
    L12:
        com.ycloud.toolbox.log.c.j(this, "[View]inputWidth:" + r3 + " inputHeight:" + r4 + " clipWidth:" + r5 + " clipHeight:" + r6);
        this.mInputWidth = r3;
        this.mInputHeight = r4;
        this.mClipWidth = r5;
        this.mClipHeight = r6;
        return true;
    L5:
        if (this.mInputHeight != r4) goto L12;
        if (this.mClipWidth != r5) goto L12;
        if (this.mClipHeight != r6) goto L12;
        return false;
    }

    private boolean checkSurfaceValid(a r4) {
        boolean r0 = false;
        if (r4 == null) goto L12;
        Object r1 = r4.a;
        if ((r1 instanceof Surface) == false) goto L8;
        r0 = ((Surface) r1).isValid();
    L10:
        if (r0 == true) goto L12;
        com.ycloud.toolbox.log.c.v("PreviewFilter", "previewFilter surface inValid :" + r4.a + " w = " + r4.b + " h = " + r4.c);
        goto L12
    L8:
        if ((r1 instanceof SurfaceHolder) == false) goto L10;
        r0 = ((SurfaceHolder) r1).getSurface().isValid();
    L12:
        return r0;
    }

    private Bitmap getLastBitmapFromTexture(int r15, int r16, boolean r17, AspectRatioType r18) {
        YYMediaSample r0 = this.mLastYYMediaSample;
        if (r0 == null) goto L20;
        int r2 = r0.mTextureId;
        if (r2 < 0) goto L23;
        int r3 = r0.mWidth;
        int r1 = r0.mHeight;
        if (r2 == (-1)) goto L21;
        if (r3 == 0) goto L22;
        if (r1 == 0) goto L24;
        d.a("begin get last bitmap ");
        e r4 = new e(r2);
        r4.a();
        ByteBuffer r5 = ByteBuffer.allocateDirect((r3 * r1) * 4);
        r5.order(ByteOrder.nativeOrder());
        GLES20.glReadPixels(0, 0, r3, r1, 6408, 5121, r5);
        d.a("glReadPixels ");
        Bitmap r6 = Bitmap.createBitmap(r3, r1, Bitmap.Config.ARGB_8888);
        if (r6 == null) goto L15;
        r6.copyPixelsFromBuffer(r5);
    L15:
        r4.l();
        r4.d();
        d.a("end get last bitmap ");
        if (r6 != null) goto L19;
        return null;
    L19:
        return getMirrorBitmap(r6, r15, r16, r17, r18);
    L24:
        return null;
    L22:
        return null;
    L21:
        return null;
    L23:
        return null;
    L20:
        return null;
    }

    private Bitmap getMirrorBitmap(Bitmap r10, int r11, int r12, boolean r13, AspectRatioType r14) {
        int r0 = r10.getWidth();
        int r1 = r10.getHeight();
        Matrix r7 = new Matrix();
        if (r13 == false) goto L5;
        r7.preScale(-1.0f, 1.0f);
    L5:
        Rect r15 = com.ycloud.toolbox.image.b.a(r0, r1, r14);
        r7.postScale(r11 / (r15.right - r15.left), r12 / (r15.bottom - r15.top));
        int r3 = r15.left;
        int r4 = r15.top;
        Bitmap r16 = Bitmap.createBitmap(r10, r3, r4, r15.right - r3, r15.bottom - r4, r7, true);
        r10.recycle();
        return r16;
    }

    private Bitmap getScreenBitmap(int r11, int r12, int r13, int r14, int r15, int r16, boolean r17, AspectRatioType r18) {
        d.a("getScreenBitmap  enter... ");
        GLES20.glBindFramebuffer(36160, 0);
        ByteBuffer r9 = ByteBuffer.allocateDirect((r13 * r14) * 4);
        r9.order(ByteOrder.nativeOrder());
        GLES20.glReadPixels(r11, r12, r13, r14, 6408, 5121, r9);
        d.a("glReadPixels ");
        Bitmap r2 = Bitmap.createBitmap(r13, r14, Bitmap.Config.ARGB_8888);
        if (r2 == null) goto L6;
        r2.copyPixelsFromBuffer(r9);
        return getMirrorBitmap(r2, r15, r16, r17, r18);
    L6:
        d.a("getScreenBitmap  out... ");
        return null;
    }

    private void handleSurfaceChanged(a r4) {
        releasePreviewStaffs();     // Catch: Throwable -> L11
        if (checkSurfaceValid(r4) == true) goto L6;
        com.ycloud.toolbox.log.c.v(this, "[View][tracer] create preview window error:  mSurfaceObject = " + r4.a + " mWidth = " + r4.b + " mHeight = " + r4.c);     // Catch: Throwable -> L11
        return;
    L6:
        this.mSurfaceObjectInfo = r4;     // Catch: Throwable -> L11
        this.mPreviewWindowSurface = new com.ycloud.toolbox.gles.d(this.mSurfaceObjectInfo.a, this.mFilterContext.getGLManager().getEglCore());     // Catch: Throwable -> L11
        this.mSurfaceWidth = r4.b;     // Catch: Throwable -> L11
        this.mSurfaceHeight = r4.c;     // Catch: Throwable -> L11
        com.ycloud.toolbox.gles.render.e r5 = this.mPreviewRenderer;     // Catch: Throwable -> L11
        if (r5 == null) goto L9;
        r5.h();     // Catch: Throwable -> L11
    L9:
        com.ycloud.toolbox.log.c.j(this, "[View][tracer] create preview window surface!!");     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[View][exception] handleSurfaceChanged exception: " + th.toString());
    }

    private void handleSurfaceDestroy() {
        releasePreviewStaffs();
        this.mSurfaceObjectInfo = null;
    }

    private void initScaleEffectTimer() {
        if (this.mTimer != null) goto L6;
        this.mTimer = new h("\u200bcom.ycloud.mediafilters.PreviewFilter", "com.ycloud.mediafilters.PreviewFilter#initScaleEffectTimer");
        TimerTask r4 = new AnonymousClass1(this);
        this.mTimerTask = r4;
        this.mTimer.schedule(r4, 1000, 30);
        return;
    }

    private void notifyResult(int r2, String r3) {
        f r0 = this.mPreviewSnapshotListener;
        if (r0 == null) goto L6;
        r0.a(r2, r3);
        return;
    }

    private void releasePreviewStaffs() {
        releasePreviewStaffs(false);
    }

    private void releasePreviewStaffs(boolean r3) {
        e r0 = this.mFrameBuffer;
        if (r0 == null) goto L6;
        r0.d();
        this.mFrameBuffer = null;
    L6:
        if (this.mPreviewWindowSurface == null) goto L13;
        this.mFilterContext.getGLManager().resetContext();
        if (r3 == false) goto L10;
        this.mPreviewWindowSurface.c(false);
    L11:
        this.mPreviewWindowSurface = null;
        com.ycloud.toolbox.log.c.j(this, "[View][tracer] release prview window surface!!");
        return;
    L10:
        this.mPreviewWindowSurface.b(false);
        goto L11
    }

    private void setPreviewFlipY(boolean r2) {
        if (this.mPreviewRenderer == null) goto L6;
        com.ycloud.toolbox.log.c.j(this, "[View]preview setPreviewFlipY");
        this.mPreviewRenderer.j(r2);
        return;
    }

    private void startScaleEffectTimer() {
        this.mTimerStop = false;
    }

    private void stopScaleEffectTimer() {
        this.mTimerStop = true;
    }

    private void takeSnapshot(final String r9, int r10, int r11, final int r12, final int r13, boolean r14) {
        final long r6 = System.currentTimeMillis();
        final Bitmap r2 = getLastBitmapFromTexture(r10, r11, r14, this.mAspect);
        com.ycloud.toolbox.log.c.l("PreviewFilter", "takeSnapshot getLastBitmapFromTexture cost :" + (System.currentTimeMillis() - r6));
        this.mSingleThreadExecutor.execute(new AnonymousClass4(this, r2, r9, r12, r13, r6));
    }

    private void updataAspectRatio() {
        int r0 = this.mInputWidth;
        int r1 = this.mInputHeight;
        AspectRatioType r2 = this.mAspect;
        if (r2 == this.mDefaultAspect) goto L11;
        int r3 = AnonymousClass5.$SwitchMap$com$ycloud$api$config$AspectRatioType[r2.ordinal()];
        if (r3 != 1) goto L7;
        r1 = r0;
        goto L11
    L7:
        if (r3 != 2) goto L11;
        r0 = (int) ((r1 * 9.0f) / 16.0f);
    L11:
        this.mTargetWidth = r0;
        this.mTargetHeight = r1;
        this.mTargetXOffset = this.mXOffset;
        this.mTargetYOffset = this.mYOffset;
        int r4 = Math.abs(r0 - this.mLastWidth);
        int r5 = Math.abs(this.mTargetHeight - this.mLastHeight);
        int r6 = Math.abs(this.mTargetXOffset - this.mLastXOffset);
        int r7 = Math.abs(this.mTargetYOffset - this.mLastYOffset);
        int r8 = this.mCurrentWidht;
        int r9 = this.mTargetWidth;
        if (r8 >= r9) goto L16;
        int r10 = r8 + (r4 / this.mEffectStep);
        this.mCurrentWidht = r10;
        if (r10 < r9) goto L20;
    L15:
        stopScaleEffectTimer();
    L20:
        int r11 = this.mCurrentHeight;
        int r12 = this.mTargetHeight;
        if (r11 >= r12) goto L25;
        int r13 = r11 + (r5 / this.mEffectStep);
        this.mCurrentHeight = r13;
        if (r13 < r12) goto L29;
    L24:
        stopScaleEffectTimer();
    L29:
        int r14 = this.mCurrentXOffset;
        int r15 = this.mTargetXOffset;
        if (r14 >= r15) goto L34;
        int r16 = r14 + (r6 / this.mEffectStep);
        this.mCurrentXOffset = r16;
        if (r16 < r15) goto L38;
    L33:
        stopScaleEffectTimer();
    L38:
        int r17 = this.mCurrentYOffset;
        int r18 = this.mTargetYOffset;
        if (r17 >= r18) goto L43;
        int r19 = r17 + (r7 / this.mEffectStep);
        this.mCurrentYOffset = r19;
        if (r19 < r18) goto L48;
    L42:
        stopScaleEffectTimer();
    L48:
        if (this.mTimerStop == false) goto L51;
        int r20 = this.mTargetWidth;
        this.mCurrentWidht = r20;
        int r21 = this.mTargetHeight;
        this.mCurrentHeight = r21;
        this.mLastWidth = r20;
        this.mLastHeight = r21;
        int r22 = this.mXOffset;
        this.mCurrentXOffset = r22;
        int r23 = this.mYOffset;
        this.mCurrentYOffset = r23;
        this.mLastXOffset = r22;
        this.mLastYOffset = r23;
        com.ycloud.toolbox.log.c.l("PreviewFilter", " mLastWidth " + this.mLastWidth + " mLastHeight " + this.mLastHeight);
    L51:
        if (this.mCurrentWidht == this.mTargetWidth) goto L53;
    L59:
        com.ycloud.toolbox.log.c.l("PreviewFilter", " mCurrentWidht " + this.mCurrentWidht + " mCurrentHeight " + this.mCurrentHeight + " mTargetWidth " + this.mTargetWidth + " mTargetHeight " + this.mTargetHeight + " mAspect " + this.mAspect);
        return;
    L53:
        if (this.mCurrentHeight != this.mTargetHeight) goto L59;
        if (this.mCurrentXOffset != this.mTargetXOffset) goto L59;
        if (this.mCurrentYOffset != this.mTargetYOffset) goto L59;
        stopScaleEffectTimer();
        goto L59
    L43:
        if (r17 <= r18) goto L48;
        int r24 = r17 - (r7 / this.mEffectStep);
        this.mCurrentYOffset = r24;
        if (r24 > r18) goto L48;
    L34:
        if (r14 <= r15) goto L38;
        int r25 = r14 - (r6 / this.mEffectStep);
        this.mCurrentXOffset = r25;
        if (r25 > r15) goto L38;
    L25:
        if (r11 <= r12) goto L29;
        int r26 = r11 - (r5 / this.mEffectStep);
        this.mCurrentHeight = r26;
        if (r26 > r12) goto L29;
    L16:
        if (r8 <= r9) goto L20;
        int r27 = r8 - (r4 / this.mEffectStep);
        this.mCurrentWidht = r27;
        if (r27 > r9) goto L20;
        goto L20
    }

    private void updateScaleEffectSize(YYMediaSample r3) {
        int r0 = this.mCurrentWidht;
        if (r0 <= 0) goto L8;
        int r1 = this.mCurrentHeight;
        if (r1 <= 0) goto L9;
        r3.mClipWidth = r0;
        r3.mClipHeight = r1;
        return;
    L9:
        return;
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter
    public void deInit() {
        if (this.mInited.getAndSet(false) == true) goto L6;
        com.ycloud.toolbox.log.c.j(this, "[View]deInit: no Initialied state now, so return");
        return;
    L6:
        com.ycloud.toolbox.log.c.j(this, "[View]PreviewFilter deInit");
        this.mLastYYMediaSample.decRef();
        com.ycloud.toolbox.gles.render.e r0 = this.mPreviewRenderer;
        if (r0 == null) goto L9;
        r0.a();
        this.mPreviewRenderer = null;
        this.mInputWidth = 0;
        this.mInputHeight = 0;
        this.mClipWidth = 0;
        this.mClipHeight = 0;
    L9:
        releasePreviewStaffs(true);
        if (g.c() == false) goto L17;
        TimerTask r1 = this.mTimerTask;
        if (r1 == null) goto L14;
        r1.cancel();
        this.mTimerTask = null;
    L14:
        Timer r2 = this.mTimer;
        if (r2 == null) goto L17;
        r2.cancel();
        this.mTimer = null;
    L17:
        ExecutorService r3 = this.mSingleThreadExecutor;
        if (r3 == null) goto L21;
        r3.shutdown();
        return;
    }

    public Rect getCurrentVideoRect() {
        Rect r0 = new Rect(0, 0, this.mViewWidth, this.mViewHeight);
        int r1 = this.mViewX + this.mXOffset;
        r0.left = r1;
        int r2 = this.mViewY + this.mYOffset;
        r0.top = r2;
        r0.right = r1 + this.mViewWidth;
        r0.bottom = r2 + this.mViewHeight;
        com.ycloud.toolbox.log.c.l("PreviewFilter", "getCurrentVideoRect " + r0);
        return r0;
    }

    public Rect getFinalPreviewRectByAspect(AspectRatioType r7) {
        int r0 = this.mOutputWidth;
        int r1 = this.mOutputHeight;
        Rect r2 = new Rect(0, 0, this.mOutputWidth, this.mOutputHeight);
        int r3 = AnonymousClass5.$SwitchMap$com$ycloud$api$config$AspectRatioType[r7.ordinal()];
        if (r3 != 1) goto L5;
        r1 = r0;
    L9:
        VideoModeUtils.a r4 = VideoModeUtils.a(r0, r1, this.mSurfaceWidth, this.mSurfaceHeight, VideoModeUtils.VideoMode.AspectFit);
        int r5 = r4.c;
        r2.left = r5;
        int r6 = r4.d;
        r2.top = r6;
        r2.right = r5 + r4.a;
        r2.bottom = r6 + r4.b;
        com.ycloud.toolbox.log.c.l("PreviewFilter", "getFinalPreviewRectByAspect aspect " + r7 + " rect " + r2);
        return r2;
    L5:
        if (r3 != 2) goto L9;
        r0 = (int) ((r1 * 9.0f) / 16.0f);
        goto L9
    }

    public Bitmap getLastBitmap() {
        Bitmap r1 = null;
        if (this.mInited.get() == true) goto L5;
        return null;
    L5:
        int r0 = this.mSurfaceWidth / 4;
        int r9 = this.mSurfaceHeight / 4;
        YYMediaSample r2 = this.mLastYYMediaSample;
        checkImageSizeUpdated(r2.mWidth, r2.mHeight, true);
        b r3 = this.mPreviewWindowSurface;
        if (r3 == null) goto L17;
        r3.makeCurrent();     // Catch: Throwable -> L12
        if (this.mFrameBuffer != null) goto L10;
        this.mFrameBuffer = new e(r0, r9);     // Catch: Throwable -> L12
    L10:
        this.mFrameBuffer.a();     // Catch: Throwable -> L12
        setPreviewFlipY(false);     // Catch: Throwable -> L12
        com.ycloud.toolbox.gles.render.e r4 = this.mPreviewRenderer;     // Catch: Throwable -> L12
        YYMediaSample r5 = this.mLastYYMediaSample;     // Catch: Throwable -> L12
        r4.o(r5.mTextureId, r5.mTransform, this.mImageWidth, this.mImageHeight, r0, r9);     // Catch: Throwable -> L12
        setPreviewFlipY(true);     // Catch: Throwable -> L12
        r1 = com.ycloud.toolbox.gles.utils.a.b(r0, r9);     // Catch: Throwable -> L12
        this.mFrameBuffer.l();     // Catch: Throwable -> L12
        return r1;
    L12:
        th = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[View][exception] exception occur, " + th.toString());
        releasePreviewStaffs();
        return r1;
    L17:
        return null;
    }

    public void init(int r4, int r5) {
        if (this.mInited.get() == false) goto L7;
        String r6 = "[View]init: intialized state now, so return";
    L5:
        com.ycloud.toolbox.log.c.j(this, r6);
        return;
    L7:
        com.ycloud.toolbox.log.c.j(this, "[View]PreviewFitler.doInit begin");
        com.ycloud.toolbox.gles.render.e r0 = new com.ycloud.toolbox.gles.render.e();
        this.mPreviewRenderer = r0;
        r0.m(this.mVideoMode);
        setPreviewFlipY(true);
        setPreviewFlipX(this.mPreviewFlipX);
        this.mLastYYMediaSample = this.mFilterContext.getSampleAllocator().alloc();
        setOutputSize(r4, r5);
        this.mCurrentWidht = r4;
        this.mCurrentHeight = r5;
        this.mLastWidth = r4;
        this.mLastHeight = r5;
        if (g.c() == false) goto L10;
        initScaleEffectTimer();
    L10:
        this.mSingleThreadExecutor = com.yy.base.taskexecutor.hook.a.h("\u200bcom.ycloud.mediafilters.PreviewFilter", "com.ycloud.mediafilters.PreviewFilter#init");
        this.mInited.set(true);
        r6 = "[View] PreviewFitler.doInit end, width " + r4 + " height " + r5;
        goto L5
    }

    public void onSurfaceChanged(final a r6) {
        com.ycloud.toolbox.log.c.j(this, "[View]onSurfaceChanged change, width=" + r6.b + " height=" + r6.c);
        if (Thread.currentThread().getId() != this.mFilterContext.getGLManager().getThreadId()) goto L5;
        handleSurfaceChanged(r6);
        return;
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass2(this, r6));
    }

    public void onSurfaceDestroy() {
        com.ycloud.toolbox.log.c.j(this, "[View]onSurfaceDestroy ");
        if (Thread.currentThread().getId() != this.mFilterContext.getGLManager().getThreadId()) goto L5;
        handleSurfaceDestroy();
        return;
    L5:
        this.mFilterContext.getGLManager().post(new AnonymousClass3(this));
    }

    @Override // com.ycloud.mediafilters.AbstractYYMediaFilter, com.ycloud.mediafilters.IMediaFilter
    public boolean processMediaSample(YYMediaSample r11, Object r12) {
        if (this.mInited.get() == true) goto L5;
    L41:
        return false;
    L5:
        if (r11.mDeliverToPreview == false) goto L41;
        if (g.c() == false) goto L10;
        updateScaleEffectSize(r11);
    L10:
        d.a("PreviewFilter process() begin");
        this.mLastYYMediaSample.assigne(r11);
        if (g.c() == false) goto L20;
        checkImageSizeUpdated(r11.mClipWidth, r11.mClipHeight, true);
        if (this.mLastTimerState == false) goto L15;
    L19:
        this.mLastTimerState = this.mTimerStop;
    L22:
        if (this.mPreviewWindowSurface != null) goto L24;
    L40:
        d.a("PreviewFilter process() end");
        deliverToDownStream(r11);
        goto L41
    L24:
        if (this.mSurfaceValid.get() == false) goto L40;
        this.mPreviewWindowSurface.makeCurrent();     // Catch: Throwable -> L38
        if (r11.mDebugLog == true) goto L28;
    L30:
        this.mPreviewRenderer.o(r11.mTextureId, r11.mTransform, r11.mWidth, r11.mHeight, this.mSurfaceWidth, this.mSurfaceHeight);     // Catch: Throwable -> L38
        this.mPreviewWindowSurface.swapBuffers();     // Catch: Throwable -> L38
        if (this.mPreviewStart == true) goto L40;
        this.mPreviewStart = true;     // Catch: Throwable -> L38
        if (this.mFilterContext.getRecordConfig() == null) goto L40;
        if (this.mFilterContext.getRecordConfig().getPreviewListener() == null) goto L40;
        this.mFilterContext.getRecordConfig().getPreviewListener().onStart();     // Catch: Throwable -> L38
        com.ycloud.toolbox.log.c.l("PreviewFilter", "previewFilter start render first frame");     // Catch: Throwable -> L38
        goto L40
    L28:
        if (this.mSurfaceObjectInfo == null) goto L30;
        com.ycloud.toolbox.log.c.l("PreviewFilter", "sample.mTextureId log : PreviewFilter render mTextureId = " + r11.mTextureId + " sample.mWidth = " + r11.mWidth + " sample.mHeight = " + r11.mHeight + " mSurfaceWidth = " + this.mSurfaceWidth + " mSurfaceHeight = " + this.mSurfaceHeight + " mSurfaceObject = " + this.mSurfaceObjectInfo.a + " mSurfaceObject.mWidth = " + this.mSurfaceObjectInfo.b + " mSurfaceObject.mHeight = " + this.mSurfaceObjectInfo.c);     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        com.ycloud.toolbox.log.c.e(this, "[View][exception] exception occur, " + th.toString());
        releasePreviewStaffs();
        goto L40
    L15:
        if (this.mTimerStop == false) goto L19;
        if (this.mAspectRatioListener == null) goto L19;
        com.ycloud.toolbox.log.c.l("PreviewFilter", "onChangeAspectRatioFinish " + this.mAspect);
        this.mAspectRatioListener.a(this.mAspect);
        goto L19
    L20:
        checkImageSizeUpdated(r11.mWidth, r11.mHeight, true);
        goto L22
    }

    public void setAspectRatio(AspectRatioType r3, int r4, int r5) {
        com.ycloud.toolbox.log.c.l("PreviewFilter", " setAspectRatio " + r3 + " xOffset " + r4 + " yOffset " + r5 + " bEffect " + this.bEffect);
        if (r3 == this.mAspect) goto L5;
    L8:
        this.mAspect = r3;
        this.mXOffset = r4;
        this.mYOffset = r5;
        if (this.bEffect == true) goto L11;
        this.mEffectStep = 1;
        updataAspectRatio();
        this.mEffectStep = 8;
        return;
    L11:
        startScaleEffectTimer();
        return;
    L5:
        if (r4 != this.mXOffset) goto L8;
        if (r5 != this.mYOffset) goto L8;
    }

    public void setAspectRatioListener(c r1) {
        this.mAspectRatioListener = r1;
    }

    public void setAspectWithDynamicEffect(boolean r1) {
        this.bEffect = r1;
    }

    public void setPreviewAspectMode(VideoModeUtils.VideoMode r2) {
        com.ycloud.toolbox.gles.render.e r0 = this.mPreviewRenderer;
        if (r0 == null) goto L5;
        r0.m(r2);
    L5:
        this.mVideoMode = r2;
    }

    public void setPreviewFlipX(boolean r2) {
        if (this.mPreviewRenderer == null) goto L5;
        com.ycloud.toolbox.log.c.j(this, "[View]preview setPreviewFlipX");
        this.mPreviewRenderer.i(r2);
    L5:
        this.mPreviewFlipX = r2;
    }

    public void setPreviewRectOffset(int r1, int r2) {
    }

    public void setPreviewSnapshotListener(f r1) {
        this.mPreviewSnapshotListener = r1;
    }

    public void setPreviewStart(boolean r1) {
        this.mPreviewStart = r1;
    }

    public void setSurfaceValid(boolean r2) {
        this.mSurfaceValid.set(r2);
    }

    public void syncFinalPreviewRect(int r1, int r2) {
        this.mSurfaceWidth = r1;
        this.mSurfaceHeight = r2;
    }

    public void takePreviewSnapshot(String r1, int r2, int r3, int r4, int r5, boolean r6) {
        takeSnapshot(r1, r2, r3, r4, r5, r6);
    }
}
