package com.yy.videoplayer.decoder;

import android.graphics.Bitmap;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import com.yy.base.taskexecutor.hook.f;
import com.yy.videoplayer.VideoRenderNotify;
import com.yy.videoplayer.YMFStreamManager;
import com.yy.videoplayer.a;
import com.yy.videoplayer.c;
import com.yy.videoplayer.render.YMFBackImgRender;
import com.yy.videoplayer.render.YMFImageBuffer;
import com.yy.videoplayer.stat.e;
import com.yy.videoplayer.utils.k;
import com.yy.videoplayer.utils.l;
import com.yy.videoplayer.utils.m;
import com.yy.videoplayer.utils.n;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class HardDecodeWaySimplified implements Runnable, HardDecodeWay {
    private YMFBackImgRender mBackImgRender;
    private Surface mCurrentRenderSurface;
    private HardDecRender mDecoder;
    private boolean mDecoderIsStopState;
    private c mDecoderListener;
    private boolean mFirstDecodedFrame;
    private boolean mFirstFrameOut;
    private boolean mFirstFrameSeeFlag;
    private long mFirstFrameTs;
    private int mFrames;
    private RenderHandler mHandler;
    private final Object mHandlerLock;
    private boolean mIgnoreStatistic;
    private YMFImageBuffer mImage;
    private boolean mIsDecoderNeedReconfig;
    private long mLastTime;
    private PlayNotify mPlayNotify;
    private final AtomicBoolean mReady;
    private int mRenderCnt;
    private final Object mScreenShotLock;
    private final SmoothnessCounter mSmoothnessCounter;
    private final Object mStartLock;
    private long mStreamId;
    private final Object mSurfaceChangLock;
    private final AtomicBoolean mSurfaceChangStart;
    private final Object mSurfaceLock;
    private SurfaceScaleInfo mSurfaceScaleInfo;
    private Thread mThread;
    private Handler mUiHandler;
    private long mUserGroupId;
    private long mVideoDataCnt;
    private VideoHeaderInfo mVideoHeaderInfo;
    private a mVideoInfoCallback;
    private final ArrayList<VideoRenderNotify> mVideoRenderNotifys;
    private m mVideoSizes;
    private int mViewState;

    private static class QcomHAL10BitFormat {
        private QcomHAL10BitFormat() {
        }
    }

    private static class RenderHandler extends Handler {
        private final WeakReference<HardDecodeWaySimplified> mWeakWay;

        public RenderHandler(HardDecodeWaySimplified r2) {
            this.mWeakWay = new WeakReference(r2);
        }

        @Override // android.os.Handler
        public void handleMessage(Message r5) {
            int r0 = r5.what;
            if (8 != r0) goto L8;
            Looper r6 = Looper.myLooper();
            if (r6 == null) goto L27;
            r6.quit();
            return;
        L27:
            return;
        L8:
            HardDecodeWaySimplified r1 = this.mWeakWay.get();
            if (r1 != null) goto L13;
            n.p(this, "[Decoder ]", "handleMessage: hardDecodeWay is null");
            return;
        L13:
            if (HardDecodeWaySimplified.access$500(r1) == false) goto L16;
            n.q(this, "[Decoder ]", "handleMessage: drop msg(%d) for mDecoderIsStopState : ", new Object[]{Integer.valueOf(r0)});
            return;
        L16:
            switch(r0) {
                case 1: goto L25;
                case 2: goto L24;
                case 3: goto L23;
                case 4: goto L22;
                case 5: goto L21;
                case 6: goto L20;
                case 7: goto L19;
                case 8: goto L35;
                case 9: goto L18;
                default: goto L35;
            };
        L18:
            HardDecodeWaySimplified.access$900(r1, (SurfaceScaleInfo) r5.obj);
            return;
        L19:
            HardDecodeWaySimplified.access$1300(r1);
            return;
        L20:
            l r7 = (l) r5.obj;
            HardDecodeWaySimplified.access$1100(r1, r7.a, r7.b);
            return;
        L21:
            HardDecodeWaySimplified.access$1000(r1, (VideoHeaderInfo) r5.obj);
            return;
        L22:
            HardDecodeWaySimplified.access$1200(r1, (ScreenShotInfo) r5.obj);
            return;
        L23:
            HardDecodeWaySimplified.access$600(r1);
            return;
        L24:
            HardDecodeWaySimplified.access$800(r1, (SurfaceDestroyInfo) r5.obj);
            return;
        L25:
            HardDecodeWaySimplified.access$700(r1, (SurfaceScaleInfo) r5.obj);
            return;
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

    private static class SurfaceDestroyInfo {
        boolean drawBlackImg;
        public Surface surface;

        private SurfaceDestroyInfo() {
        }

        /* synthetic */ SurfaceDestroyInfo(AnonymousClass1 r1) {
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

    public HardDecodeWaySimplified() {
        this.mViewState = 1;
        this.mFrames = -1;
        this.mReady = new AtomicBoolean(false);
        this.mSurfaceChangStart = new AtomicBoolean(false);
        this.mSurfaceChangLock = new Object();
        this.mStartLock = new Object();
        this.mSurfaceLock = new Object();
        this.mScreenShotLock = new Object();
        this.mHandlerLock = new Object();
        this.mVideoRenderNotifys = new ArrayList();
        this.mThread = null;
        this.mUiHandler = null;
        this.mVideoSizes = new m();
        this.mSurfaceScaleInfo = new SurfaceScaleInfo(null);
        this.mSmoothnessCounter = new SmoothnessCounter(5000);
        this.mVideoInfoCallback = null;
        this.mImage = null;
    }

    static /* synthetic */ void access$1000(HardDecodeWaySimplified r0, VideoHeaderInfo r1) {
        r0.handleVideoConfig(r1);
    }

    static /* synthetic */ void access$1100(HardDecodeWaySimplified r0, byte[] r1, long r2) {
        r0.handleVideoData(r1, r2);
    }

    static /* synthetic */ void access$1200(HardDecodeWaySimplified r0, ScreenShotInfo r1) {
        r0.handleGetScreenShot(r1);
    }

    static /* synthetic */ void access$1300(HardDecodeWaySimplified r0) {
        r0.handleEndofStream();
    }

    static /* synthetic */ void access$400(HardDecodeWaySimplified r0, int r1, int r2, int r3, int r4) {
        r0.onSurfaceViewSetLayoutParams(r1, r2, r3, r4);
    }

    static /* synthetic */ boolean access$500(HardDecodeWaySimplified r0) {
        return r0.mDecoderIsStopState;
    }

    static /* synthetic */ void access$600(HardDecodeWaySimplified r0) {
        r0.handleVideoSurfaceRedraw();
    }

    static /* synthetic */ void access$700(HardDecodeWaySimplified r0, SurfaceScaleInfo r1) {
        r0.handleVideoSurfaceChanged(r1);
    }

    static /* synthetic */ void access$800(HardDecodeWaySimplified r0, SurfaceDestroyInfo r1) {
        r0.handleVideoSurfaceDestroyed(r1);
    }

    static /* synthetic */ void access$900(HardDecodeWaySimplified r0, SurfaceScaleInfo r1) {
        r0.handleSurfaceViewSizeChanged(r1);
    }

    private VideoSizeUtils.Size calcVideoSizeUtils(int r3, int r4, int r5, int r6, VideoConstant.ScaleMode r7, int r8, VideoConstant.OrientationType r9) {
        if (r9 != VideoConstant.OrientationType.Force) goto L5;
    L14:
        if (r8 != 0) goto L16;
    L19:
        return VideoSizeUtils.CalcFitSize(r3, r4, r5, r6, r7);
    L16:
        if (r8 == 180) goto L19;
        return VideoSizeUtils.CalcFitSize(r4, r3, r5, r6, r7);
    L5:
        if (r9 != VideoConstant.OrientationType.Auto) goto L19;
        boolean r10 = true;
        if (r3 >= r4) goto L9;
        boolean r1 = true;
    L10:
        if (r5 < r6) goto L13;
        r10 = false;
    L13:
        if (r1 == r10) goto L19;
    L9:
        r1 = false;
        goto L10
    }

    private void handleEndofStream() {
        n.e(this, "[Decoder ]", "handleEndofStream : mFirstFrameOut = " + this.mFirstFrameOut + " mVideoHeaderInfo = " + this.mVideoHeaderInfo + " mDecoder = " + this.mDecoder);
        this.mDecoderIsStopState = true;
        HardDecRender r0 = this.mDecoder;
        if (r0 == null) goto L6;
        r0.EndofStream();
        return;
    }

    private void handleGetScreenShot(ScreenShotInfo r4) {
        r4.isSuccess = false;     // Catch: Throwable -> L5
        n.c(this, "[Decoder ]", "handleGetScreenShot Not Supported");     // Catch: Throwable -> L5
    L7:
        Object r5 = this.mScreenShotLock;
        monitor-enter(r5);
        this.mScreenShotLock.notifyAll();     // Catch: Throwable -> L12
        monitor-exit(r5);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    L5:
        th = move-exception;
        n.c(this, "[Decoder ]", "handleGetScreenShot exception:" + th.getMessage());
        goto L7
    }

    private void handleOnVideoFrameDraw(long r27) {
        if (r27 <= 0) goto L13;
        onVideoRenderNotify(this.mUserGroupId, this.mStreamId, r27, k.b(), k.b(), this.mIgnoreStatistic);
        if (this.mIgnoreStatistic == false) goto L7;
        n.e(this, "[Decoder ]", "IgnoreStat mStreamId:" + this.mStreamId + " pts:" + r27);
        this.mIgnoreStatistic = false;
    L7:
        boolean r7 = true;
        this.mRenderCnt++;
        long r2 = k.b();
        if ((r2 - this.mLastTime) < 1000) goto L14;
        StateMonitor.NotifyDecoderFrameRateOUT(this.mStreamId, this.mRenderCnt);
        int r0 = this.mRenderCnt;
        if (this.mCurrentRenderSurface != this.mBackImgRender.getEglOffScreenSurface()) goto L12;
        r0 = 0;
    L12:
        StateMonitor.instance().NotifyRenderFrameRate(this.mStreamId, r0);
        this.mLastTime = r2;
        this.mRenderCnt = 0;
    L14:
        long r1 = System.currentTimeMillis();
        if (this.mSmoothnessCounter.RenderOneFrame(this.mStreamId, r1) == false) goto L18;
        YYVideoLibMgr.instance().onCoefficientOfVariationOfRenderInterval(this.mUserGroupId, this.mStreamId, this.mSmoothnessCounter.GetIntervalMilliTs(), this.mSmoothnessCounter.ComputeCoefficientOfVariationAndReset());
    L18:
        if (this.mFirstFrameOut == true) goto L21;
        YYVideoLibMgr.instance().onFirstFrameRenderNotify(this.mUserGroupId, this.mStreamId, r1, r1 - this.mFirstFrameTs, this.mFrames);
        StateMonitor.instance().NotifyDecodeDelayFrameCountInfo(this.mStreamId, this.mFrames);
        notifyDecoderFormat();
        n.e(this, "[Decoder ]", "handleOnVideoFrameAvailable draw, eaten frames:" + this.mFrames);
    L21:
        if (this.mFirstFrameSeeFlag == false) goto L23;
    L25:
        PlayNotify r3 = this.mPlayNotify;
        if (r3 == null) goto L28;
        r3.DrawNotify();
    L28:
        a r4 = this.mVideoInfoCallback;
        if (r4 == null) goto L31;
        r4.f(this.mStreamId, r27);
    L31:
        this.mFirstFrameOut = r7;
        return;
    L23:
        if (this.mCurrentRenderSurface == this.mBackImgRender.getEglOffScreenSurface()) goto L25;
        n.e(this, "[Decoder ]", "handleOnVideoFrameAvailable: mFirstFrameSeeFlag pts = " + r27 + " mVideoSizes = " + this.mVideoSizes.toString());
        this.mFirstFrameSeeFlag = r7;
        YYVideoLibMgr r5 = YYVideoLibMgr.instance();
        long r6 = this.mStreamId;
        m r8 = this.mVideoSizes;
        r5.onFirstFrameSeeNotify(r6, r27, r8.e, r8.f);
        goto L25
    L13:
        r7 = true;
        goto L14
    }

    private void handleSurfaceViewSizeChanged(SurfaceScaleInfo r4) {
        n.f(this, "[Decoder ]", "handleSurfaceViewSizeChanged: parentViewSize old: %dx%d new: %dx%d", new Object[]{Integer.valueOf(this.mSurfaceScaleInfo.parentWidth), Integer.valueOf(this.mSurfaceScaleInfo.parentHeight), Integer.valueOf(r4.parentWidth), Integer.valueOf(r4.parentHeight)});
        SurfaceScaleInfo r0 = this.mSurfaceScaleInfo;
        r0.videoView = r4.videoView;
        r0.parentWidth = r4.parentWidth;
        r0.parentHeight = r4.parentHeight;
        r0.rotateAngle = r4.rotateAngle;
        r0.orientationType = r4.orientationType;
        r0.scaleMode = r4.scaleMode;
        updateDisplayRegion();
    }

    private void handleVideoConfig(VideoHeaderInfo r14) {
        n.e(this, "[Decoder ]", "handleVideoConfig: width:" + r14.width + ", height:" + r14.height + ", mine:" + r14.mime + ", streamId:" + this.mStreamId + ", data:" + HardDecRender.bin2hex(r14.header));
        this.mVideoHeaderInfo = r14;
        releaseDecoderStaffs();
        HardDecRender r0 = this.mDecoder;
        if (r0 != null) goto L5;
    L6:
        Surface r1 = this.mSurfaceScaleInfo.surface;
        if (r1 != null) goto L9;
    L11:
        Surface r2 = VideoDecoderCenterExt.getRenderSurface(this.mStreamId);
        if (r2 == null) goto L15;
        this.mSurfaceScaleInfo.surface = r2;
        StringBuilder r3 = new StringBuilder();
        r3.append("handleVideoConfig: surface get from YLightweightVideoViewExt : mStreamId = ");
        r3.append(this.mStreamId);
    L14:
        n.p(this, "[Decoder ]", r3.toString());
    L20:
        n.e(this, "[Decoder ]", "handleVideoConfig: create mDecoder for " + r14.mime + ", surface = " + r2);
        if (r14.mime.compareTo("video/avc") != 0) goto L25;
        HardDecRender r4 = new H264DecRender(r2);
    L23:
        this.mDecoder = r4;
        this.mDecoder.setStreamId(this.mStreamId);
        this.mCurrentRenderSurface = r2;
    L28:
        m r5 = this.mVideoSizes;
        int r6 = r5.e;
        if (r6 == r14.width) goto L31;
    L32:
        n.f(this, "[Decoder ]", "handleVideoConfig: mVideoSizes %dx%d to %dx%d", new Object[]{Integer.valueOf(r6), Integer.valueOf(this.mVideoSizes.f), Integer.valueOf(r14.width), Integer.valueOf(r14.height)});
        m r7 = this.mVideoSizes;
        r7.e = r14.width;
        r7.f = r14.height;
        if (this.mCurrentRenderSurface == this.mBackImgRender.getEglOffScreenSurface()) goto L35;
        updateDisplayRegion();
    L35:
        this.mFirstFrameTs = System.currentTimeMillis();
        this.mDecoder.PushFrame(this.mCurrentRenderSurface, r14.header, null, 0, true);
        this.mDecoder.ConfigDone();
        this.mFrames = 0;
        this.mFirstFrameOut = false;
        this.mIsDecoderNeedReconfig = false;
        this.mVideoDataCnt = 0;
        if (this.mDecoder.GetAndClearExceptionFlag() == false) goto L39;
        this.mIsDecoderNeedReconfig = true;
        this.mDecoder.EndofStream();
        return;
    L39:
        this.mSmoothnessCounter.ResetToInitialState();
        return;
    L31:
        if (r5.f == r14.height) goto L35;
    L25:
        if (r14.mime.compareTo("video/hevc") != 0) goto L41;
        r4 = new H265DecRender(r2, r14.width, r14.height);
        goto L23
    L41:
        n.p(this, "[Decoder ]", "WARNING! handleVideoConfig Decoder is null.");
        return;
    L15:
        r2 = this.mBackImgRender.getEglOffScreenSurface();
        r3 = new StringBuilder();
        r3.append("handleVideoConfig: SurfaceScaleInfo.surface is null or invalid, use default OffScreenSurface.");
        if (r2 != null) goto L18;
        String r8 = "NULL";
    L19:
        r3.append(r8);
        goto L14
    L18:
        r8 = r2.toString();
        goto L19
    L9:
        if (r1.isValid() == false) goto L11;
        r2 = this.mSurfaceScaleInfo.surface;
        goto L20
    L5:
        if (r0.getCodeType().equals(r14.mime) == true) goto L28;
        goto L6
    }

    private void handleVideoData(byte[] r12, long r13) {
        if (this.mImage != null) goto L5;
        m r3 = this.mVideoSizes;
        YMFImageBuffer r0 = new YMFImageBuffer(r3.e, r3.f, 36, false);
        this.mImage = r0;
        r0.mHardware = true;
        r0.mDirectHardRender = true;
    L5:
        c r1 = this.mDecoderListener;
        if (r1 == null) goto L9;
        r1.c(this.mStreamId, this.mImage);
    L9:
        if (this.mDecoder != null) goto L11;
        return;
    L11:
        if (this.mIsDecoderNeedReconfig == true) goto L47;
        int r2 = this.mFrames + 1;
        this.mFrames = r2;
        if (this.mFirstFrameOut == true) goto L23;
        if (r2 > 50) goto L23;
        StringBuilder r4 = new StringBuilder();
        r4.append("processVideoData streamId:");
        r4.append(this.mStreamId);
        r4.append(", frames:");
        r4.append(this.mFrames);
        r4.append(", len:");
        if (r12 != null) goto L20;
        int r5 = 0;
    L21:
        r4.append(r5);
        r4.append(", pts:");
        r4.append(r13);
        n.e(this, "[Decoder ]", r4.toString());
        goto L23
    L20:
        r5 = r12.length;
    L23:
        if (this.mFirstDecodedFrame == true) goto L25;
        YYVideoLibMgr.instance().onFirstFrameDecodeNotify(this.mStreamId, r13, k.b());
        this.mFirstDecodedFrame = true;
        n.e(this, "[Decoder ]", "handleVideoData: onFirstFrameDecodeNotify:" + this.mFrames);
    L25:
        long r14 = this.mDecoder.PushFrame(this.mCurrentRenderSurface, r12, null, r13, false);
        if (this.mSurfaceChangStart.get() == false) goto L36;
        this.mSurfaceChangStart.set(false);
        Object r15 = this.mSurfaceChangLock;
        monitor-enter(r15);
        this.mSurfaceChangLock.notify();     // Catch: Throwable -> L32
        monitor-exit(r15);     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    L36:
        if (r14 <= 0) goto L39;
        handleOnVideoFrameDraw(r14);
        return;
    L39:
        if (this.mDecoder.GetAndClearExceptionFlag() == false) goto L46;
        this.mIsDecoderNeedReconfig = true;
        this.mDecoder.EndofStream();
        return;
    L46:
        return;
    }

    private void handleVideoSurfaceChanged(SurfaceScaleInfo r8) {
        n.e(this, "[Decoder ]", "handleVideoSurfaceChanged : " + r8.surface.toString() + " width = " + r8.width + " height = " + r8.height);
        SurfaceScaleInfo r0 = this.mSurfaceScaleInfo;
        r0.surface = r8.surface;
        r0.width = r8.width;
        r0.height = r8.height;
        if (this.mVideoHeaderInfo != null) goto L7;
        n.p(this, "[Decoder ]", "handleVideoSurfaceChanged : mVideoHeaderInfo is null");
        return;
    L7:
        if (r8.surface.isValid() == true) goto L11;
        n.p(this, "[Decoder ]", "handleVideoSurfaceChanged : surface is invalid");
        return;
    L11:
        if (this.mDecoder != null) goto L31;
        return;
    L31:
    L21:
        e = move-exception;
        Surface r2 = VideoDecoderCenterExt.getRenderSurface(this.mStreamId);
        if (r2 == null) goto L29;
        HardDecRender r3 = this.mDecoder;
        m r4 = this.mVideoSizes;
        int r5 = r3.reset(r2, r4.e, r4.f);
        n.d(this, "[Decoder ]", "handleVideoSurfaceChanged: reset decoder error(%d) %s %s", new Object[]{Integer.valueOf(r5), e.getMessage(), r2.toString()});
        this.mSurfaceScaleInfo.surface = r2;
        this.mCurrentRenderSurface = r2;
        if (r5 >= 0) goto L29;
        e.printStackTrace();
        throw e;
    L29:
        this.mDecoder.setStreamId(this.mStreamId);
        return;
    L15:
        if (this.mCurrentRenderSurface != r8.surface) goto L17;
    L19:
        this.mDecoder.setOutputSurface(r8.surface);     // Catch: Exception -> L21
        this.mCurrentRenderSurface = r8.surface;     // Catch: Exception -> L21
        goto L29
    L17:
        if (this.mBackImgRender.getEglOffScreenSurface() != this.mCurrentRenderSurface) goto L19;
        this.mSurfaceChangStart.set(true);     // Catch: Exception -> L21
        goto L19
    }

    private void handleVideoSurfaceDestroyed(SurfaceDestroyInfo r5) {
        Surface r0 = this.mBackImgRender.getEglOffScreenSurface();
        n.e(this, "[Decoder ]", "handleVideoSurfaceDestroyed: surfaceDestroyInfo " + r5.surface + " drawBlackImg:" + r5.drawBlackImg);
        Object r1 = this.mSurfaceLock;
        monitor-enter(r1);
        this.mSurfaceScaleInfo.surface = null;     // Catch: Throwable -> L14
        setOffScreenSurfaceMode(r0);     // Catch: Throwable -> L14
        if (r5.drawBlackImg == false) goto L11;
        Surface r2 = r5.surface;     // Catch: Throwable -> L14
        if (r2 == null) goto L11;
        if (r2.isValid() == false) goto L11;
        this.mBackImgRender.drawBackImg(r5.surface);     // Catch: Throwable -> L14
    L11:
        this.mSurfaceLock.notifyAll();     // Catch: Throwable -> L14
        monitor-exit(r1);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }

    private void handleVideoSurfaceRedraw() {
    }

    private void init() {
        this.mVideoRenderNotifys.clear();
        this.mSurfaceScaleInfo = new SurfaceScaleInfo(null);
        this.mVideoSizes = new m();
        this.mVideoHeaderInfo = null;
        this.mIsDecoderNeedReconfig = false;
        this.mCurrentRenderSurface = null;
        this.mDecoderIsStopState = false;
        this.mFirstDecodedFrame = false;
        this.mFirstFrameSeeFlag = false;
        YMFBackImgRender r0 = new YMFBackImgRender();
        this.mBackImgRender = r0;
        r0.init(this.mHandler);
        this.mFrames = -1;
    }

    private void notifyDecoderFormat() {
        HardDecRender r0 = this.mDecoder;
        if (r0 != null) goto L5;
        return;
    L5:
        MediaFormat r1 = r0.getMediaFormat();
        if (r1 != null) goto L8;
        return;
    L8:
        int r2 = r1.getInteger("color-format");
        if (r2 != 279) goto L12;
        String r3 = String.format("HDR(%s)", new Object[]{"ARGB10"});
    L54:
        StateMonitor.notifyDecoderFormat(this.mStreamId, r3);
        return;
    L12:
        if (r2 != 280) goto L15;
        r3 = String.format("HDR(%s)", new Object[]{"RGBX10"});
        goto L54
    L15:
        if (r2 != 281) goto L18;
        r3 = String.format("HDR(%s)", new Object[]{"XRGB10"});
        goto L54
    L18:
        if (r2 != 282) goto L21;
        r3 = String.format("HDR(%s)", new Object[]{"BGRA10"});
        goto L54
    L21:
        if (r2 != 283) goto L24;
        r3 = String.format("HDR(%s)", new Object[]{"ABGR10"});
        goto L54
    L24:
        if (r2 != 284) goto L27;
        r3 = String.format("HDR(%s)", new Object[]{"BGRX10"});
        goto L54
    L27:
        if (r2 != 285) goto L30;
        r3 = String.format("HDR(%s)", new Object[]{"XBGR10"});
        goto L54
    L30:
        if (r2 != 287) goto L33;
        r3 = String.format("HDR(%s)", new Object[]{"420P010"});
        goto L54
    L33:
        if (r2 != 292) goto L36;
        r3 = String.format("HDR(%s)", new Object[]{"420P010UBWC"});
        goto L54
    L36:
        if (r2 != 2141391881) goto L39;
        r3 = String.format("HDR(%s)", new Object[]{"420TP10UBWC"});
        goto L54
    L39:
        if (r2 != 2141391882) goto L42;
        r3 = String.format("HDR(%s)", new Object[]{"420P010VENUS"});
        goto L54
    L42:
        if (r2 != 54) goto L45;
        r3 = String.format("HDR(%s)", new Object[]{"YUVP010"});
        goto L54
    L45:
        if (r2 != 21) goto L47;
    L53:
        r3 = String.format("SDR(%s)", new Object[]{"NV12"});
        goto L54
    L47:
        if (r2 == 2135033992) goto L53;
        if (r2 != 19) goto L52;
        r3 = String.format("SDR(%s)", new Object[]{"I420"});
        goto L54
    L52:
        r3 = String.format(Locale.getDefault(), "SDR?(%d)", new Object[]{Integer.valueOf(r2)});
        goto L54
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

    private void onSurfaceViewSetLayoutParams(int r6, int r7, int r8, int r9) {
        View r0 = this.mSurfaceScaleInfo.videoView;
        if (r0 != null) goto L6;
        n.p(this, "[Decoder ]", "updateDisplayRegion: ignore. videoView is null");
        return;
    L6:
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0.getLayoutParams();
        if (r1.leftMargin != r6) goto L16;
        if (r1.topMargin != r7) goto L16;
        if (r1.width != r8) goto L16;
        if (r1.height != r9) goto L16;
        return;
    L16:
        if (this.mSurfaceChangStart.get() == false) goto L29;
        n.p(this, "[Decoder ]", "onSurfaceViewSetLayoutParams : surfaceChangLock");
        Object r2 = this.mSurfaceChangLock;
        monitor-enter(r2);
        this.mSurfaceChangLock.wait(500);     // Catch: Throwable -> L21 InterruptedException -> L23
    L25:
        monitor-exit(r2);     // Catch: Throwable -> L21
        goto L29
    L23:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;
    L29:
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(r8, r9);
        r3.setMargins(r6, r7, 0, 0);
        r0.setLayoutParams(r3);
        n.e(this, "[Decoder ]", "updateDisplayRegion : parentWidth:" + this.mSurfaceScaleInfo.parentWidth + " parentHeight:" + this.mSurfaceScaleInfo.parentHeight + " viewX :" + r6 + " viewY :" + r7 + " viewWidth :" + r8 + " viewHeight :" + r9);
    }

    private void onVideoRenderNotify(long r16, long r18, long r20, long r22, long r24, boolean r26) {
        this.mVideoRenderNotifys.add(new VideoRenderNotify(r16, r18, r20, r22, r24, r26));
        Iterator<VideoRenderNotify> r1 = this.mVideoRenderNotifys.iterator();
        if (r1.hasNext() == true) goto L6;
        return;
    L6:
        if ((r20 - r1.next().mPts) < 500) goto L8;
    L10:
        YYVideoLibMgr.instance().onVideoRenderNotify(this.mVideoRenderNotifys);
        this.mVideoRenderNotifys.clear();
        return;
    L8:
        if (this.mVideoRenderNotifys.size() >= 15) goto L10;
    }

    private void releaseDecoderStaffs() {
        HardDecRender r0 = this.mDecoder;
        if (r0 == null) goto L6;
        r0.releaseOnCurrentThread();
        this.mDecoder = null;
        return;
    }

    private boolean sendMessageToHandleThread(int r3) {
        return sendMessageToHandleThread(false, r3, null);
    }

    private boolean sendMessageToHandleThread(int r2, Object r3) {
        return sendMessageToHandleThread(false, r2, r3);
    }

    private boolean sendMessageToHandleThread(boolean r2, int r3) {
        return sendMessageToHandleThread(r2, r3, null);
    }

    private boolean sendMessageToHandleThread(boolean r3, int r4, Object r5) {
        if (this.mReady.get() == false) goto L18;
        Object r0 = this.mHandlerLock;
        monitor-enter(r0);
        RenderHandler r1 = this.mHandler;     // Catch: Throwable -> L15
        if (r1 == null) goto L13;
        if (r3 == false) goto L10;
        r1.removeMessages(r4);     // Catch: Throwable -> L15
    L10:
        RenderHandler r6 = this.mHandler;     // Catch: Throwable -> L15
        boolean r7 = r6.sendMessage(r6.obtainMessage(r4, r5));     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r7;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L18:
        n.p(this, "[Decoder ]", "sendMessageToHandleThread: lost  mReady " + this.mReady.get() + " mHandler " + this.mHandler + " msg " + r4);
        return false;
    }

    private void setOffScreenSurfaceMode(Surface r6) {
        HardDecRender r0 = this.mDecoder;
        if (r0 != null) goto L13;
        return;
    L13:
        r0.setOutputSurface(r6);     // Catch: Exception -> L6
    L9:
        this.mCurrentRenderSurface = r6;
        return;
    L6:
        e = move-exception;
        int r1 = this.mDecoder.reset();
        n.d(this, "[Decoder ]", "setOffScreenSurfaceMode: reset decoder error(%d) %s", new Object[]{Integer.valueOf(r1), e.getMessage()});
        if (r1 >= 0) goto L9;
        e.printStackTrace();
        throw e;
    }

    private void updateDisplayRegion() {
        if (this.mVideoHeaderInfo == null) goto L15;
        SurfaceScaleInfo r0 = this.mSurfaceScaleInfo;
        if (r0.videoView == null) goto L15;
        VideoConstant.ScaleMode r7 = r0.scaleMode;
        if (r7 != VideoConstant.ScaleMode.ClipToBounds) goto L10;
        m r1 = this.mVideoSizes;
        int r3 = r1.e;
        int r4 = r1.f;
        int r5 = r0.parentWidth;
        int r6 = r0.parentHeight;
        r7 = VideoConstant.ScaleMode.AspectFit;
    L11:
        VideoSizeUtils.Size r2 = calcVideoSizeUtils(r3, r4, r5, r6, r7, r0.rotateAngle, r0.orientationType);
        m r8 = this.mVideoSizes;
        final int r9 = r2.x;
        r8.a = r9;
        final int r10 = r2.y;
        r8.b = r10;
        final int r11 = r2.width;
        r8.c = r11;
        final int r12 = r2.height;
        r8.d = r12;
        Handler r13 = this.mUiHandler;
        if (r13 == null) goto L17;
        r13.post(new AnonymousClass1(this, r9, r10, r11, r12));
        return;
    L17:
        return;
    L10:
        m r14 = this.mVideoSizes;
        r3 = r14.e;
        r4 = r14.f;
        r5 = r0.parentWidth;
        r6 = r0.parentHeight;
    L15:
        n.p(this, "[Decoder ]", "updateDisplayRegion: ignore. " + this.mVideoHeaderInfo + " " + this.mSurfaceScaleInfo.videoView);
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public VideoDecoderCenterExt.HardDecoderStaffVersion getHardDecodeType() {
        return VideoDecoderCenterExt.HardDecoderStaffVersion.SIMPLIFIED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public Bitmap getScreenShot() {
        Bitmap r1 = null;
        ScreenShotInfo r0 = new ScreenShotInfo(0 == true ? 1 : 0);
        r0.isSuccess = false;
        if (sendMessageToHandleThread(4, r0) == false) goto L20;
        Object r3 = this.mScreenShotLock;
        monitor-enter(r3);
        this.mScreenShotLock.wait(500);     // Catch: Throwable -> L9 Exception -> L11 InterruptedException -> L13
    L15:
        monitor-exit(r3);     // Catch: Throwable -> L9
        goto L20
    L9:
        th = move-exception;
        throw th;
    L13:
        e = move-exception;
        n.d(this, "[Decoder ]", "getScreenShot: InterruptedException: %s", new Object[]{e.toString()});     // Catch: Throwable -> L9
        Thread.currentThread().interrupt();     // Catch: Throwable -> L9
    L11:
        e = move-exception;
        n.d(this, "[Decoder ]", "getScreenShot: Exception: %s", new Object[]{e.toString()});     // Catch: Throwable -> L9
    L20:
        if (r0.isSuccess == false) goto L25;
        r1 = Bitmap.createBitmap(r0.width, r0.height, Bitmap.Config.ARGB_8888);
        if (r1 == null) goto L24;
        r1.copyPixelsFromBuffer(r0.pixelBuffer);
        goto L25
    L24:
        n.c(this, "[Decoder ]", "Bitmap.createBitmap failed!");
    L25:
        n.e(this, "[Decoder ]", "GetScreenShot isSuccess:" + r0.isSuccess + " width:" + r0.width + " height:" + r0.height);
        return r1;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public long getUserGroupId() {
        return this.mUserGroupId;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public boolean isDecoderNeedReconfig() {
        return this.mIsDecoderNeedReconfig;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onCreateRenderAhead(int r1, int r2, String r3) {
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onStreamEnd() {
        n.e(this, "[Decoder ]", "OnStreamEnd");
        sendMessageToHandleThread(7);
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceChanged(Surface r1, int r2, int r3, int r4, VideoConstant.OrientationType r5, VideoConstant.ScaleMode r6) {
        StringBuilder r7 = new StringBuilder();
        r7.append("OnSurfaceChanged width:");
        r7.append(r2);
        r7.append(" height:");
        r7.append(r3);
        r7.append(" Surface:");
        if (r1 != null) goto L5;
        String r8 = "NULL";
    L6:
        r7.append(r8);
        n.e(this, "[Decoder ]", r7.toString());
        notifyViewStateChange(0);
        return;
    L5:
        r8 = r1.toString();
        goto L6
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceCreated(Surface r3) {
        n.e(this, "[Decoder ]", "onSurfaceCreated: " + r3);
        notifyViewStateChange(0);
        SurfaceScaleInfo r0 = new SurfaceScaleInfo(null);
        r0.surface = r3;
        sendMessageToHandleThread(true, 1, r0);
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceDestroyed(Surface r7, boolean r8) {
        n.e(this, "[Decoder ]", "OnSurfaceDestroyed : surface " + r7 + " isKeepImage " + r8);
        SurfaceDestroyInfo r0 = new SurfaceDestroyInfo(null);
        r0.surface = r7;
        r0.drawBlackImg = r8 ^ true;
        if (sendMessageToHandleThread(2, r0) == false) goto L18;
        Object r1 = this.mSurfaceLock;
        monitor-enter(r1);
        this.mSurfaceLock.wait(2000);     // Catch: Throwable -> L8 Exception -> L10 InterruptedException -> L12
    L14:
        monitor-exit(r1);     // Catch: Throwable -> L8
    L23:
        notifyViewStateChange(1);
        e.c().g();
        return;
    L8:
        th = move-exception;
        throw th;
    L12:
        e = move-exception;
        n.d(this, "[Decoder ]", "onSurfaceDestroyed: InterruptedException: %s", new Object[]{e.toString()});     // Catch: Throwable -> L8
        Thread.currentThread().interrupt();     // Catch: Throwable -> L8
    L10:
        e = move-exception;
        n.d(this, "[Decoder ]", "onSurfaceDestroyed: Exception: %s", new Object[]{e.toString()});     // Catch: Throwable -> L8
        goto L14
    L18:
        if (r8 == true) goto L23;
        YMFBackImgRender r9 = new YMFBackImgRender();     // Catch: Exception -> L21
        r9.init(null);     // Catch: Exception -> L21
        r9.drawBackImg(r7);     // Catch: Exception -> L21
        r9.release();     // Catch: Exception -> L21
    L21:
        e = move-exception;
        n.d(this, "[Decoder ]", "onSurfaceDestroyed: drawBackImg: %s", new Object[]{e.toString()});
        goto L23
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceParentSizeChanged(View r5, int r6, int r7, int r8, VideoConstant.OrientationType r9, VideoConstant.ScaleMode r10) {
        n.f(this, "[Decoder ]", "onSurfaceParentSizeChanged: %dx%d %d %s %s", new Object[]{Integer.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r8), r9.toString(), r10.toString()});
        SurfaceScaleInfo r0 = new SurfaceScaleInfo(null);
        r0.videoView = r5;
        r0.parentWidth = r6;
        r0.parentHeight = r7;
        r0.rotateAngle = r8;
        r0.orientationType = r9;
        r0.scaleMode = r10;
        sendMessageToHandleThread(true, 9, r0);
    }

    @Override // com.yy.videoplayer.decoder.VideoSurfaceListener
    public void onSurfaceRedraw() {
        sendMessageToHandleThread(true, 3);
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void onVideoConfig(byte[] r5, int r6, int r7, String r8) {
        n.e(this, "[Decoder ]", "OnVideoConfig width:" + r6 + " height:" + r7 + " mime:" + r8 + ", streamId:" + this.mStreamId);
        YMFStreamManager.g().c(this.mStreamId, this);
        if (this.mImage != null) goto L5;
        YMFImageBuffer r0 = new YMFImageBuffer(r6, r7, 36, false);
        this.mImage = r0;
        r0.mHardware = true;
        r0.mDirectHardRender = true;
    L5:
        c r1 = this.mDecoderListener;
        if (r1 == null) goto L8;
        r1.c(this.mStreamId, this.mImage);
    L8:
        VideoHeaderInfo r2 = new VideoHeaderInfo(null);
        r2.header = r5;
        r2.width = r6;
        r2.height = r7;
        r2.mime = r8;
        sendMessageToHandleThread(5, r2);
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public long onVideoDataArrived(byte[] r5, long r6, VideoConstant.ExtraData r8) {
        long r0 = this.mVideoDataCnt;
        this.mVideoDataCnt = 1 + r0;
        if ((r0 % 5000) != 0) goto L5;
    L8:
        n.e(this, "[Decoder ]", "OnVideoDataArrived streamId:" + this.mStreamId + ", pts:" + r6 + ", mVideoDataCnt:" + this.mVideoDataCnt + ", mFirstFrameOut:" + this.mFirstFrameOut + ", mFrames:" + this.mFrames);
    L9:
        l r9 = new l();
        r9.a = r5;
        r9.b = r6;
        sendMessageToHandleThread(6, r9);
        return r6;
    L5:
        if (this.mFirstFrameOut == true) goto L9;
        if (this.mFrames > 50) goto L9;
        goto L8
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void quit() {
        if (sendMessageToHandleThread(8) == false) goto L15;
        n.e(this, "[Decoder ]", "quit");
        Object r0 = this.mHandlerLock;
        monitor-enter(r0);
        this.mHandler.getLooper().quitSafely();     // Catch: Throwable -> L12
        this.mHandler = null;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        this.mThread.join();     // Catch: InterruptedException -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Runnable
    public void run() {
        Looper.prepare();     // Catch: Throwable -> L38 Exception -> L40
        this.mHandler = new RenderHandler(this);     // Catch: Throwable -> L38 Exception -> L40
        init();     // Catch: Throwable -> L38 Exception -> L40
        this.mReady.set(true);     // Catch: Throwable -> L38 Exception -> L40
        n.e(this, "[Decoder ]", "HardDecodeWaySimplified construct thread done");     // Catch: Throwable -> L38 Exception -> L40
        Object r2 = this.mStartLock;     // Catch: Throwable -> L38 Exception -> L40
        monitor-enter(r2);     // Catch: Throwable -> L38 Exception -> L40
        this.mStartLock.notifyAll();     // Catch: Throwable -> L35
        monitor-exit(r2);     // Catch: Throwable -> L35
        Looper.loop();     // Catch: Throwable -> L38 Exception -> L40
        n.e(this, "[Decoder ]", "HardDecodeWaySimplified thread release.");
        this.mReady.set(false);
        releaseDecoderStaffs();     // Catch: Throwable -> L11
        this.mBackImgRender.release();     // Catch: Throwable -> L11
    L13:
        SurfaceScaleInfo r0 = this.mSurfaceScaleInfo;
        r0.videoView = null;
        r0.surface = null;
        Object r3 = this.mHandlerLock;
        monitor-enter(r3);
        this.mHandler = null;     // Catch: Throwable -> L32
        monitor-exit(r3);     // Catch: Throwable -> L32
        Object r1 = this.mStartLock;
        monitor-enter(r1);
        this.mStartLock.notifyAll();     // Catch: Throwable -> L29
        monitor-exit(r1);     // Catch: Throwable -> L29
        Object r4 = this.mSurfaceLock;
        monitor-enter(r4);
        this.mSurfaceLock.notifyAll();     // Catch: Throwable -> L26
        monitor-exit(r4);     // Catch: Throwable -> L26
        return;
    L26:
        th = move-exception;
        throw th;
    L29:
        th = move-exception;
        throw th;
    L32:
        th = move-exception;
        throw th;
    L11:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWaySimplified DeInit exception: " + th.getMessage());
    L35:
        th = move-exception;
        throw th;     // Catch: Throwable -> L38 Exception -> L40
    L38:
        th = move-exception;
        n.e(this, "[Decoder ]", "HardDecodeWaySimplified thread release.");
        this.mReady.set(false);
        releaseDecoderStaffs();     // Catch: Throwable -> L72
        this.mBackImgRender.release();     // Catch: Throwable -> L72
    L74:
        SurfaceScaleInfo r5 = this.mSurfaceScaleInfo;
        r5.videoView = null;
        r5.surface = null;
        monitor-enter(this.mHandlerLock);
        this.mHandler = null;     // Catch: Throwable -> L93
        monitor-enter(this.mStartLock);
        this.mStartLock.notifyAll();     // Catch: Throwable -> L90
        monitor-enter(this.mSurfaceLock);
        this.mSurfaceLock.notifyAll();     // Catch: Throwable -> L87
        throw th;
    L87:
        th = move-exception;
        throw th;
    L90:
        th = move-exception;
        throw th;
    L93:
        th = move-exception;
        throw th;
    L72:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWaySimplified DeInit exception: " + th.getMessage());
    L40:
        e = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWaySimplified exception:" + e.getMessage());     // Catch: Throwable -> L38
        n.e(this, "[Decoder ]", "HardDecodeWaySimplified thread release.");
        this.mReady.set(false);
        releaseDecoderStaffs();     // Catch: Throwable -> L45
        this.mBackImgRender.release();     // Catch: Throwable -> L45
    L47:
        SurfaceScaleInfo r6 = this.mSurfaceScaleInfo;
        r6.videoView = null;
        r6.surface = null;
        monitor-enter(this.mHandlerLock);
        this.mHandler = null;     // Catch: Throwable -> L66
        monitor-enter(this.mStartLock);
        this.mStartLock.notifyAll();     // Catch: Throwable -> L63
        monitor-enter(this.mSurfaceLock);
        this.mSurfaceLock.notifyAll();     // Catch: Throwable -> L60
        return;
    L60:
        th = move-exception;
        throw th;
    L63:
        th = move-exception;
        throw th;
    L66:
        th = move-exception;
        throw th;
    L45:
        th = move-exception;
        n.c(this, "[Decoder ]", "HardDecodeWaySimplified DeInit exception: " + th.getMessage());
        goto L47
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
    public void setVideoInfoCallback(a r1) {
        this.mVideoInfoCallback = r1;
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void setVrStream(boolean r1) {
    }

    @Override // com.yy.videoplayer.decoder.HardDecodeWay
    public void start() {
        n.e(this, "[Decoder ]", "HardDecodeWaySimplified Start");
        this.mThread = new f(this, "\u200bcom.yy.videoplayer.decoder.HardDecodeWaySimplified", "com.yy.videoplayer.decoder.HardDecodeWaySimplified#start");
        this.mUiHandler = new Handler(Looper.getMainLooper());
        this.mThread.setName(f.f("YY_yylivesdk_HardDecodeWaySimplified_Thread", "\u200bcom.yy.videoplayer.decoder.HardDecodeWaySimplified"));
        f.h(this.mThread, "\u200bcom.yy.videoplayer.decoder.HardDecodeWaySimplified").start();
        Object r0 = this.mStartLock;
        monitor-enter(r0);
        this.mStartLock.wait(500);     // Catch: Throwable -> L7 Exception -> L9 InterruptedException -> L11
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    L11:
        e = move-exception;
        n.d(this, "[Decoder ]", "start: InterruptedException: %s", new Object[]{e.toString()});     // Catch: Throwable -> L7
        Thread.currentThread().interrupt();     // Catch: Throwable -> L7
    L9:
        e = move-exception;
        n.d(this, "[Decoder ]", "start: Exception: %s", new Object[]{e.toString()});     // Catch: Throwable -> L7
        goto L13
    }
}
