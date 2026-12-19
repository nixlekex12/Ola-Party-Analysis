package com.yy.mediaframework.filters;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.base.taskexecutor.hook.h;
import com.yy.mediaframework.ExternalInterface;
import com.yy.mediaframework.decoder.BaseHardwareDecoder;
import com.yy.mediaframework.decoder.H264HardwareDecoder;
import com.yy.mediaframework.gles.GlUtil;
import com.yy.mediaframework.model.DecodeVideoConfig;
import com.yy.mediaframework.model.DecodeVideoSample;
import com.yy.mediaframework.model.YYMediaSample;
import com.yy.mediaframework.model.YYMediaSampleAlloc;
import com.yy.mediaframework.utils.YMFLog;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class ExternalDecoderFilter extends AbstractYYMediaFilter implements SurfaceTexture.OnFrameAvailableListener, BaseHardwareDecoder.OnDecoderSizeChangeListener {
    private static final byte[] SYNC_FLAG = null;
    private static final byte[] header = null;
    long feedCurrentTime;
    int feedFrameCounter;
    FileOutputStream fos;
    int frameCount;
    private boolean isInited;
    long lastPrintTime;
    long lastTimestamp;
    private LinkedList<Long> mCachedPtsList;
    private DecodeVideoConfig mDecoderConfig;
    private boolean mGetFirstIDR;
    H264HardwareDecoder mH264HardwareDecoder;
    private HandlerThread mHandlerThread;
    private ExternalInterface.IExternalDecode mIExternalDecode;
    private TimerTask mInitiativeTimeTask;
    private Timer mInitiativeTimer;
    private boolean mIsDjiIDRFrame;
    private long mPts;
    private Surface mRenderSurface;
    private SurfaceTexture mRenderSurfaceTexture;
    private int mRenderTextureId;
    private long mTime;
    VideoLiveFilterContext mVideoLiveFilterContext;
    private Handler mWorkerHandler;
    private AtomicBoolean onExternalEnd;
    long time;
    boolean writen;

    static {
        header = new byte[]{0, 0, 0, 1};
        SYNC_FLAG = new byte[1];
    }

    public ExternalDecoderFilter(VideoLiveFilterContext r5) {
        this.mRenderTextureId = -1;
        this.onExternalEnd = new AtomicBoolean(true);
        this.fos = null;
        this.mInitiativeTimer = null;
        this.mTime = 0;
        this.mIsDjiIDRFrame = false;
        this.mCachedPtsList = new LinkedList();
        this.frameCount = 0;
        this.lastTimestamp = 0;
        this.time = 0;
        this.writen = false;
        this.feedFrameCounter = 0;
        this.feedCurrentTime = 0;
        this.lastPrintTime = 0;
        this.mVideoLiveFilterContext = r5;
        this.mDecoderConfig = new DecodeVideoConfig();
    }

    static /* synthetic */ SurfaceTexture access$000(ExternalDecoderFilter r0) {
        return r0.mRenderSurfaceTexture;
    }

    static /* synthetic */ void access$100(ExternalDecoderFilter r0, SurfaceTexture r1) {
        r0.handleFrameAvailable(r1);
    }

    static /* synthetic */ Surface access$1000(ExternalDecoderFilter r0) {
        return r0.mRenderSurface;
    }

    static /* synthetic */ DecodeVideoConfig access$1100(ExternalDecoderFilter r0) {
        return r0.mDecoderConfig;
    }

    static /* synthetic */ void access$200(ExternalDecoderFilter r0) {
        r0.release();
    }

    static /* synthetic */ boolean access$300(ExternalDecoderFilter r0) {
        return r0.mGetFirstIDR;
    }

    static /* synthetic */ boolean access$302(ExternalDecoderFilter r0, boolean r1) {
        r0.mGetFirstIDR = r1;
        return r1;
    }

    static /* synthetic */ boolean access$400(ExternalDecoderFilter r0) {
        return r0.isInited;
    }

    static /* synthetic */ long access$500(ExternalDecoderFilter r2) {
        return r2.mPts;
    }

    static /* synthetic */ long access$502(ExternalDecoderFilter r0, long r1) {
        r0.mPts = r1;
        return r1;
    }

    static /* synthetic */ LinkedList access$600(ExternalDecoderFilter r0) {
        return r0.mCachedPtsList;
    }

    static /* synthetic */ AtomicBoolean access$700(ExternalDecoderFilter r0) {
        return r0.onExternalEnd;
    }

    static /* synthetic */ Handler access$800(ExternalDecoderFilter r0) {
        return r0.mWorkerHandler;
    }

    static /* synthetic */ void access$900(ExternalDecoderFilter r0, int r1, int r2) {
        r0.initTextureSurface(r1, r2);
    }

    private void handleFrameAvailable(SurfaceTexture r5) {
        if (this.isInited == true) goto L6;
        YMFLog.warn(this, "[Decoder ]", "not ready.");
        return;
    L6:
        printDecoderRenderFrameRate();
        r5.updateTexImage();
        YYMediaSample r0 = YYMediaSampleAlloc.instance().alloc();
        DecodeVideoConfig r1 = this.mDecoderConfig;
        int r2 = r1.width;
        r0.mWidth = r2;
        int r3 = r1.height;
        r0.mHeight = r3;
        r0.mClipWidth = r2;
        r0.mClipHeight = r3;
        r0.mEncodeWidth = this.mVideoLiveFilterContext.getVideoEncoderConfig().getEncodeWidth();
        r0.mEncodeHeight = this.mVideoLiveFilterContext.getVideoEncoderConfig().getEncodeHeight();
        r0.mMasterTextureId = this.mRenderTextureId;
        r5.getTransformMatrix(r0.mMainTransformer);
        VideoLiveFilterContext r6 = this.mVideoLiveFilterContext;
        int r4 = 1;
        r6.mPeripheralsPosition.fillMode = 1;
        DecodeVideoConfig r7 = this.mDecoderConfig;
        if (r7.width < r7.height) goto L9;
        r4 = 2;
    L9:
        r0.mOrientation = r4;
        r6.mPeripheralsOrientation = r4;
        r0.mTextureTarget = 36197;
        long r8 = 0;
        LinkedList<Long> r9 = this.mCachedPtsList;
        if (r9 != null) goto L12;
    L14:
        r0.mYYPtsMillions = r8;
        deliverToDownStream(r0);
        r0.decRef();
        return;
    L12:
        if (r9.size() <= 0) goto L14;
        r8 = this.mCachedPtsList.pop().longValue();
        goto L14
    }

    private void initInitiativeTimer() {
        if (this.mInitiativeTimer == null) goto L5;
        uninitInitiativeTimer();
    L5:
        this.mInitiativeTimer = new h("\u200bcom.yy.mediaframework.filters.ExternalDecoderFilter", "com.yy.mediaframework.filters.ExternalDecoderFilter#initInitiativeTimer");
        TimerTask r4 = new AnonymousClass1(this);
        this.mInitiativeTimeTask = r4;
        this.mInitiativeTimer.schedule(r4, 0, 41);
    }

    @TargetApi(16)
    private void initTextureSurface(int r2, int r3) {
        byte[] r4 = SYNC_FLAG;
        monitor-enter(r4);
        this.mRenderTextureId = GlUtil.createOESTexture();     // Catch: Throwable -> L7
        SurfaceTexture r5 = new SurfaceTexture(this.mRenderTextureId);     // Catch: Throwable -> L7
        this.mRenderSurfaceTexture = r5;     // Catch: Throwable -> L7
        r5.setOnFrameAvailableListener(this);     // Catch: Throwable -> L7
        this.mRenderSurface = new Surface(this.mRenderSurfaceTexture);     // Catch: Throwable -> L7
        this.isInited = true;     // Catch: Throwable -> L7
        monitor-exit(r4);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void initWorkerHandler() {
        if (this.mWorkerHandler == null) goto L6;
        YMFLog.info(this, "[Decoder ]", "workder handle has already been inited.");
        return;
    L6:
        b r0 = new b("YY_yyvideolib_ExternalDecoderFilter_Thread", "\u200bcom.yy.mediaframework.filters.ExternalDecoderFilter", "com.yy.mediaframework.filters.ExternalDecoderFilter#initWorkerHandler");
        this.mHandlerThread = r0;
        f.h(r0, "\u200bcom.yy.mediaframework.filters.ExternalDecoderFilter").start();
        this.mWorkerHandler = new Handler(this.mHandlerThread.getLooper());
    }

    private void printDecoderRenderFrameRate() {
        this.frameCount++;
        long r0 = System.currentTimeMillis();
        this.time = r0;
        if ((r0 - this.lastTimestamp) <= 1000) goto L6;
        YMFLog.info(this, "[Decoder ]", "decoder render frame rate:" + this.frameCount);
        this.frameCount = 0;
        this.lastTimestamp = this.time;
        return;
    }

    private void printPeripheralsFeedFrameRate() {
        this.feedFrameCounter++;
        long r0 = System.currentTimeMillis();
        this.feedCurrentTime = r0;
        if ((r0 - this.lastPrintTime) <= 1000) goto L6;
        YMFLog.info(this, "[Decoder ]", "peripherals feed data frame rate:" + this.feedFrameCounter);
        this.feedFrameCounter = 0;
        this.lastPrintTime = this.feedCurrentTime;
        return;
    }

    private void release() {
        byte[] r0 = SYNC_FLAG;
        monitor-enter(r0);
        Surface r1 = this.mRenderSurface;     // Catch: Throwable -> L17
        if (r1 == null) goto L7;
        r1.release();     // Catch: Throwable -> L17
        this.mRenderSurface = null;     // Catch: Throwable -> L17
    L7:
        SurfaceTexture r2 = this.mRenderSurfaceTexture;     // Catch: Throwable -> L17
        if (r2 == null) goto L10;
        r2.setOnFrameAvailableListener(null);     // Catch: Throwable -> L17
        this.mRenderSurfaceTexture.detachFromGLContext();     // Catch: Throwable -> L17
        this.mRenderSurfaceTexture.release();     // Catch: Throwable -> L17
        this.mRenderSurfaceTexture = null;     // Catch: Throwable -> L17
    L10:
        int r3 = this.mRenderTextureId;     // Catch: Throwable -> L17
        if (r3 < 0) goto L13;
        GLES20.glDeleteTextures(1, new int[]{r3}, 0);     // Catch: Throwable -> L17
    L13:
        this.isInited = false;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        releaseWorkerHandler();
        uninitInitiativeTimer();
        return;
    L17:
        th = move-exception;
        throw th;
    }

    private void releaseWorkerHandler() {
        YMFLog.info(this, "[Decoder ]", "releaseWorkerHandler");
        Handler r0 = this.mWorkerHandler;
        if (r0 == null) goto L5;
        r0.removeCallbacksAndMessages(null);
        this.mWorkerHandler = null;
    L5:
        HandlerThread r1 = this.mHandlerThread;
        if (r1 == null) goto L9;
        r1.getLooper().quit();
        this.mHandlerThread = null;
        return;
    }

    private void replaceWithStandardStartCode(DecodeVideoSample r10) {
        if (r10.dataLenght > 8) goto L5;
        return;
    L5:
        int r2 = 5;
    L7:
        if (r2 <= 0) goto L11;
        if (r2 > (r10.dataLenght - 4)) goto L11;
        byte[] r5 = r10.data;
        int r6 = (((((r5[r2 + 0] << 24) & (-16777216)) | 0) | ((r5[r2 + 1] << 16) & 16711680)) | ((r5[r2 + 2] << 8) & 65280)) | (r5[r2 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        System.arraycopy(header, 0, r5, r2, 4);
        r2 = (r2 + 4) + r6;
    L11:
        System.arraycopy(header, 0, r10.data, 0, 4);
        int r1 = (r10.dataLenght - 5) - 4;
        byte[] r3 = r10.data;
        System.arraycopy(r3, 9, r3, 4, r1);
        r10.dataLenght -= 5;
    }

    private void saveStreamToFile(String r6, byte[] r7, int r8) {
        FileOutputStream r2 = null;
        FileOutputStream r3 = new FileOutputStream(r6, true);     // Catch: Throwable -> L15 IOException -> L17
        r3.write(r7, 0, r8);     // Catch: Throwable -> L11 IOException -> L13
        r3.flush();     // Catch: Throwable -> L11 IOException -> L13
        r3.close();     // Catch: Throwable -> L11 IOException -> L13
        r3.close();     // Catch: IOException -> L8
    L33:
        return;
    L8:
        e = e;
        StringBuilder r9 = new StringBuilder();
    L10:
        r9.append("close 264 stream exception:");
        r9.append(e);
        YMFLog.error(this, "[Decoder ]", r9.toString());
        return;
    L13:
        e = e;
        r2 = r3;
    L18:
        YMFLog.error(this, "[Decoder ]", "save 264 stream exception:" + e);     // Catch: Throwable -> L15
        r2.close();     // Catch: IOException -> L21
    L21:
        e = e;
        r9 = new StringBuilder();
    L11:
        th = th;
        r2 = r3;
    L31:
        r2.close();     // Catch: IOException -> L26
    L28:
        throw th;
    L26:
        e = move-exception;
        YMFLog.error(this, "[Decoder ]", "close 264 stream exception:" + e);
    L15:
        th = th;
    L17:
        e = e;
        goto L18
    }

    private void uninitInitiativeTimer() {
        Timer r0 = this.mInitiativeTimer;
        if (r0 == null) goto L5;
        r0.cancel();
        this.mInitiativeTimer = null;
    L5:
        TimerTask r1 = this.mInitiativeTimeTask;
        if (r1 == null) goto L9;
        r1.cancel();
        this.mInitiativeTimeTask = null;
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter
    @TargetApi(16)
    public void deInit() {
        super.deInit();
        if (this.mWorkerHandler != null) goto L6;
        return;
    L6:
        if (this.mVideoLiveFilterContext.getGlManager().checkSameThread() == false) goto L8;
        release();
        return;
    L8:
        this.mVideoLiveFilterContext.getGlManager().post(new AnonymousClass2(this));
    }

    public String getFrameTypeStr(DecodeVideoSample r1) {
        switch(r1.frameType) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    L6:
        return " PPS ";
    L8:
        return " SPS ";
    L10:
        return " IDR ";
    L12:
        return " SEI ";
    L14:
        return " B frame";
    L16:
        return " P frame";
    L18:
        return " I frame";
    }

    public void handleExternalVideoEnd() {
        this.mCachedPtsList.clear();
        this.onExternalEnd.set(true);
        Handler r0 = this.mWorkerHandler;
        if (r0 != null) goto L7;
        H264HardwareDecoder r1 = this.mH264HardwareDecoder;
        if (r1 == null) goto L9;
        r1.release();
        this.mH264HardwareDecoder = null;
        return;
    L9:
        return;
    L7:
        r0.post(new AnonymousClass4(this));
    }

    public void handleOutdoorVideoConfig(final DecodeVideoConfig r3, final BaseHardwareDecoder.OnDecoderSizeChangeListener r4) {
        if (this.mWorkerHandler != null) goto L5;
        initWorkerHandler();
    L5:
        this.mWorkerHandler.post(new AnonymousClass5(this, r3, r4));
    }

    public void handleOutdoorVideoData(final DecodeVideoSample r3) {
        if (this.mWorkerHandler != null) goto L5;
        initWorkerHandler();
    L5:
        printPeripheralsFeedFrameRate();
        this.mWorkerHandler.post(new AnonymousClass3(this, r3));
    }

    public boolean isExternalHasEnd() {
        return this.onExternalEnd.get();
    }

    @Override // com.yy.mediaframework.decoder.BaseHardwareDecoder.OnDecoderSizeChangeListener
    public void onDecoderSizeChanged(int r4, int r5) {
        DecodeVideoConfig r0 = this.mDecoderConfig;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.width == r4) goto L7;
    L8:
        r0.width = r4;
        r0.height = r5;
        YMFLog.info(this, "[Decoder ]", String.format(Locale.getDefault(), "onDecoderSizeChanged, width:%d height:%d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)}));
        return;
    L7:
        if (r0.height != r5) goto L8;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r2) {
        if (this.onExternalEnd.get() == false) goto L7;
        YMFLog.info(this, "[Decoder ]", "peripherals video end.");
        return;
    L7:
        if (this.mInitiativeTimer != null) goto L10;
        initInitiativeTimer();
        return;
    }

    @Override // com.yy.mediaframework.filters.AbstractYYMediaFilter, com.yy.mediaframework.IMediaFilter
    public boolean processMediaSample(YYMediaSample r1, Object r2) {
        return false;
    }

    public void setExternalDecodeInterface(ExternalInterface.IExternalDecode r1) {
        this.mIExternalDecode = r1;
    }

    public void setRenderSurface(Surface r1) {
        this.mRenderSurface = r1;
    }
}
