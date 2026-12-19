package com.yy.videoplayer.decoder;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import com.yy.videoplayer.VideoRenderNotify;
import com.yy.videoplayer.YMFStreamManager;
import com.yy.videoplayer.a;
import com.yy.videoplayer.c;
import com.yy.videoplayer.decoder.gles_decoder.EglCore;
import com.yy.videoplayer.decoder.gles_decoder.FullFrameRect;
import com.yy.videoplayer.decoder.gles_decoder.GlUtil;
import com.yy.videoplayer.decoder.gles_decoder.Texture2dProgram;
import com.yy.videoplayer.decoder.gles_decoder.WindowSurface;
import com.yy.videoplayer.render.YMFImageBuffer;
import com.yy.videoplayer.stat.e;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.l;
import com.yy.videoplayer.utils.m;
import com.yy.videoplayer.utils.n;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes10.dex */
public class HardDecodeWayGpu implements Runnable, HardDecodeWay, SurfaceTexture.OnFrameAvailableListener, HardDecRender.IDecoderDataOutCallBack {
    private Handler mAsyncHandler;
    private HandlerThread mAsyncHandlerThread;
    private long mBasicVsync;
    private long mCurTime;
    private long mCurTime1;
    private int mDecodeCnt;
    private c mDecoderListener;
    private Surface mDecoderSurface;
    private SurfaceTexture mDecoderSurfaceTexture;
    private int mDecoderTextureId;
    private Hashtable<Long, Long> mDecoderTimeStampMap;
    private Queue<l> mDecodingQueue;
    private long mDiff;
    private EglCore mEglCore;
    private EGLSurface mEnvSurface;
    private boolean mFirstFrameDecodered;
    private boolean mFirstFrameOut;
    private boolean mFirstFrameRendered;
    private boolean mFirstFrameSeeFlag;
    private long mFirstFrameTs;
    private int mFrameCnt;
    private int mFrameHeight;
    private long mFramePtsDiff;
    private int mFrameWidth;
    private int mFrames;
    private RenderHandler mHandler;
    private boolean mIgnoreStatistic;
    private YMFImageBuffer mImage;
    private boolean mIsDecoderNeedReconfig;
    private boolean mIsVrStream;
    private long mLastDecodedTimeStampTime;
    private long mLastTime;
    private long mLastTime1;
    private boolean mNewDecodedOutFirstFrame;
    private Surface mNewDecoderSurface;
    private SurfaceTexture mNewDecoderSurfaceTexture;
    private int mNewDecoderTextureId;
    private int mNewHeight;
    private HardDecRender mNewOutDecoder;
    private int mNewWidth;
    private HardDecRender mOuterDecoder;
    private AtomicLong mOuterOutPts;
    private PlayNotify mPlayNotify;
    private long mPreFramePts;
    private long mPreVsync;
    private final Object mQuitLock;
    private AtomicBoolean mReady;
    private boolean mRecIFrame;
    private int mRenderCnt;
    private final Object mScreenShotLock;
    private SmoothnessCounter mSmoothnessCounter;
    private float[] mSrcTransform;
    private final Object mStartLock;
    private long mStreamId;
    private long mSum;
    private ReentrantLock mSurfaceDestoryedLock;
    private AtomicBoolean mSurfaceDestoryedState;
    private final Object mSurfaceDestroyLock;
    private SurfaceScaleInfo mSurfaceScaleInfo;
    private long mTempPts;
    private Thread mThread;
    private float[] mTmpTransform;
    private float[] mTransform;
    private AtomicBoolean mUsedNewOutDecoder;
    private long mUserGroupId;
    private long mVideoDataCnt;
    private a mVideoInfoCallback;
    private ArrayList<VideoRenderNotify> mVideoRenderNotifys;
    private FullFrameRect mVideoScreen;
    private m mVideoSizes;
    private Surface mVideoSurface;
    private WindowSurface mVideoWindowSurface;
    private int mViewState;
    private long mVsyncTime;
    private long mVsyncTimeDiff;
    long vsyncCnt;
    long vsyncT;

    private static class RenderHandler extends Handler {
        private WeakReference<HardDecodeWayGpu> mWeakWay;

        public RenderHandler(HardDecodeWayGpu r2) {
            this.mWeakWay = new WeakReference(r2);
        }

        /* JADX INFO: Removed unreachable split cross block B:49:0x0070 */
        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            int r0 = r5.what;
            if (8 != r0) goto L8;
            Looper r6 = Looper.myLooper();
            if (r6 == null) goto L51;
            r6.quit();
            return;
        L51:
            return;
        L8:
            HardDecodeWayGpu r1 = this.mWeakWay.get();
            if (r1 != null) goto L47;
            n.p(this, "[Decoder ]", "handleMessage: hardDecodeWay is null");
            return;
        L47:
            if (r0 != 1) goto L15;
            HardDecodeWayGpu.access$800(r1, (SurfaceScaleInfo) r5.obj);     // Catch: Throwable -> L38 Exception -> L40
        L46:
        L37:
            HardDecodeWayGpu.access$1500(r1);
            return;
        L15:
            if (r0 != 2) goto L17;
            HardDecodeWayGpu.access$900(r1, (Surface) r5.obj);     // Catch: Throwable -> L38 Exception -> L40
            goto L46
        L17:
            if (r0 != 3) goto L19;
            HardDecodeWayGpu.access$1000(r1);     // Catch: Throwable -> L38 Exception -> L40
            goto L46
        L19:
            if (r0 != 4) goto L21;
            HardDecodeWayGpu.access$1200(r1, (ScreenShotInfo) r5.obj);     // Catch: Throwable -> L38 Exception -> L40
            goto L46
        L21:
            if (r0 != 5) goto L23;
            HardDecodeWayGpu.access$1100(r1, (VideoHeaderInfo) r5.obj);     // Catch: Throwable -> L38 Exception -> L40
            goto L46
        L23:
            if (r0 != 7) goto L25;
            HardDecodeWayGpu.access$1300(r1);     // Catch: Throwable -> L38 Exception -> L40
            goto L46
        L25:
            if (r0 != 10) goto L27;
            HardDecodeWayGpu.access$1400(r1);     // Catch: Throwable -> L38 Exception -> L40
            goto L46
        L27:
            if (r0 != 11) goto L37;
            r1.handleSetVideoInfoCallback((a) r5.obj);     // Catch: Throwable -> L38 Exception -> L40
        L38:
            th = move-exception;
            HardDecodeWayGpu.access$1500(r1);
            throw th;
        L40:
            e = move-exception;
            n.c(this, "[Decoder ]", "handleMessage exception:" + n.n(e));     // Catch: Throwable -> L38
            goto L46
        }
    }

    private static class ScreenShotInfo {
        public int height;
        public boolean isSuccess;
        public Buffer pixelBuffer;
        public int width;

        private ScreenShotInfo() {
        }

        /* synthetic */ ScreenShotInfo(AnonymousClass1 r1) {
            this();
        }
    }

    private static class SurfaceScaleInfo {
        public int height;
        public VideoConstant.OrientationType orientationType;
        public int parentHeight;
        public int parentWidth;
        public int rotateAngle;
        public VideoConstant.ScaleMode scaleMode;
        public Surface surface;
        public View videoView;
        public int width;

        private SurfaceScaleInfo() {
            this.width = 64;
            this.height = 64;
            this.parentWidth = 64;
            this.parentHeight = 64;
            this.orientationType = VideoConstant.OrientationType.Normal;
            this.scaleMode = VideoConstant.ScaleMode.AspectFit;
        }

        /* synthetic */ SurfaceScaleInfo(AnonymousClass1 r1) {
            this();
        }
    }

    private static class VideoHeaderInfo {
        public byte[] header;
        public int height;
        public String mime;
        public int width;

        private VideoHeaderInfo() {
        }

        /* synthetic */ VideoHeaderInfo(AnonymousClass1 r1) {
            this();
        }
    }

    public HardDecodeWayGpu() {
        this.mOuterOutPts = new AtomicLong(0);
        this.mDecoderTextureId = -1;
        this.mVideoSizes = new m();
        this.mIsDecoderNeedReconfig = false;
        this.mReady = new AtomicBoolean(false);
        this.mSurfaceDestoryedState = new AtomicBoolean(false);
        this.mStartLock = new Object();
        this.mQuitLock = new Object();
        this.mScreenShotLock = new Object();
        this.mSurfaceDestroyLock = new Object();
        this.mFrames = -1;
        this.mFirstFrameOut = false;
        this.mFirstFrameRendered = false;
        this.mFirstFrameDecodered = false;
        this.mFirstFrameTs = 0;
        this.mUserGroupId = 0;
        this.mStreamId = 0;
        this.mVsyncTime = 0;
        this.mDiff = 0;
        this.mFramePtsDiff = 0;
        this.mVsyncTimeDiff = 0;
        this.mBasicVsync = 0;
        this.mPreVsync = 0;
        this.mPreFramePts = 0;
        this.mSum = 0;
        this.mFrameCnt = 0;
        this.mRenderCnt = 0;
        this.mCurTime = 0;
        this.mLastTime = 0;
        this.mDecodeCnt = 0;
        this.mCurTime1 = 0;
        this.mLastTime1 = 0;
        this.mFirstFrameSeeFlag = false;
        this.mSmoothnessCounter = new SmoothnessCounter(5000);
        this.mVideoRenderNotifys = new ArrayList();
        this.mVideoInfoCallback = null;
        this.mDecoderTimeStampMap = new Hashtable();
        this.mIsVrStream = false;
        this.mSurfaceDestoryedLock = new ReentrantLock(true);
        this.mLastDecodedTimeStampTime = 0;
        this.mImage = null;
        this.mIgnoreStatistic = false;
        this.mViewState = 1;
        this.vsyncT = 0;
        this.vsyncCnt = 0;
        this.mNewOutDecoder = null;
        this.mNewWidth = 0;
        this.mNewHeight = 0;
        this.mAsyncHandlerThread = null;
        this.mAsyncHandler = null;
        this.mUsedNewOutDecoder = new AtomicBoolean(false);
        this.mDecodingQueue = new ConcurrentLinkedQueue();
        this.mNewDecoderTextureId = -1;
        this.mNewDecodedOutFirstFrame = false;
    }

    private void DeInitEGL() {
        tryLockSurfaceDestoryLock();
        if (this.mUsedNewOutDecoder.get() == false) goto L13;
        Surface r0 = this.mNewDecoderSurface;
        if (r0 == null) goto L7;
        r0.release();
        this.mNewDecoderSurface = null;
    L7:
        SurfaceTexture r1 = this.mNewDecoderSurfaceTexture;
        if (r1 == null) goto L10;
        r1.release();
        this.mNewDecoderSurfaceTexture = null;
    L10:
        int r2 = this.mNewDecoderTextureId;
        if (r2 <= 0) goto L13;
        GLES20.glDeleteTextures(1, new int[]{r2}, 0);
        this.mNewDecoderTextureId = -1;
    L13:
        SurfaceScaleInfo r3 = this.mSurfaceScaleInfo;
        if (r3 == null) goto L16;
        r3.videoView = null;
        r3.surface = null;
        this.mSurfaceScaleInfo = null;
    L16:
        this.mVideoSurface = null;
        releaseDecoderStaffs();
        FullFrameRect r4 = this.mVideoScreen;
        if (r4 == null) goto L19;
        r4.release(true);
        this.mVideoScreen = null;
    L19:
        WindowSurface r5 = this.mVideoWindowSurface;
        if (r5 == null) goto L23;
        r5.release();
        this.mVideoWindowSurface = null;
    L23:
        if (this.mEnvSurface == null) goto L25;
        this.mEglCore.makeNothingCurrent();
        this.mEglCore.releaseSurface(this.mEnvSurface);
        this.mEnvSurface = null;
    L25:
        tryUnlockSurfaceDestroyLock();
        EglCore r6 = this.mEglCore;
        if (r6 == null) goto L29;
        r6.release();
        this.mEglCore = null;
        return;
    }

    private void InitEGL() {
        EglCore r1 = new EglCore(null, 0);
        this.mEglCore = r1;
        EGLSurface r2 = r1.createOffscreenSurface(320, 240);
        this.mEnvSurface = r2;
        this.mEglCore.makeCurrent(r2);
        this.mVideoScreen = new FullFrameRect(new Texture2dProgram(Texture2dProgram.ProgramType.TEXTURE_EXT));
        this.mDecoderTextureId = genExtTexture();
        SurfaceTexture r3 = new SurfaceTexture(this.mDecoderTextureId);
        this.mDecoderSurfaceTexture = r3;
        r3.setOnFrameAvailableListener(this);
        this.mDecoderSurface = new Surface(this.mDecoderSurfaceTexture);
        float[] r4 = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
        this.mSrcTransform = r4;
        Matrix.rotateM(r4, 0, 180.0f, 1.0f, 0.0f, 0.0f);
        Matrix.translateM(this.mSrcTransform, 0, 0.0f, -1.0f, 0.0f);
        float[] r5 = new float[16];
        this.mTransform = r5;
        this.mTmpTransform = new float[16];
        System.arraycopy(this.mSrcTransform, 0, r5, 0, 16);
        this.mVideoRenderNotifys.clear();
        if (this.mSurfaceScaleInfo != null) goto L5;
        return;
    L5:
        if (this.mVideoWindowSurface == null) goto L18;
        this.mEglCore.makeCurrent(this.mEnvSurface);
        this.mVideoWindowSurface.release();
        this.mVideoWindowSurface = null;
    L18:
        Surface r6 = this.mSurfaceScaleInfo.surface;     // Catch: Throwable -> L14
        if (r6 != null) goto L10;
    L12:
        n.c(this, "[Decoder ]", "surface may be destroyed");     // Catch: Throwable -> L14
    L17:
        return;
    L10:
        if (r6.isValid() == false) goto L12;
        WindowSurface r7 = new WindowSurface(this.mEglCore, this.mSurfaceScaleInfo.surface, false);     // Catch: Throwable -> L14
        this.mVideoWindowSurface = r7;     // Catch: Throwable -> L14
        r7.makeCurrent();     // Catch: Throwable -> L14
        this.mVideoSurface = this.mSurfaceScaleInfo.surface;     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        tryUnlockSurfaceDestroyLock();
        n.c(this, "[Decoder ]", "handleVideoSurfaceChanged exception:" + th.getMessage());
    }

    static /* synthetic */ void access$1000(HardDecodeWayGpu r0) {
        r0.handleVideoSurfaceRedraw();
    }

    static /* synthetic */ void access$1100(HardDecodeWayGpu r0, VideoHeaderInfo r1) {
        r0.handleVideoConfig(r1);
    }

    static /* synthetic */ void access$1200(HardDecodeWayGpu r0, ScreenShotInfo r1) {
        r0.handleGetScreenShot(r1);
    }

    static /* synthetic */ void access$1300(HardDecodeWayGpu r0) {
        r0.handleEndofStream();
    }

    static /* synthetic */ void access$1400(HardDecodeWayGpu r0) {
        r0.handleVideoSurfaceCreated();
    }

    static /* synthetic */ void access$1500(HardDecodeWayGpu r0) {
        r0.tryUnlockSurfaceDestroyLock();
    }

    static /* synthetic */ void access$1600(HardDecodeWayGpu r0) {
        r0.destoryGLEnv();
    }

    static /* synthetic */ int access$1700(HardDecodeWayGpu r0) {
        return r0.mNewDecoderTextureId;
    }

    static /* synthetic */ int access$1702(HardDecodeWayGpu r0, int r1) {
        r0.mNewDecoderTextureId = r1;
        return r1;
    }

    static /* synthetic */ int access$1800(HardDecodeWayGpu r0) {
        return r0.genExtTexture();
    }

    static /* synthetic */ SurfaceTexture access$1900(HardDecodeWayGpu r0) {
        return r0.mNewDecoderSurfaceTexture;
    }

    static /* synthetic */ SurfaceTexture access$1902(HardDecodeWayGpu r0, SurfaceTexture r1) {
        r0.mNewDecoderSurfaceTexture = r1;
        return r1;
    }

    static /* synthetic */ void access$200(HardDecodeWayGpu r0, byte[] r1, int r2, int r3, String r4) {
        r0.createDecoderAsync(r1, r2, r3, r4);
    }

    static /* synthetic */ Surface access$2000(HardDecodeWayGpu r0) {
        return r0.mNewDecoderSurface;
    }

    static /* synthetic */ Surface access$2002(HardDecodeWayGpu r0, Surface r1) {
        r0.mNewDecoderSurface = r1;
        return r1;
    }

    static /* synthetic */ Queue access$2100(HardDecodeWayGpu r0) {
        return r0.mDecodingQueue;
    }

    static /* synthetic */ void access$2200(HardDecodeWayGpu r0) {
        r0.tryLockSurfaceDestoryLock();
    }

    static /* synthetic */ SurfaceTexture access$2300(HardDecodeWayGpu r0) {
        return r0.mDecoderSurfaceTexture;
    }

    static /* synthetic */ SurfaceTexture access$2302(HardDecodeWayGpu r0, SurfaceTexture r1) {
        r0.mDecoderSurfaceTexture = r1;
        return r1;
    }

    static /* synthetic */ void access$2400(HardDecodeWayGpu r0) {
        r0.releaseDecoderStaffs();
    }

    static /* synthetic */ Surface access$2502(HardDecodeWayGpu r0, Surface r1) {
        r0.mDecoderSurface = r1;
        return r1;
    }

    static /* synthetic */ int access$2602(HardDecodeWayGpu r0, int r1) {
        r0.mDecoderTextureId = r1;
        return r1;
    }

    static /* synthetic */ int access$2702(HardDecodeWayGpu r0, int r1) {
        r0.mFrameWidth = r1;
        return r1;
    }

    static /* synthetic */ int access$2800(HardDecodeWayGpu r0) {
        return r0.mNewWidth;
    }

    static /* synthetic */ int access$2902(HardDecodeWayGpu r0, int r1) {
        r0.mFrameHeight = r1;
        return r1;
    }

    static /* synthetic */ void access$300(HardDecodeWayGpu r0) {
        r0.destoryAsyncEnv();
    }

    static /* synthetic */ int access$3000(HardDecodeWayGpu r0) {
        return r0.mNewHeight;
    }

    static /* synthetic */ void access$500(HardDecodeWayGpu r0) {
        r0.decodeFrameAsync();
    }

    static /* synthetic */ AtomicBoolean access$600(HardDecodeWayGpu r0) {
        return r0.mUsedNewOutDecoder;
    }

    static /* synthetic */ HardDecRender access$700(HardDecodeWayGpu r0) {
        return r0.mNewOutDecoder;
    }

    static /* synthetic */ HardDecRender access$702(HardDecodeWayGpu r0, HardDecRender r1) {
        r0.mNewOutDecoder = r1;
        return r1;
    }

    static /* synthetic */ void access$800(HardDecodeWayGpu r0, SurfaceScaleInfo r1) {
        r0.handleVideoSurfaceChanged(r1);
    }

    static /* synthetic */ void access$900(HardDecodeWayGpu r0, Surface r1) {
        r0.handleVideoSurfaceDestroyed(r1);
    }

    private void changeGlEnv() {
        n.e(this, "[Decoder ]", "changeGlEnv begin");
        if (this.mDecoderSurfaceTexture == null) goto L10;
        final CountDownLatch r1 = new CountDownLatch(1);
        this.mHandler.post(new AnonymousClass9(this, this, r1));
        r1.await();     // Catch: Exception -> L7
    L7:
        e = move-exception;
        n.c(this, "[Decoder ]", "onFirstDecodedDataOut syncFlag.await exception:" + e.toString());
        return;
    L10:
        n.e(this, "[Decoder ]", "changeGlEnv end");
    }

    private void changeToNewDecoder() {
        long r0 = System.currentTimeMillis();
        n.e(this, "[Decoder ]", "changeToNewDecoder mDecodingQueue.size:" + this.mDecodingQueue.size());
        final CountDownLatch r2 = new CountDownLatch(1);
        this.mAsyncHandler.post(new AnonymousClass7(this, r2));
        r2.await();     // Catch: Exception -> L22
        int r4 = 0;
    L6:
        if (this.mDecodingQueue.size() == 0) goto L20;
        Thread.sleep(5);     // Catch: Exception -> L16
        int r5 = r4 + 1;
    L14:
        Exception e = e;
    L18:
        n.c(this, "[Decoder ]", "changeToNewDecoder sleep exception:" + e.toString());
    L19:
        r4 = r5;
        goto L6
    L11:
        if ((r4 % 30) != 0) goto L19;
        n.c(this, "[Decoder ]", "changeToNewDecoder sleep 150ms -> " + this.mDecodingQueue.size());     // Catch: Exception -> L14
    L16:
        e = move-exception;
        r5 = r4;
        e = e;
        goto L18
    L20:
        final HardDecRender r6 = this.mOuterDecoder;
        this.mNewOutDecoder.setDecoderDataOutCallBack(null);
        this.mOuterDecoder = this.mNewOutDecoder;
        this.mNewOutDecoder = null;
        this.mAsyncHandler.post(new AnonymousClass8(this, r6));
        this.mUsedNewOutDecoder.set(false);
        n.e(this, "[Decoder ]", "changeToNewDecoder end mDecodingQueue.size:" + this.mDecodingQueue.size() + " cost:" + (System.currentTimeMillis() - r0));
        return;
    L22:
        e = move-exception;
        n.c(this, "[Decoder ]", "onFirstDecodedDataOut syncFlag.await exception:" + e.toString());
    }

    private void createDecoderAsync(byte[] r27, int r28, int r29, String r30) {
        long r13 = System.currentTimeMillis();
        if (this.mNewDecoderTextureId != (-1)) goto L14;
        final CountDownLatch r0 = new CountDownLatch(1);
        if (this.mHandler.getLooper().getThread().equals(Thread.currentThread()) == false) goto L7;
    L8:
        n.c(this, "[Decoder ]", "createDecoderAsync thread same");
    L9:
        this.mHandler.post(new AnonymousClass6(this, r0));
        r0.await();     // Catch: Exception -> L12
    L12:
        e = move-exception;
        n.c(this, "[Decoder ]", "createDecoderAsync syncFlag.await exception:" + e.toString());
        goto L14
    L7:
        if (this.mHandler.getLooper().getThread().equals(this.mAsyncHandlerThread.getLooper().getThread()) == false) goto L9;
    L14:
        HardDecRender r1 = this.mNewOutDecoder;
        if (r1 == null) goto L17;
        String r18 = "[Decoder ]";
        boolean r4 = false;
        r1.reset(this.mNewDecoderSurface, r28, r29);
    L27:
        this.mRecIFrame = r4;
        this.mVideoDataCnt = 0;
        this.mIsDecoderNeedReconfig = r4;
        this.mNewOutDecoder.PushFrame(this.mNewDecoderSurface, r27, null, 0, true);
        this.mNewOutDecoder.ConfigDone();
        if (this.mNewOutDecoder.GetAndClearExceptionFlag() == false) goto L30;
        String r2 = r18;
        n.c(this, r2, "createDecoderAsync mNewOutDecoder exception");
        this.mIsDecoderNeedReconfig = true;
        this.mNewOutDecoder.EndofStream();
    L31:
        this.mNewWidth = r28;
        this.mNewHeight = r29;
        this.mNewDecodedOutFirstFrame = r4;
        n.e(this, r2, "createDecoderAsync: width:" + r28 + ", height:" + r29 + ", mine:" + r30 + ", streamId:" + this.mStreamId + " cost Time:" + (System.currentTimeMillis() - r13));
        return;
    L30:
        r2 = r18;
        goto L31
    L17:
        if ("video/hevc".equals(r30) == false) goto L19;
        r18 = "[Decoder ]";
        this.mNewOutDecoder = new H265DecRender(this.mNewDecoderSurface, r28, r29, this.mUserGroupId, this.mStreamId);
        StateMonitor.NotifyCreateRender(this.mStreamId, 1);
        r4 = false;
    L25:
        this.mNewOutDecoder.setStreamId(this.mStreamId);
        this.mNewOutDecoder.setDecoderDataOutCallBack(this);
        goto L27
    L19:
        r18 = "[Decoder ]";
        if ("video/avc".equals(r30) == false) goto L22;
        this.mNewOutDecoder = new H264DecRender(this.mNewDecoderSurface, r28, r29, this.mUserGroupId, this.mStreamId);
        r4 = false;
        StateMonitor.NotifyCreateRender(this.mStreamId, 0);
        goto L25
    L22:
        r4 = false;
        if ("video/x-vnd.on2.vp8".equals(r30) == false) goto L25;
        this.mNewOutDecoder = new VP8DecRender(this.mNewDecoderSurface, r28, r29);
        goto L25
    }

    private void decodeAnalysis() {
        long r0 = this.mBasicVsync;
        long r1 = System.currentTimeMillis();
        if (r0 != 0) goto L5;
        this.mBasicVsync = r1;
        this.mPreVsync = r1;
        this.mPreFramePts = this.mDecoderSurfaceTexture.getTimestamp() / 1000000;
        this.mSum = 0;
        this.mFrameCnt = 0;
        return;
    L5:
        this.mVsyncTime = r1;
        if ((r1 - this.mBasicVsync) < 6000) goto L8;
        this.mBasicVsync = 0;
    L8:
        this.mVsyncTimeDiff = r1 - this.mPreVsync;
        long r2 = (this.mDecoderSurfaceTexture.getTimestamp() / 1000000) - this.mPreFramePts;
        this.mFramePtsDiff = r2;
        long r3 = Math.abs(this.mVsyncTimeDiff - r2);
        this.mDiff = r3;
        if (r3 <= 300) goto L12;
        StringBuilder r4 = new StringBuilder();
        r4.append("Vsync or pts exception,Vsync diff:");
        r4.append(this.mVsyncTimeDiff);
        r4.append(" Frame diff:");
        r4.append(this.mFramePtsDiff);
        String r5 = " Diff:";
    L11:
        r4.append(r5);
        r4.append(this.mDiff);
        n.e(this, "[Decoder ]", r4.toString());
    L15:
        this.mPreVsync = this.mVsyncTime;
        this.mPreFramePts = this.mDecoderSurfaceTexture.getTimestamp() / 1000000;
        return;
    L12:
        long r6 = this.mSum + r3;
        this.mSum = r6;
        int r7 = this.mFrameCnt + 1;
        this.mFrameCnt = r7;
        if (((r6 * 1.0d) / ((double) r7)) <= 150.0d) goto L15;
        r4 = new StringBuilder();
        r5 = "Vsync or pts exception,diff:";
        goto L11
    }

    private void decodeFrameAsync() {
        if (this.mDecodingQueue.size() != 0) goto L6;
        n.c(this, "[Decoder ]", "someThing wrong ,the mDecodingQueue.size == 0! ");
        return;
    L6:
        l r0 = this.mDecodingQueue.peek();
        if (r0 != null) goto L9;
        return;
    L9:
        if (this.mIsDecoderNeedReconfig == false) goto L12;
        n.p(this, "[Decoder ]", "decodeFrameAsync mIsDecoderNeedReconfig true streamId:" + this.mStreamId + ", pts:" + r0.b);
        return;
    L12:
        int r2 = this.mFrames + 1;
        this.mFrames = r2;
        if (this.mNewOutDecoder != null) goto L15;
        return;
    L15:
        if (this.mFirstFrameOut == false) goto L19;
        if (this.mRecIFrame == false) goto L19;
    L51:
        this.mOuterOutPts.set(this.mNewOutDecoder.PushFrame(this.mNewDecoderSurface, r0.a, null, r0.b, false));
        this.mDecodingQueue.poll();
        if (this.mOuterOutPts.get() > 0) goto L57;
        if (this.mNewOutDecoder.GetAndClearExceptionFlag() == false) goto L72;
        n.p(this, "[Decoder ]", "decodeFrameAsync decoder exception! Need to recconfig!");
        this.mIsDecoderNeedReconfig = true;
        this.mNewOutDecoder.EndofStream();
        return;
    L72:
        return;
    L57:
        if (this.mDecoderTimeStampMap.size() > 100) goto L59;
        this.mDecoderTimeStampMap.put(Long.valueOf(this.mOuterOutPts.get()), Long.valueOf(k.b()));
    L61:
        if (this.mFirstFrameOut == true) goto L63;
        StateMonitor.instance().NotifyDecodeDelayFrameCountInfo(this.mStreamId, this.mFrames);
        n.e(this, "[Decoder ]", "decodeFrameAsync first frame out, frames:" + this.mFrames);
    L63:
        this.mLastDecodedTimeStampTime = k.b();
        this.mDecodeCnt++;
        long r1 = k.b();
        this.mCurTime1 = r1;
        if (this.mLastTime1 != 0) goto L67;
        this.mLastTime1 = r1;
    L67:
        if ((r1 - this.mLastTime1) < 1000) goto L74;
        StateMonitor.NotifyDecoderFrameRateOUT(this.mStreamId, this.mDecodeCnt);
        this.mLastTime1 = this.mCurTime1;
        this.mDecodeCnt = 0;
        return;
    L74:
        return;
    L59:
        n.e(this, "[Decoder ]", "decodeFrameAsync mDecoderTimeStampMap full ");
        this.mDecoderTimeStampMap.clear();
    L19:
        if (r2 > 50) goto L51;
        if ((this.mOuterDecoder instanceof VP8DecRender) == false) goto L23;
        int r3 = 0;
    L44:
        if (r3 != 5) goto L46;
        this.mRecIFrame = true;
    L46:
        StringBuilder r5 = new StringBuilder();
        r5.append("handleOuterVideoData streamId:");
        r5.append(this.mStreamId);
        r5.append(", frames:");
        r5.append(this.mFrames);
        r5.append(", type:");
        r5.append(r3);
        r5.append(", len:");
        byte[] r4 = r0.a;
        if (r4 != null) goto L49;
        int r6 = 0;
    L50:
        r5.append(r6);
        r5.append(", pts:");
        r5.append(r0.b);
        n.e(this, "[Decoder ]", r5.toString());
        goto L51
    L49:
        r6 = r4.length;
        goto L50
    L23:
        byte[] r7 = r0.a;
        if (r7 != null) goto L26;
        r3 = 255;
        goto L44
    L26:
        byte r8 = r7[0];
        if (r8 == 0) goto L29;
    L34:
        if (r8 == 0) goto L36;
    L42:
        r3 = -1;
        goto L44
    L36:
        if (r7[1] != 0) goto L42;
        if (r7[2] != 0) goto L42;
        if (r7[3] != 1) goto L42;
        byte r9 = r7[4];
    L33:
        r3 = r9 & 31;
        goto L44
    L29:
        if (r7[1] != 0) goto L34;
        if (r7[2] != 1) goto L34;
        r9 = r7[3];
        goto L33
    }

    private void destoryAsyncEnv() {
        if (this.mNewDecoderTextureId == (-1)) goto L9;
        final CountDownLatch r0 = new CountDownLatch(1);
        this.mHandler.post(new AnonymousClass5(this, r0));
        r0.await();     // Catch: Exception -> L7
    L7:
        e = move-exception;
        n.c(this, "[Decoder ]", "[destoryAsyncEnv syncFlag.await exception:" + e.toString());
    L9:
        HardDecRender r1 = this.mNewOutDecoder;
        if (r1 == null) goto L12;
        r1.release();
        this.mNewOutDecoder = null;
    L12:
        n.c(this, "[Decoder ]", "destoryAsyncEnv end");
    }

    private void destoryGLEnv() {
        Surface r0 = this.mNewDecoderSurface;
        if (r0 == null) goto L5;
        r0.release();
        this.mNewDecoderSurface = null;
    L5:
        SurfaceTexture r1 = this.mNewDecoderSurfaceTexture;
        if (r1 == null) goto L8;
        r1.release();
        this.mNewDecoderSurfaceTexture = null;
    L8:
        int r2 = this.mNewDecoderTextureId;
        if (r2 <= 0) goto L11;
        GLES20.glDeleteTextures(1, new int[]{r2}, 0);
        this.mNewDecoderTextureId = -1;
    L11:
        n.e(this, "[Decoder ]", "destoryGLEnv...");
    }

    private int genExtTexture() {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(36197, r1[0]);
        GLES20.glTexParameterf(36197, 10241, 9729.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        GlUtil.checkGlError("genExtTexture OES");
        return r1[0];
    }

    private int genTexture(int r15, int r16) {
        int[] r1 = new int[1];
        GLES20.glGenTextures(1, r1, 0);
        GLES20.glBindTexture(3553, r1[0]);
        GLES20.glTexParameterf(3553, 10241, 9729.0f);
        GLES20.glTexParameterf(3553, 10240, 9729.0f);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexImage2D(3553, 0, 6408, r15, r16, 0, 6408, 5121, null);
        return r1[0];
    }

    private void handleEndofStream() {
        n.e(this, "[Decoder ]", "handleEndofStream...");
        this.mFirstFrameRendered = false;
        this.mFirstFrameDecodered = false;
    }

    private void handleGetCacheFrame() {
        HardDecRender r0 = this.mOuterDecoder;
        if (r0 == null) goto L20;
        this.mOuterOutPts.set(r0.getCacheFrame());
        if (this.mOuterOutPts.get() > 0) goto L10;
        if (this.mOuterDecoder.GetAndClearExceptionFlag() == false) goto L21;
        n.p(this, "[Decoder ]", "handleGetCacheFrame decoder exception! error error!");
        this.mIsDecoderNeedReconfig = true;
        this.mOuterDecoder.EndofStream();
        return;
    L21:
        return;
    L10:
        if (this.mDecoderTimeStampMap.size() > 100) goto L12;
        this.mDecoderTimeStampMap.put(Long.valueOf(this.mOuterOutPts.get()), Long.valueOf(k.b()));
    L13:
        this.mLastDecodedTimeStampTime = k.b();
        this.mDecodeCnt++;
        long r1 = k.b();
        this.mCurTime1 = r1;
        if (this.mLastTime1 != 0) goto L17;
        this.mLastTime1 = r1;
    L17:
        if ((r1 - this.mLastTime1) < 1000) goto L23;
        StateMonitor.NotifyDecoderFrameRateOUT(this.mStreamId, this.mDecodeCnt);
        this.mLastTime1 = this.mCurTime1;
        this.mDecodeCnt = 0;
        return;
    L23:
        return;
    L12:
        n.e(this, "[Decoder ]", "handleGetCacheFrame mDecoderTimeStampMap full ");
        this.mDecoderTimeStampMap.clear();
        goto L13
    }

    private void handleGetScreenShot(ScreenShotInfo r15) {
        r15.isSuccess = false;     // Catch: Throwable -> L8
        m r1 = this.mVideoSizes;     // Catch: Throwable -> L8
        int r2 = r1.e;     // Catch: Throwable -> L8
        r15.width = r2;     // Catch: Throwable -> L8
        int r3 = r1.f;     // Catch: Throwable -> L8
        r15.height = r3;     // Catch: Throwable -> L8
        r15.pixelBuffer = ByteBuffer.allocateDirect((r2 * r3) * 4);     // Catch: Throwable -> L8
        int[] r4 = new int[1];     // Catch: Throwable -> L8
        GLES20.glGenFramebuffers(1, r4, 0);     // Catch: Throwable -> L8
        m r5 = this.mVideoSizes;     // Catch: Throwable -> L8
        int r6 = genTexture(r5.e, r5.f);     // Catch: Throwable -> L8
        m r7 = this.mVideoSizes;     // Catch: Throwable -> L8
        GLES20.glViewport(0, 0, r7.e, r7.f);     // Catch: Throwable -> L8
        GLES20.glBindFramebuffer(36160, r4[0]);     // Catch: Throwable -> L8
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, r6, 0);     // Catch: Throwable -> L8
        float[] r8 = new float[16];     // Catch: Throwable -> L8
        Matrix.rotateM(r8, 0, this.mSrcTransform, 0, 180.0f, 1.0f, 0.0f, 0.0f);     // Catch: Throwable -> L8
        Matrix.translateM(r8, 0, 0.0f, -1.0f, 0.0f);     // Catch: Throwable -> L8
        if (this.mIsVrStream == true) goto L6;
        this.mVideoScreen.drawFrame(this.mDecoderTextureId, r8, -1);     // Catch: Throwable -> L8
    L6:
        m r9 = this.mVideoSizes;     // Catch: Throwable -> L8
        GLES20.glReadPixels(0, 0, r9.e, r9.f, 6408, 5121, r15.pixelBuffer);     // Catch: Throwable -> L8
        GLES20.glBindFramebuffer(36160, 0);     // Catch: Throwable -> L8
        GLES20.glDeleteFramebuffers(1, r4, 0);     // Catch: Throwable -> L8
        GLES20.glDeleteTextures(1, new int[]{r6}, 0);     // Catch: Throwable -> L8
        r15.isSuccess = true;     // Catch: Throwable -> L8
    L10:
        Object r16 = this.mScreenShotLock;
        monitor-enter(r16);
        this.mScreenShotLock.notifyAll();     // Catch: Throwable -> L15
        monitor-exit(r16);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    L8:
        th = move-exception;
        n.c(this, "[Decoder ]", "handleGetScreenShot exception:" + th.getMessage());
        goto L10
    }

    private void handleOnVideoFrameAvailable(SurfaceTexture r22, long r23) {
        tryLockSurfaceDestoryLock();
        long r7 = System.currentTimeMillis();
        if (this.mSmoothnessCounter.RenderOneFrame(this.mStreamId, r7) == false) goto L6;
        YYVideoLibMgr.instance().onCoefficientOfVariationOfRenderInterval(this.mUserGroupId, this.mStreamId, this.mSmoothnessCounter.GetIntervalMilliTs(), this.mSmoothnessCounter.ComputeCoefficientOfVariationAndReset());
    L6:
        if (this.mFirstFrameRendered == true) goto L9;
        n.e(this, "[Decoder ]", "handleOnVideoFrameAvailable notify first frame out, frames:" + this.mFrames);
        YYVideoLibMgr.instance().onFirstFrameRenderNotify(this.mUserGroupId, this.mStreamId, r7, r7 - this.mFirstFrameTs, this.mFrames);
    L9:
        if (r22 != this.mDecoderSurfaceTexture) goto L52;
        if (this.mVideoWindowSurface == null) goto L52;
        StateMonitor.NotifyPts(this.mStreamId, r23);
        PlayNotify r0 = this.mPlayNotify;     // Catch: Throwable -> L48
        if (r0 == null) goto L17;
        r0.DrawNotify();     // Catch: Throwable -> L48
    L17:
        if (this.mFirstFrameSeeFlag == true) goto L21;
        String r13 = "[Decoder ]";
        YYVideoLibMgr.instance().onFirstFrameSeeNotify(this.mStreamId, r23, this.mFrameWidth, this.mFrameHeight);     // Catch: Throwable -> L46
        this.mFirstFrameSeeFlag = true;     // Catch: Throwable -> L46
    L23:
        if (this.mUsedNewOutDecoder.get() == false) goto L25;
        n.e(this, r13, "handleOnVideoFrameAvailable real render:" + r23);     // Catch: Throwable -> L46
    L25:
        this.mDecoderSurfaceTexture.getTransformMatrix(this.mTmpTransform);     // Catch: Throwable -> L46
        if (Arrays.equals(this.mSrcTransform, this.mTmpTransform) == true) goto L29;
        System.arraycopy(this.mTmpTransform, 0, this.mSrcTransform, 0, 16);     // Catch: Throwable -> L46
        System.arraycopy(this.mSrcTransform, 0, this.mTransform, 0, 16);     // Catch: Throwable -> L46
        updateDisplayRegion();     // Catch: Throwable -> L46
    L29:
        if (this.mSurfaceDestoryedState.get() == true) goto L37;
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);     // Catch: Throwable -> L46
        GlUtil.checkGlErrorNoException("glClearColor");     // Catch: Throwable -> L46
        GLES20.glClear(16640);     // Catch: Throwable -> L46
        GlUtil.checkGlErrorNoException("glClear");     // Catch: Throwable -> L46
        m r1 = this.mVideoSizes;     // Catch: Throwable -> L46
        GLES20.glViewport(r1.a, r1.b, r1.c, r1.d);     // Catch: Throwable -> L46
        GlUtil.checkGlErrorNoException("glViewport");     // Catch: Throwable -> L46
        if (this.mIsVrStream == true) goto L33;
        this.mVideoScreen.drawFrame(this.mDecoderTextureId, this.mTransform, -1);     // Catch: Throwable -> L46
    L33:
        this.mVideoWindowSurface.swapBuffers();     // Catch: Throwable -> L46
        a r2 = this.mVideoInfoCallback;     // Catch: Throwable -> L46
        if (r2 == null) goto L37;
        r2.f(this.mStreamId, r23);     // Catch: Throwable -> L46
    L37:
        if (this.mFirstFrameRendered == true) goto L39;
        StateMonitor.instance();     // Catch: Throwable -> L46
        StateMonitor.NotifyFirstFrameRendered(this.mStreamId, k.a());     // Catch: Throwable -> L46
        n.e(this, r13, "handleOnVideoFrameAvailable first frame render cost time:" + (System.currentTimeMillis() - r7));     // Catch: Throwable -> L46
    L39:
        this.mRenderCnt++;     // Catch: Throwable -> L46
        long r3 = k.b();     // Catch: Throwable -> L46
        this.mCurTime = r3;     // Catch: Throwable -> L46
        if (this.mLastTime != 0) goto L43;
        this.mLastTime = r3;     // Catch: Throwable -> L46
    L43:
        if ((r3 - this.mLastTime) < 1000) goto L54;
        StateMonitor.instance().NotifyRenderFrameRate(this.mStreamId, this.mRenderCnt);     // Catch: Throwable -> L46
        this.mLastTime = this.mCurTime;     // Catch: Throwable -> L46
        this.mRenderCnt = 0;     // Catch: Throwable -> L46
    L54:
        this.mFirstFrameRendered = true;
        tryUnlockSurfaceDestroyLock();
        return;
    L46:
        th = th;
    L50:
        tryUnlockSurfaceDestroyLock();
        n.c(this, r13, "handleOnVideoFrameAvailable exception:" + th.getMessage());
        handleVideoSurfaceDestroyed(null);
        goto L54
    L21:
        r13 = "[Decoder ]";
    L48:
        th = th;
        r13 = "[Decoder ]";
    L52:
        if (this.mFirstFrameRendered == true) goto L54;
        n.e(this, "[Decoder ]", "handleOnVideoFrameAvailable Frame Loss, eaten frames:" + this.mFrames);
        goto L54
    }

    private void handleOuterVideoData(byte[] r14, long r15) {
        if (this.mIsDecoderNeedReconfig == false) goto L6;
        n.p(this, "[Decoder ]", "handleOuterVideoData mIsDecoderNeedReconfig true streamId:" + this.mStreamId + ", pts:" + r15);
        return;
    L6:
        int r1 = this.mFrames + 1;
        this.mFrames = r1;
        HardDecRender r4 = this.mOuterDecoder;
        if (r4 != null) goto L9;
        n.c(this, "[Decoder ]", "handleOuterVideoData mOuterDecoder:" + this.mOuterDecoder);
        return;
    L9:
        if (this.mFirstFrameOut == false) goto L13;
        if (this.mRecIFrame == false) goto L13;
    L44:
        this.mOuterOutPts.set(this.mOuterDecoder.PushFrame(this.mDecoderSurface, r14, null, r15, false));
        if (this.mOuterOutPts.get() > 0) goto L50;
        if (this.mOuterDecoder.GetAndClearExceptionFlag() == false) goto L64;
        n.p(this, "[Decoder ]", "handleOuterVideoData decoder exception! Need to recconfig!");
        this.mIsDecoderNeedReconfig = true;
        this.mOuterDecoder.EndofStream();
        return;
    L64:
        return;
    L50:
        if (this.mDecoderTimeStampMap.size() > 100) goto L52;
        this.mDecoderTimeStampMap.put(Long.valueOf(this.mOuterOutPts.get()), Long.valueOf(k.b()));
    L54:
        if (this.mFirstFrameOut == true) goto L56;
        StateMonitor.instance().NotifyDecodeDelayFrameCountInfo(this.mStreamId, this.mFrames);
        n.e(this, "[Decoder ]", "handleOuterVideoData first frame out, frames:" + this.mFrames);
    L56:
        this.mFirstFrameOut = true;
        this.mLastDecodedTimeStampTime = k.b();
        this.mDecodeCnt++;
        long r2 = k.b();
        this.mCurTime1 = r2;
        if (this.mLastTime1 != 0) goto L60;
        this.mLastTime1 = r2;
    L60:
        if ((r2 - this.mLastTime1) < 1000) goto L66;
        StateMonitor.NotifyDecoderFrameRateOUT(this.mStreamId, this.mDecodeCnt);
        this.mLastTime1 = this.mCurTime1;
        this.mDecodeCnt = 0;
        return;
    L66:
        return;
    L52:
        n.e(this, "[Decoder ]", "handleOuterVideoData mDecoderTimeStampMap full ");
        this.mDecoderTimeStampMap.clear();
    L13:
        if (r1 > 50) goto L44;
        if ((r4 instanceof VP8DecRender) == false) goto L17;
        int r3 = 0;
    L37:
        if (r3 != 5) goto L39;
        this.mRecIFrame = true;
    L39:
        StringBuilder r5 = new StringBuilder();
        r5.append("handleOuterVideoData streamId:");
        r5.append(this.mStreamId);
        r5.append(", frames:");
        r5.append(this.mFrames);
        r5.append(", type:");
        r5.append(r3);
        r5.append(", len:");
        if (r14 != null) goto L42;
        int r6 = 0;
    L43:
        r5.append(r6);
        r5.append(", pts:");
        r5.append(r15);
        n.e(this, "[Decoder ]", r5.toString());
        goto L44
    L42:
        r6 = r14.length;
        goto L43
    L17:
        if (r14 != null) goto L19;
        r3 = 255;
        goto L37
    L19:
        byte r7 = r14[0];
        if (r7 == 0) goto L22;
    L27:
        if (r7 == 0) goto L29;
    L35:
        r3 = -1;
        goto L37
    L29:
        if (r14[1] != 0) goto L35;
        if (r14[2] != 0) goto L35;
        if (r14[3] != 1) goto L35;
        byte r8 = r14[4];
    L26:
        r3 = r8 & 31;
        goto L37
    L22:
        if (r14[1] != 0) goto L27;
        if (r14[2] != 1) goto L27;
        r8 = r14[3];
        goto L26
    }

    private void handleVideoConfig(VideoHeaderInfo r4) {
        n.e(this, "[Decoder ]", "handleVideoConfig width:" + r4.width + ", height:" + r4.height + ", mine:" + r4.mime + ", streamId:" + this.mStreamId);
        this.mFrameWidth = r4.width;
        this.mFrameHeight = r4.height;
        this.mFirstFrameTs = System.currentTimeMillis();
        this.mFrames = 0;
        this.mFirstFrameDecodered = false;
        this.mSmoothnessCounter.ResetToInitialState();
    }

    private void handleVideoSurfaceChanged(SurfaceScaleInfo r6) {
        tryLockSurfaceDestoryLock();
        n.e(this, "[Decoder ]", "handleVideoSurfaceChanged , streamId:" + this.mStreamId + " surface:" + r6.surface);
        if (this.mSurfaceDestoryedState.get() == false) goto L7;
        tryUnlockSurfaceDestroyLock();
        n.e(this, "[Decoder ]", "handleVideoSurfaceChanged mSurfaceDestoryedState:" + this.mSurfaceDestoryedState.get());
        return;
    L7:
        if (this.mVideoSurface != r6.surface) goto L9;
    L18:
        tryUnlockSurfaceDestroyLock();
        this.mSurfaceScaleInfo = r6;
        updateDisplayRegion();
        SurfaceTexture r7 = this.mDecoderSurfaceTexture;
        if (r7 != null) goto L21;
        return;
    L21:
        if (this.mFirstFrameRendered == false) goto L28;
        handleOnVideoFrameAvailable(r7, 0);
        return;
    L28:
        return;
    L9:
        if (this.mVideoWindowSurface == null) goto L25;
        this.mEglCore.makeCurrent(this.mEnvSurface);
        this.mVideoWindowSurface.release();
        this.mVideoWindowSurface = null;
    L25:
    L16:
        th = move-exception;
        tryUnlockSurfaceDestroyLock();
        n.c(this, "[Decoder ]", "handleVideoSurfaceChanged exception:" + th.getMessage());
        goto L18
    L12:
        if (r6.surface.isValid() == false) goto L14;
        WindowSurface r0 = new WindowSurface(this.mEglCore, r6.surface, false);     // Catch: Throwable -> L16
        this.mVideoWindowSurface = r0;     // Catch: Throwable -> L16
        r0.makeCurrent();     // Catch: Throwable -> L16
        this.mVideoSurface = r6.surface;     // Catch: Throwable -> L16
    L24:
        goto L18
    L14:
        n.c(this, "[Decoder ]", "surface may be destroyed");     // Catch: Throwable -> L16
        goto L24
    }

    private void handleVideoSurfaceCreated() {
        this.mSurfaceDestoryedState.set(false);
    }

    private void handleVideoSurfaceDestroyed(Surface r5) {
        tryLockSurfaceDestoryLock();
        n.e(this, "[Decoder ]", "handleVideoSurfaceDestroyed , streamId:" + this.mStreamId + " surface:" + r5);
        WindowSurface r6 = this.mVideoWindowSurface;
        if (r6 == null) goto L5;
        r6.checkCurrentEgl();
        this.mEglCore.makeCurrent(this.mEnvSurface);
        this.mVideoWindowSurface.release();
        this.mVideoWindowSurface = null;
    L5:
        this.mVideoSurface = null;
        SurfaceScaleInfo r7 = this.mSurfaceScaleInfo;
        if (r7 == null) goto L8;
        r7.videoView = null;
        r7.surface = null;
    L8:
        tryUnlockSurfaceDestroyLock();
        Object r8 = this.mSurfaceDestroyLock;
        monitor-enter(r8);
        this.mSurfaceDestroyLock.notifyAll();     // Catch: Throwable -> L13
        monitor-exit(r8);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    private void handleVideoSurfaceRedraw() {
        SurfaceTexture r0 = this.mDecoderSurfaceTexture;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.mFirstFrameRendered == false) goto L9;
        handleOnVideoFrameAvailable(r0, 0);
        return;
    }

    /* JADX WARN: Not initialized variable reg: 18, insn: 0x00fb: MOVE (r2 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:40:0x00fb */
    private void notifyVideoRender(long r20) {
        String r12 = "[Decoder ]";
        if (r20 == 0) goto L26;
    L23:
        e = e;
        String r2 = r12;
    L41:
        n.e(this, r2, "notifyVideoRender exception:" + e.toString());
        return;
    L5:
        if (r20 == this.mTempPts) goto L26;
        if (this.mVideoWindowSurface == null) goto L26;
        if (this.mDecoderTimeStampMap.get(Long.valueOf(r20)) == null) goto L26;
        this.mTempPts = r20;     // Catch: Exception -> L23
        Iterator<Map.Entry<Long, Long>> r16 = this.mDecoderTimeStampMap.entrySet().iterator();     // Catch: Exception -> L23
    L12:
        if (r16.hasNext() == false) goto L54;
        Map.Entry<Long, Long> r1 = r16.next();     // Catch: Exception -> L23
        if (r1.getKey().longValue() != r20) goto L19;
        String r18 = r12;
        onVideoRenderNotify(this.mUserGroupId, this.mStreamId, r20, k.b(), r1.getValue().longValue(), this.mIgnoreStatistic);     // Catch: Exception -> L39
        this.mIgnoreStatistic = false;     // Catch: Exception -> L39
    L18:
        r16.remove();     // Catch: Exception -> L39
    L22:
        r12 = r18;
        goto L12
    L19:
        r18 = r12;
        if (r1.getKey().longValue() >= r20) goto L22;
    L54:
        return;
    L26:
        if (this.mOuterOutPts.get() != this.mTempPts) goto L28;
        return;
    L28:
        if (this.mOuterOutPts.get() == 0) goto L52;
        onVideoRenderNotify(this.mUserGroupId, this.mStreamId, this.mOuterOutPts.get(), k.b(), this.mLastDecodedTimeStampTime, this.mIgnoreStatistic);     // Catch: Exception -> L39
        if (this.mIgnoreStatistic == true) goto L32;
        r2 = "[Decoder ]";
    L35:
        this.mTempPts = this.mOuterOutPts.get();     // Catch: Exception -> L37
        this.mDecoderTimeStampMap.remove(Long.valueOf(this.mOuterOutPts.get()));     // Catch: Exception -> L37
        return;
    L37:
        e = e;
        goto L41
    L32:
        r2 = "[Decoder ]";
        n.e(this, r2, "IgnoreStat mStreamId:" + this.mStreamId + " pts:" + r20);     // Catch: Exception -> L37
        this.mIgnoreStatistic = false;     // Catch: Exception -> L37
        goto L35
    L52:
        return;
    L39:
        e = e;
        r2 = r18;
        goto L41
    }

    private void notifyViewStateChange(int r4) {
        if (this.mViewState != r4) goto L5;
        return;
    L5:
        this.mViewState = r4;
        if (r4 != 0) goto L8;
        this.mIgnoreStatistic = true;
    L8:
        YYVideoLibMgr.instance().onViewStateNotify(this.mStreamId, this.mViewState);
    }

    private void onVideoRenderNotify(long r16, long r18, long r20, long r22, long r24, boolean r26) {
        ArrayList<VideoRenderNotify> r1 = this.mVideoRenderNotifys;
        if (r1 != null) goto L5;
        return;
    L5:
        r1.add(new VideoRenderNotify(r16, r18, r20, r22, r24, r26));
        Iterator<VideoRenderNotify> r2 = this.mVideoRenderNotifys.iterator();
        if (r2.hasNext() == true) goto L9;
        return;
    L9:
        if ((r20 - r2.next().mPts) >= 500) goto L16;
        if (this.mVideoRenderNotifys.size() >= 15) goto L16;
        if (this.mFirstFrameDecodered == false) goto L16;
        return;
    L16:
        if (this.mFirstFrameDecodered == true) goto L18;
        n.e(this, "[Decoder ]", "first frame finish decode");
        this.mFirstFrameDecodered = true;
    L18:
        YYVideoLibMgr.instance().onVideoRenderNotify(this.mVideoRenderNotifys);
        this.mVideoRenderNotifys.clear();
    }

    private void releaseDecoderStaffs() {
        Surface r0 = this.mDecoderSurface;
        if (r0 == null) goto L5;
        r0.release();
        this.mDecoderSurface = null;
    L5:
        SurfaceTexture r1 = this.mDecoderSurfaceTexture;
        if (r1 == null) goto L8;
        r1.release();
        this.mDecoderSurfaceTexture = null;
    L8:
        int r2 = this.mDecoderTextureId;
        if (r2 <= 0) goto L11;
        GLES20.glDeleteTextures(1, new int[]{r2}, 0);
        this.mDecoderTextureId = -1;
    L11:
        n.e(this, "[Decoder ]", "releaseDecoderStaffs...");
    }

    private void tryLockSurfaceDestoryLock() {
        if (this.mSurfaceDestoryedLock.getHoldCount() != 0) goto L6;
        this.mSurfaceDestoryedLock.lock();
        return;
    }

    private void tryUnlockSurfaceDestroyLock() {
    L9:
    L6:
        e = move-exception;
        n.p(this, "[Decoder ]", "tryUnlockSurfaceDestroyLock exception:" + e.toString());
        return;
    L3:
        if (this.mSurfaceDestoryedLock.getHoldCount() == 0) goto L13;
        this.mSurfaceDestoryedLock.unlock();     // Catch: IllegalMonitorStateException -> L6
        goto L9
    }

    private void updateDisplayRegion() {
        SurfaceScaleInfo r1 = this.mSurfaceScaleInfo;
        if (r1 != null) goto L5;
        return;
    L5:
        VideoConstant.OrientationType r2 = r1.orientationType;
        if (r2 != VideoConstant.OrientationType.Force) goto L8;
    L20:
        int r3 = r1.rotateAngle;
        if (r3 != 0) goto L23;
    L25:
        m r4 = this.mVideoSizes;
        int r5 = r4.e;
        int r6 = r4.f;
    L26:
        VideoSizeUtils.Size r7 = VideoSizeUtils.CalcFitSize(r5, r6, r1.width, r1.height, r1.scaleMode);
        Matrix.translateM(this.mTransform, 0, this.mSrcTransform, 0, 0.5f, 0.5f, 0.0f);
        Matrix.rotateM(this.mTransform, 0, this.mSurfaceScaleInfo.rotateAngle, 0.0f, 0.0f, 1.0f);
        Matrix.translateM(this.mTransform, 0, -0.5f, -0.5f, 0.0f);
    L27:
        m r8 = this.mVideoSizes;
        r8.a = r7.x;
        r8.b = r7.y;
        r8.c = r7.width;
        r8.d = r7.height;
        return;
    L23:
        if (r3 == 180) goto L25;
        m r9 = this.mVideoSizes;
        r5 = r9.f;
        r6 = r9.e;
        goto L26
    L8:
        if (r2 != VideoConstant.OrientationType.Auto) goto L19;
        m r10 = this.mVideoSizes;
        boolean r11 = true;
        if (r10.e >= r10.f) goto L12;
        boolean r12 = true;
    L14:
        if (r1.width < r1.height) goto L17;
        r11 = false;
    L17:
        if (r12 == r11) goto L19;
    L12:
        r12 = false;
    L19:
        m r13 = this.mVideoSizes;
        r7 = VideoSizeUtils.CalcFitSize(r13.e, r13.f, r1.width, r1.height, r1.scaleMode);
        goto L27
    }

    private void updateSurfaceTexture() {
        decodeAnalysis();
        SurfaceTexture r0 = this.mDecoderSurfaceTexture;
        handleOnVideoFrameAvailable(r0, r0.getTimestamp() / 1000000);
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public VideoDecoderCenterExt.HardDecoderStaffVersion getHardDecodeType() {
        return VideoDecoderCenterExt.HardDecoderStaffVersion.GPURENDER;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public Bitmap getScreenShot() {
        Bitmap r1 = null;
        ScreenShotInfo r0 = new ScreenShotInfo(0 == true ? 1 : 0);
        r0.isSuccess = false;
        if (this.mReady.get() == false) goto L17;
        Object r2 = this.mScreenShotLock;
        monitor-enter(r2);
        RenderHandler r3 = this.mHandler;     // Catch: Throwable -> L13
        r3.sendMessage(r3.obtainMessage(4, r0));     // Catch: Throwable -> L13
        this.mScreenShotLock.wait(500);     // Catch: Throwable -> L9
    L11:
        monitor-exit(r2);     // Catch: Throwable -> L13
        goto L17
    L9:
        th = move-exception;
        n.e(this, "[Decoder ]", "getScreenShot wait exception:" + th.getMessage());     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L17:
        if (r0.isSuccess == false) goto L22;
        r1 = Bitmap.createBitmap(r0.width, r0.height, Bitmap.Config.ARGB_8888);
        if (r1 == null) goto L21;
        r1.copyPixelsFromBuffer(r0.pixelBuffer);
        goto L22
    L21:
        n.c(this, "[Decoder ]", "Bitmap.createBitmap failed!");
    L22:
        n.e(this, "[Decoder ]", "GetScreenShot isSuccess:" + r0.isSuccess + " width:" + r0.width + " height:" + r0.height);
        return r1;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public long getUserGroupId() {
        return this.mUserGroupId;
    }

    public void handleSetVideoInfoCallback(a r3) {
        n.e(this, "[Decoder ]", " handleSetVideoInfoCallback");
        this.mVideoInfoCallback = r3;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public boolean isDecoderNeedReconfig() {
        return this.mIsDecoderNeedReconfig;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onCreateRenderAhead(int r1, int r2, String r3) {
    }

    @Override // com.yy.videoplayer.decoder.HardDecRender.IDecoderDataOutCallBack
    public void onFirstDecodedDataOut() {
        n.e(this, "[Decoder ]", "newOuterDecoder onFirstDecodedDataOut");
        changeGlEnv();
        this.mNewDecodedOutFirstFrame = true;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture r7) {
        System.currentTimeMillis();
        r7.updateTexImage();
        if (this.mFirstFrameOut != true) goto L11;
        m r0 = this.mVideoSizes;
        int r2 = r0.e;
        int r3 = this.mFrameWidth;
        if (r2 == r3) goto L7;
    L8:
        r0.e = r3;
        r0.f = this.mFrameHeight;
        updateDisplayRegion();
    L9:
        renderFrame();
        goto L11
    L7:
        if (r0.f == this.mFrameHeight) goto L9;
    L11:
        if (this.mVideoWindowSurface == null) goto L13;
        notifyVideoRender(r7.getTimestamp() / 1000000);
    L13:
        System.currentTimeMillis();
        if (this.mImage != null) goto L16;
        m r1 = this.mVideoSizes;
        YMFImageBuffer r8 = new YMFImageBuffer(r1.e, r1.f, 36, false);
        this.mImage = r8;
        r8.mHardware = true;
        r8.mDirectHardRender = true;
    L16:
        this.mDecoderListener.c(this.mStreamId, this.mImage);
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onStreamEnd() {
        if (this.mReady.get() == false) goto L6;
        n.e(this, "[Decoder ]", "OnStreamEnd");
        RenderHandler r0 = this.mHandler;
        r0.sendMessage(r0.obtainMessage(7));
        return;
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceChanged(Surface r3, int r4, int r5, int r6, VideoConstant.OrientationType r7, VideoConstant.ScaleMode r8) {
        if (this.mReady.get() == false) goto L6;
        n.e(this, "[Decoder ]", "OnSurfaceChanged width:" + r4 + " height:" + r5);
        SurfaceScaleInfo r0 = new SurfaceScaleInfo(null);
        r0.surface = r3;
        r0.width = r4;
        r0.height = r5;
        r0.rotateAngle = r6;
        r0.orientationType = r7;
        r0.scaleMode = r8;
        notifyViewStateChange(0);
        RenderHandler r9 = this.mHandler;
        r9.sendMessage(r9.obtainMessage(1, r0));
        return;
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceCreated(Surface r2) {
        notifyViewStateChange(0);
        if (this.mReady.get() == false) goto L6;
        RenderHandler r3 = this.mHandler;
        r3.sendMessage(r3.obtainMessage(10));
        return;
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceDestroyed(Surface r4, boolean r5) {
        if (this.mReady.get() == false) goto L5;
        this.mHandler.removeMessages(9);
        RenderHandler r6 = this.mHandler;
        r6.sendMessage(r6.obtainMessage(2, r4));
        tryLockSurfaceDestoryLock();
        this.mSurfaceDestoryedState.set(true);
        tryUnlockSurfaceDestroyLock();
        n.e(this, "[Decoder ]", "OnSurfaceDestroyed mSurfaceDestoryedState true");
    L6:
        e.c().g();
        StateMonitor.NotifyClearPts(this.mStreamId);
        notifyViewStateChange(1);
        return;
    L5:
        n.c(this, "[Decoder ]", "OnSurfaceDestroyed mReady == false!");
        goto L6
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceParentSizeChanged(View r1, int r2, int r3, int r4, VideoConstant.OrientationType r5, VideoConstant.ScaleMode r6) {
        if (this.mReady.get() == false) goto L9;
        SurfaceScaleInfo r7 = this.mSurfaceScaleInfo;
        if (r7 != null) goto L7;
        return;
    L7:
        r7.rotateAngle = r4;
        r7.orientationType = r5;
        r7.scaleMode = r6;
        updateDisplayRegion();
        return;
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceRedraw() {
        if (this.mReady.get() == false) goto L6;
        RenderHandler r0 = this.mHandler;
        r0.sendMessage(r0.obtainMessage(3));
        return;
    }

    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onVideoConfig(final byte[] r17, final int r18, final int r19, final String r20) {
        if (this.mReady.get() == false) goto L45;
        n.e(this, "[Decoder ]", "OnVideoConfig width:" + r18 + " height:" + r19 + " mime:" + r20 + " streamId:" + this.mStreamId + " data:" + HardDecRender.bin2hex(r17));
        if (this.mOuterDecoder != null) goto L18;
        if ("video/hevc".equals(r20) == false) goto L10;
        this.mOuterDecoder = new H265DecRender(this.mDecoderSurface, r18, r19, this.mUserGroupId, this.mStreamId);
        StateMonitor.NotifyCreateRender(this.mStreamId, 1);
    L15:
        this.mOuterDecoder.setStreamId(this.mStreamId);
    L16:
        ?? r9 = 0;
    L40:
        YMFStreamManager.g().c(this.mStreamId, this);
        this.mRecIFrame = r9;
        this.mVideoDataCnt = 0;
        this.mOuterOutPts.set(0);
        this.mFrames = r9;
        this.mIsDecoderNeedReconfig = r9;
        this.mFirstFrameOut = r9;
        this.mVideoRenderNotifys.clear();
        this.mOuterDecoder.PushFrame(this.mDecoderSurface, r17, null, 0, true);
        this.mOuterDecoder.ConfigDone();
        if (this.mOuterDecoder.GetAndClearExceptionFlag() == false) goto L43;
        this.mIsDecoderNeedReconfig = true;
        this.mOuterDecoder.EndofStream();
    L43:
        VideoHeaderInfo r0 = new VideoHeaderInfo(null);
        r0.header = r17;
        r0.width = r18;
        r0.height = r19;
        r0.mime = r20;
        RenderHandler r1 = this.mHandler;
        r1.sendMessage(r1.obtainMessage(5, r0));
        return;
    L10:
        if ("video/avc".equals(r20) == false) goto L13;
        this.mOuterDecoder = new H264DecRender(this.mDecoderSurface, r18, r19, this.mUserGroupId, this.mStreamId);
        StateMonitor.NotifyCreateRender(this.mStreamId, 0);
        goto L15
    L13:
        if ("video/x-vnd.on2.vp8".equals(r20) == false) goto L15;
        this.mOuterDecoder = new VP8DecRender(this.mDecoderSurface, r18, r19);
        goto L15
    L18:
        if (r18 < r19) goto L20;
    L21:
        if (r18 >= r19) goto L23;
    L33:
        r9 = 0;
        if (this.mAsyncHandler != null) goto L36;
    L39:
        this.mUsedNewOutDecoder.set(false);
        this.mOuterDecoder.reset(this.mDecoderSurface, r18, r19);
        goto L40
    L36:
        if (this.mDecodingQueue.size() == 0) goto L38;
        n.p(this, "[Decoder ]", "createDecoderAsync clean mDecodingQueue");
        this.mDecodingQueue.clear();
    L38:
        this.mAsyncHandler.post(new AnonymousClass2(this));
        goto L39
    L23:
        if (this.mFrameWidth < this.mFrameHeight) goto L33;
    L25:
        if (this.mFirstFrameOut == false) goto L33;
        if (this.mAsyncHandler == null) goto L16;
        if (this.mDecodingQueue.size() == 0) goto L31;
        n.p(this, "[Decoder ]", "createDecoderAsync clean mDecodingQueue");
        this.mDecodingQueue.clear();
    L31:
        this.mAsyncHandler.post(new AnonymousClass1(this, r17, r18, r19, r20));
        this.mNewDecodedOutFirstFrame = false;
        this.mUsedNewOutDecoder.set(true);
        return;
    L20:
        if (this.mFrameWidth < this.mFrameHeight) goto L25;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public long onVideoDataArrived(byte[] r7, long r8, VideoConstant.ExtraData r10) {
        if (this.mReady.get() == false) goto L28;
        long r2 = this.mVideoDataCnt;
        this.mVideoDataCnt = 1 + r2;
        if ((r2 % 500) != 0) goto L7;
    L12:
        n.e(this, "[Decoder ]", "OnVideoDataArrived streamId:" + this.mStreamId + ", pts:" + r8);
    L14:
        if (this.mUsedNewOutDecoder.get() == false) goto L21;
        if (this.mNewDecodedOutFirstFrame == true) goto L21;
        l r11 = new l();
        r11.a = r7;
        r11.b = r8;
        this.mDecodingQueue.add(r11);
        Handler r12 = this.mAsyncHandler;
        if (r12 == null) goto L26;
        r12.post(new AnonymousClass3(this));
        handleGetCacheFrame();
    L26:
        if (this.mUsedNewOutDecoder.get() == true) goto L29;
        handleOuterVideoData(r7, r8);
    L29:
        return r8;
    L21:
        if (this.mUsedNewOutDecoder.get() == false) goto L26;
        if (this.mNewDecodedOutFirstFrame != true) goto L26;
        changeToNewDecoder();
        goto L26
    L7:
        if (this.mFirstFrameOut == false) goto L11;
        if (this.mRecIFrame == true) goto L14;
    L11:
        if (this.mFrames > 50) goto L14;
    L28:
        n.p(this, "[Decoder ]", "mReady false, OnVideoDataArrived streamId:" + this.mStreamId + ", pts:" + r8);
        goto L29
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void quit() {
        if (this.mReady.get() == false) goto L26;
        Object r0 = this.mQuitLock;
        monitor-enter(r0);
    L23:
        th = move-exception;
        throw th;
    L19:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWayGpu Quit exception:" + th.getMessage());     // Catch: Throwable -> L23
    L21:
        monitor-exit(r0);     // Catch: Throwable -> L23
        return;
    L7:
        if (this.mOuterDecoder == null) goto L9;
        StateMonitor.NotifyReleaseRender(this.mStreamId);     // Catch: Throwable -> L19
        this.mOuterDecoder.release();     // Catch: Throwable -> L19
        this.mOuterDecoder.EndofStream();     // Catch: Throwable -> L19
        this.mOuterDecoder = null;     // Catch: Throwable -> L19
    L9:
        Handler r1 = this.mAsyncHandler;     // Catch: Throwable -> L19
        if (r1 == null) goto L17;
        r1.removeCallbacksAndMessages(null);     // Catch: Throwable -> L19
        final CountDownLatch r2 = new CountDownLatch(1);     // Catch: Throwable -> L19
        this.mAsyncHandler.post(new AnonymousClass4(this, r2));     // Catch: Throwable -> L19
        r2.await();     // Catch: Exception -> L14 Throwable -> L19
    L16:
        this.mAsyncHandlerThread.quit();     // Catch: Throwable -> L19
        this.mAsyncHandlerThread = null;     // Catch: Throwable -> L19
        this.mAsyncHandler = null;     // Catch: Throwable -> L19
        goto L17
    L14:
        e = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWayGpu Quit syncFlag.await():" + e.toString());     // Catch: Throwable -> L19
    L17:
        RenderHandler r3 = this.mHandler;     // Catch: Throwable -> L19
        r3.sendMessage(r3.obtainMessage(8));     // Catch: Throwable -> L19
        this.mQuitLock.wait(500);     // Catch: Throwable -> L19
        n.e(this, "[Decoder ]", "HardDecodeWayGpu Quit");     // Catch: Throwable -> L19
    }

    public void renderFrame() {
        this.vsyncCnt++;
        long r0 = System.currentTimeMillis();
        if ((r0 - this.vsyncT) <= 6000) goto L5;
        this.vsyncT = r0;
        n.e(this, "[Decoder ]", "vsync count in 6 seconds " + this.vsyncCnt);
        this.vsyncCnt = 0;
    L5:
        updateSurfaceTexture();
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.prepare();     // Catch: Throwable -> L23
        this.mHandler = new RenderHandler(this);     // Catch: Throwable -> L23
        this.mIsDecoderNeedReconfig = true;     // Catch: Throwable -> L23
        this.mReady.set(true);     // Catch: Throwable -> L23
        InitEGL();     // Catch: Throwable -> L23
        n.e(this, "[Decoder ]", "HardDecodeWayGpu construct done GLThread");     // Catch: Throwable -> L23
        Object r0 = this.mStartLock;     // Catch: Throwable -> L23
        monitor-enter(r0);     // Catch: Throwable -> L23
        this.mStartLock.notifyAll();     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        Looper.loop();     // Catch: Throwable -> L23
        this.mReady.set(false);     // Catch: Throwable -> L23
        n.e(this, "[Decoder ]", "HardDecodeWayGpu end GLThread");
        DeInitEGL();     // Catch: Throwable -> L10
    L12:
        Object r1 = this.mQuitLock;
        monitor-enter(r1);
        this.mQuitLock.notifyAll();     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    L10:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWayGpu DeInitEGL exception:" + th.getMessage());
        goto L12
    L20:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWayGpu end looper exception:" + th.getMessage() + " " + th.toString());     // Catch: Throwable -> L38
        n.e(this, "[Decoder ]", "HardDecodeWayGpu end GLThread");
        DeInitEGL();     // Catch: Throwable -> L28
    L31:
        monitor-enter(this.mQuitLock);
        this.mQuitLock.notifyAll();     // Catch: Throwable -> L35
        return;
    L35:
        th = move-exception;
        throw th;
    L28:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWayGpu DeInitEGL exception:" + th.getMessage());
    L38:
        th = move-exception;
        n.e(this, "[Decoder ]", "HardDecodeWayGpu end GLThread");
        DeInitEGL();     // Catch: Throwable -> L42
    L45:
        monitor-enter(this.mQuitLock);
        this.mQuitLock.notifyAll();     // Catch: Throwable -> L49
        throw th;
    L49:
        th = move-exception;
        throw th;
    L42:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWayGpu DeInitEGL exception:" + th.getMessage());
        goto L45
    }

    public void setDecoderListener(c r1) {
        this.mDecoderListener = r1;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setPlayNotify(PlayNotify r1) {
        this.mPlayNotify = r1;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setVideoIds(long r3, long r5) {
        n.e(this, "[Decoder ]", "SetVideoIds userGroupId:" + r3 + ", streamId:" + r5);
        this.mUserGroupId = r3;
        this.mStreamId = r5;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setVideoInfoCallback(a r3) {
        if (this.mReady.get() == false) goto L6;
        n.e(this, "[Decoder ]", "setVideoInfoCallback");
        RenderHandler r0 = this.mHandler;
        r0.sendMessage(r0.obtainMessage(11, r3));
        return;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setVrStream(boolean r3) {
        n.e(this, "[Decoder ]", "vrStream:" + r3);
        this.mIsVrStream = r3;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void start() {
        n.e(this, "[Decoder ]", "HardDecodeWayGpu Start...");
        HandlerThread r0 = this.mAsyncHandlerThread;     // Catch: Exception -> L11
        if (r0 == null) goto L6;
        r0.quitSafely();     // Catch: Exception -> L11
        this.mAsyncHandlerThread = null;     // Catch: Exception -> L11
    L6:
        Thread r1 = this.mThread;     // Catch: Exception -> L11
        if (r1 == null) goto L9;
        r1.interrupt();     // Catch: Exception -> L11
        this.mThread = null;     // Catch: Exception -> L11
    L9:
        this.mAsyncHandler = null;     // Catch: Exception -> L11
    L13:
        b r2 = new b("YY_yylivesdk_HardDecodeWayGpu_AsyncThread", "\u200bcom.yy.videoplayer.decoder.HardDecodeWayGpu", "com.yy.videoplayer.decoder.HardDecodeWayGpu#start");
        this.mAsyncHandlerThread = r2;
        f.h(r2, "\u200bcom.yy.videoplayer.decoder.HardDecodeWayGpu").start();
        this.mAsyncHandler = new Handler(this.mAsyncHandlerThread.getLooper());
        f r3 = new f(this, "\u200bcom.yy.videoplayer.decoder.HardDecodeWayGpu", "com.yy.videoplayer.decoder.HardDecodeWayGpu#start");
        this.mThread = r3;
        r3.setName(f.f("YY_yylivesdk_HardDecodeWayGpu_Thread", "\u200bcom.yy.videoplayer.decoder.HardDecodeWayGpu"));
        Object r4 = this.mStartLock;
        monitor-enter(r4);
        f.h(this.mThread, "\u200bcom.yy.videoplayer.decoder.HardDecodeWayGpu").start();     // Catch: Throwable -> L17
        this.mStartLock.wait(500);     // Catch: Throwable -> L17
    L19:
        monitor-exit(r4);     // Catch: Throwable -> L22
        n.e(this, "[Decoder ]", "HardDecodeWayGpu Start done");
        return;
    L17:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWayGpu thread start exception:" + th.getMessage());     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }
}
