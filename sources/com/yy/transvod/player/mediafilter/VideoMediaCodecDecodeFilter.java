package com.yy.transvod.player.mediafilter;

import android.annotation.SuppressLint;
import android.graphics.SurfaceTexture;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Message;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.applovin.impl.pw;
import com.applovin.impl.qw;
import com.yy.base.taskexecutor.hook.f;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaUtils;
import com.yy.transvod.player.opengles.DummyRenderPayload;
import com.yy.transvod.player.opengles.IVideoRender;
import com.yy.transvod.player.opengles.IViewSurface;
import com.yy.transvod.player.opengles.OpenGLRender;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
final class VideoMediaCodecDecodeFilter extends MediaCodecDecodecFilter implements VideoGopFilter.VideoGopFilterCallback {
    private final String TAG;
    private int errorCount;
    private boolean isRenderExceptionModel;
    private long lastPts;
    private long mBufferInfoPresentationTimeMs;
    private final Object mCodecLock;
    private Thread mCodecSubThread;
    private volatile boolean mCodecSubThreadWorking;
    private boolean mDirectRenderAvailable;
    private boolean mDirectRenderToSurface;
    private boolean mForceUse601ColorStandard;
    private SurfaceTexture.OnFrameAvailableListener mFrameAvailableListener;
    private ViewTreeObserver.OnGlobalLayoutListener mGlobalLayoutListener;
    private MediaFormat mInputFormat;
    private boolean mIsLogFirstVideoSampleForDirectRenderToSurfaceMode;
    private int mSurfaceViewParentHeight;
    private int mSurfaceViewParentWidth;
    private long mVideoFpsStaticsTimeStart;
    private int mVideoID;
    private WeakReference<IVideoRender> mVideoRender;
    private IViewSurface mViewSurfaceListener;

    public static class QcomHAL10BitFormat {
        public QcomHAL10BitFormat() {
        }
    }

    public VideoMediaCodecDecodeFilter(IVideoRender r4, boolean r5, boolean r6, QualityMonitor r7) {
        this.TAG = VideoMediaCodecDecodeFilter.class.getSimpleName();
        this.mDirectRenderToSurface = false;
        this.mForceUse601ColorStandard = false;
        this.isRenderExceptionModel = false;
        this.mDirectRenderAvailable = true;
        this.mIsLogFirstVideoSampleForDirectRenderToSurfaceMode = false;
        this.errorCount = 0;
        this.mVideoID = -1;
        this.mSurfaceViewParentWidth = 0;
        this.mSurfaceViewParentHeight = 0;
        this.lastPts = 0;
        this.mVideoFpsStaticsTimeStart = 0;
        this.mInputFormat = null;
        this.mGlobalLayoutListener = new AnonymousClass2(this);
        this.mViewSurfaceListener = new AnonymousClass3(this);
        this.mFrameAvailableListener = new AnonymousClass4(this);
        this.mCodecSubThreadWorking = false;
        this.mCodecLock = new Object();
        this.mVideoRender = new WeakReference(r4);
        this.isRenderExceptionModel = r6;
        this.mForceUse601ColorStandard = r5;
        TLog.info(this, "VideoHwDecodeFilter : isRenderExceptionModel = " + r6 + " forceUse601ColorStandard = " + r5);
        this.mQualityMonitor = new WeakReference(r7);
        this.mVideoGopFilter = new VideoGopFilter(this);
    }

    static /* synthetic */ void access$000(VideoMediaCodecDecodeFilter r0, MediaCodec r1, long r2, long r4) {
        r0.mediaCodecOnFrameRendered(r1, r2, r4);
    }

    static /* synthetic */ WeakReference access$100(VideoMediaCodecDecodeFilter r0) {
        return r0.mVideoRender;
    }

    static /* synthetic */ int access$200(VideoMediaCodecDecodeFilter r0) {
        return r0.mSurfaceViewParentWidth;
    }

    static /* synthetic */ int access$202(VideoMediaCodecDecodeFilter r0, int r1) {
        r0.mSurfaceViewParentWidth = r1;
        return r1;
    }

    static /* synthetic */ int access$300(VideoMediaCodecDecodeFilter r0) {
        return r0.mSurfaceViewParentHeight;
    }

    static /* synthetic */ int access$302(VideoMediaCodecDecodeFilter r0, int r1) {
        r0.mSurfaceViewParentHeight = r1;
        return r1;
    }

    static /* synthetic */ boolean access$400(VideoMediaCodecDecodeFilter r0) {
        return r0.mDirectRenderAvailable;
    }

    static /* synthetic */ long access$500(VideoMediaCodecDecodeFilter r2) {
        return r2.mBufferInfoPresentationTimeMs;
    }

    static /* synthetic */ void access$600(VideoMediaCodecDecodeFilter r0, MediaSample r1) {
        r0.onProcessOutputMediaSample(r1);
    }

    static /* synthetic */ int access$700(VideoMediaCodecDecodeFilter r0, long r1) {
        return r0.onMediaCodecProcessOutput(r1);
    }

    private void addSurfaceParentSizeChangeListen(View r2) {
        Object r3 = r2.getParent();
        if (r3 == null) goto L8;
        ViewTreeObserver r4 = ((View) r3).getViewTreeObserver();
        if (r4.isAlive() == false) goto L9;
        r4.removeOnGlobalLayoutListener(this.mGlobalLayoutListener);
        r4.addOnGlobalLayoutListener(this.mGlobalLayoutListener);
        return;
    L9:
        return;
    }

    @RequiresApi
    public static boolean checkAndSetHDR10ProfileLevel(MediaCodec r8, MediaFormat r9) {
        MediaCodecInfo.CodecProfileLevel[] r10 = r8.getCodecInfo().getCapabilitiesForType("video/hevc").profileLevels;
        int r0 = r10.length;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L4:
        if (r2 >= r0) goto L14;
        MediaCodecInfo.CodecProfileLevel r6 = r10[r2];
        int r7 = r6.profile;
        if (r7 > 4096) goto L13;
        if (r3 >= r7) goto L9;
        r4 = r6.level;
        r3 = r7;
        goto L13
    L9:
        if (r3 != r7) goto L13;
        int r5 = r6.level;
        if (r4 >= r5) goto L13;
        r4 = r5;
    L13:
        r2 = r2 + 1;
        goto L4
    L14:
        r9.setInteger("profile", r3);
        r9.setInteger("level", r4);
        if (r3 != 4096) goto L24;
        return true;
    L24:
        return false;
    }

    private boolean disableSurfaceTexture() {
        if (this.mForceUse601ColorStandard == false) goto L5;
    L8:
        return true;
    L5:
        if (this.isRenderExceptionModel == true) goto L8;
        return false;
    }

    private int mediaCodecDequeueOutputBuffer(long r16) {
        int r0 = this.mCodec.dequeueOutputBuffer(this.mBufferInfo, 20000);     // Catch: IllegalStateException -> L61
        if (r0 != (-3)) goto L8;
        this.mCodecOutputBuffers = this.mCodec.getOutputBuffers();
        TLog.info(this, "output buffers have been changed.");
    L12:
        return r0;
    L8:
        if (r0 != (-2)) goto L11;
        MediaFormat r1 = this.mCodec.getOutputFormat();
        TLog.info(this, "output format has been changed from " + this.mFormat + " to " + r1);
        onFormatChanged(r1);
        this.errorCount = 0;
        goto L12
    L11:
        if (r0 == (-1)) goto L12;
        if (r0 < 0) goto L57;
        ByteBuffer r2 = this.mCodecOutputBuffers[r0];
        if (r2 == null) goto L20;
        int r3 = r2.remaining();
        MediaCodec.BufferInfo r4 = this.mBufferInfo;
        if (r3 == r4.size) goto L20;
        Buffer r5 = r2.position(r4.offset);
        MediaCodec.BufferInfo r6 = this.mBufferInfo;
        r5.limit(r6.offset + r6.size);
    L20:
        long r7 = this.mBufferInfo.presentationTimeUs / 1000;
        if (TLog.isDebug() == false) goto L24;
        TLog.traceLog(this, "[trace-pts]", "video meidacodec dequeueOutputBuffer, presentationTimeUs = " + r7);
    L24:
        if (disableSurfaceTexture() == true) goto L29;
        MediaSample r9 = peekOutputMediaSample(r7);
        if (r9 != null) goto L33;
        this.mCodec.releaseOutputBuffer(r0, true);
        return -4;
    L33:
        boolean r10 = r9.keyFrame;
        TransVodStatistic.plant(r9, 6);
        if (r10 == true) goto L38;
        r9.beforeDecodeTick = r16;
    L38:
        if (TLog.isDebug() == false) goto L40;
        TLog.traceLog(this, "[trace-decode-time]", "processMediaCodecOutputBuffer : diffDecodeTick = " + (r9.afterDecodeTick - r9.beforeDecodeTick));
    L40:
        this.mBufferInfoPresentationTimeMs = r7;
        if (disableSurfaceTexture() == false) goto L43;
        onProcessOutputMediaSample(r9);
        r9.info.data = r2;
        this.mDownStream.processMediaSample(r9);
        this.mCodec.releaseOutputBuffer(r0, false);
        return 0;
    L43:
        if (this.mDirectRenderToSurface == false) goto L52;
        TransVodStatistic.plant(r9, 8);
        TransVodStatistic.plant(r9, 9);
        if (this.mIsLogFirstVideoSampleForDirectRenderToSurfaceMode == true) goto L47;
        this.mIsLogFirstVideoSampleForDirectRenderToSurfaceMode = true;
        TLog.info(this, "mediaCodecOnFrameRendered : first video sample ready to rend, sample type = " + r9.info.type + " pts = " + r9.pts + " [trace-vfvs]");
    L47:
        this.mCodec.releaseOutputBuffer(r0, true);
        if (Build.VERSION.SDK_INT >= 23) goto L50;
    L51:
        mediaCodecOnFrameRendered(this.mCodec, r7 * 1000, 0);
    L53:
        return 0;
    L50:
        if (this.mDirectRenderAvailable == true) goto L53;
    L52:
        this.mCodec.releaseOutputBuffer(r0, true);
        this.mFrameAvailableListener.onFrameAvailable(this.mVideoRender.get().getSurfaceTexture());
        goto L53
    L29:
        r9 = pollOutputMediaSample(r7);
        if (r9 != null) goto L33;
        this.mCodec.releaseOutputBuffer(r0, false);
        return -4;
    L57:
        if (this.errorCount >= 10) goto L59;
        TLog.error(this, String.format(Locale.getDefault(), "decodeOutput failed result[%1$d]lastPts[%2$d]", new Object[]{Integer.valueOf(r0), Long.valueOf(this.lastPts)}));
    L59:
        this.errorCount++;
        return -6;
    L61:
        e = move-exception;
        this.mInputFormat = null;
        handleHWDecoderSwitch("dequeueOutputBuffer " + e.toString());
        return -5;
    }

    private void mediaCodecOnFrameRendered(@NonNull MediaCodec r5, long r6, long r8) {
        long r7 = r6 / 1000;
        MediaSample r9 = pollOutputMediaSample(r7);
        if (r9 == null) goto L5;
        TransVodStatistic.plant(r9, 10);
        onProcessOutputMediaSample(r9);
        int r10 = r9.avFrame.videoID;
        if (this.mDirectRenderAvailable == true) goto L11;
    L13:
        r9.info.data = null;
        if (this.mIsHDRStream == false) goto L16;
        long r0 = this.mMediaInfo.directRenderColorFormat;
    L17:
        TransVodStatistic.plant(r9, 11, r0);
        if (this.mDirectRenderAvailable == false) goto L20;
    L22:
        boolean r11 = false;
    L23:
        r9.ignoreJank = r11;
        QualityMonitor r12 = this.mQualityMonitor.get();
        long r1 = r9.afterRenderTick - r9.recvStamp;
        if (r12 == null) goto L26;
        r12.addRenderFramesInCycle();
        r12.setRecToRenderDelay((int) r1);
        r12.setLastRenderTimeStamp(System.currentTimeMillis());
    L26:
        statisticReport(r9, true);
        freeSample(r9);
        return;
    L20:
        if (shouldIgnoreJankForBackground() == false) goto L22;
        r11 = true;
        goto L23
    L16:
        r0 = 2;
        goto L17
    L11:
        if (r10 == this.mVideoID) goto L13;
        this.mVideoID = r10;
        r9.firstFrameOfStream = true;
        r9.keyFrame = true;
        MediaInfo r13 = this.mMediaInfo;
        notifyFirstFrame(r9, r13.width, r13.height);
        goto L13
    L5:
        if (TLog.isDebug() == false) goto L28;
        TLog.traceLog(this, "[trace-pts]", "mediaCodecOnFrameRendered : sample null on " + r7);
        return;
    }

    private void onFormatChanged(MediaFormat r9) {
        this.mFormat = r9;
        int r0 = r9.getInteger("color-format");
        if (disableSurfaceTexture() == true) goto L32;
        MediaInfo r1 = this.mMediaInfo;
        r1.type = 8;
        if (this.mDirectRenderToSurface == false) goto L41;
        r1.directRenderColorFormat = r0;
        if (r0 != 279) goto L9;
    L30:
        TLog.info(this, "onFormatChanged : hdr format = " + r9);
        goto L41
    L9:
        if (r0 == 280) goto L30;
        if (r0 == 281) goto L30;
        if (r0 == 282) goto L30;
        if (r0 == 283) goto L30;
        if (r0 == 284) goto L30;
        if (r0 == 285) goto L30;
        if (r0 == 287) goto L30;
        if (r0 == 292) goto L30;
        if (r0 == 2141391881) goto L30;
        if (r0 == 2141391882) goto L30;
        if (r0 == 54) goto L30;
    L41:
        if (this.mFormat.containsKey("stride") == false) goto L43;
        int r10 = this.mFormat.getInteger("stride");
    L45:
        if (this.mFormat.containsKey("slice-height") == false) goto L47;
        int r2 = this.mFormat.getInteger("slice-height");
    L48:
        this.mMediaInfo.planeWidth = this.mFormat.getInteger("width");
        this.mMediaInfo.planeHeight = this.mFormat.getInteger("height");
        MediaInfo r3 = this.mMediaInfo;
        if (r3.type == 8) goto L51;
        r3.planeWidth = Math.max(r3.planeWidth, r10);
        MediaInfo r11 = this.mMediaInfo;
        r11.planeHeight = Math.max(r11.planeHeight, r2);
    L51:
        MediaInfo r12 = this.mMediaInfo;
        int r4 = r12.width;
        int r13 = r12.height;
        if (this.mFormat.containsKey("crop-left") == true) goto L54;
    L60:
        MediaInfo r5 = this.mMediaInfo;
        r5.width = r5.planeWidth;
        int r6 = r5.planeHeight;
    L61:
        r5.height = r6;
        MediaInfo r7 = this.mMediaInfo;
        r7.planeSize = r7.planeWidth * r7.planeHeight;
        if (disableSurfaceTexture() == true) goto L68;
        IVideoRender r8 = this.mVideoRender.get();
        if (r8 == null) goto L68;
        if (this.mDirectRenderToSurface == false) goto L68;
        TLog.info(this, "onFormatChanged : setViewDisplayMode");
        View r14 = r8.getView();
        MediaInfo r15 = this.mMediaInfo;
        OpenGLRender.setViewDisplayMode(r14, r15.width, r15.height, r8.getDisplayMode());
    L68:
        IMediaFilter r16 = this.mDownStream;
        if (r16 == null) goto L71;
        r16.config("updateMediaInfo", this.mMediaInfo, this.mPlayTaskID, false);
    L71:
        checkVideoSizeChanged(r4, r13, this.mMediaInfo);
        return;
    L54:
        if (this.mFormat.containsKey("crop-top") == false) goto L60;
        if (this.mFormat.containsKey("crop-right") == false) goto L60;
        if (this.mFormat.containsKey("crop-bottom") == false) goto L60;
        this.mMediaInfo.width = (this.mFormat.getInteger("crop-right") + 1) - this.mFormat.getInteger("crop-left");
        r5 = this.mMediaInfo;
        r6 = (this.mFormat.getInteger("crop-bottom") + 1) - this.mFormat.getInteger("crop-top");
        goto L61
    L47:
        r2 = 0;
        goto L48
    L43:
        r10 = 0;
        goto L45
    L32:
        if (r0 != 21) goto L34;
    L39:
        this.mMediaInfo.type = 3;
        goto L41
    L34:
        if (r0 == 2135033992) goto L39;
        if (r0 != 19) goto L39;
        this.mMediaInfo.type = 2;
        goto L41
    }

    private int onMediaCodecProcessOutput(long r4) {
    L2:
        int r0 = mediaCodecDequeueOutputBuffer(r4);
        if (r0 == (-3)) goto L2;
        if (r0 == (-2)) goto L2;
        if (r0 != 0) goto L11;
        return 1;
    L11:
        if (r0 != (-4)) goto L13;
    L12:
        return 0;
    L13:
        if (r0 == (-1)) goto L12;
        if (r0 != (-5)) goto L19;
    L17:
        return -1;
    L19:
        if (r0 == (-6)) goto L17;
        return -2;
    }

    private void onProcessOutputMediaSample(MediaSample r8) {
        this.lastPts = r8.pts;
        this.mOutputFrameCount++;
        long r0 = System.currentTimeMillis();
        long r2 = r0 - this.mVideoFpsStaticsTimeStart;
        if (r2 < 5000) goto L7;
        float r4 = this.mOutputFrameCount / (r2 / 1000.0f);
        this.mVideoFpsStaticsTimeStart = r0;
        this.mOutputFrameCount = 0;
        TLog.info(this, "VideoDecodeFilter decode fps = " + r4);
        QualityMonitor r1 = this.mQualityMonitor.get();
        if (r1 == null) goto L7;
        r1.setDecodeFps(r4);
    L7:
        QualityMonitor r3 = this.mQualityMonitor.get();
        if (r3 == null) goto L10;
        r3.addReceiveVideoDataSizeInCycle((int) r8.avFrame.length);
    L10:
        r8.info.copy(this.mMediaInfo);
        MediaInfo r5 = this.mMediaInfo;
        r8.decodeInWidth = r5.planeWidth;
        r8.decodeInHeight = r5.planeHeight;
        processAVExtraInfo(r8);
    }

    private void reInitCodecOnDirectRenderToSurfaceMode(Surface r3) {
        releaseMediaCodec();
        if (r3 == null) goto L8;
        if (this.mInputFormat == null) goto L8;
        TLog.info(this, "reInitCodecOnDirectRenderToSurfaceMode : currentViewSurface " + r3);
        this.mCodec = createDecoder(r3, this.mInputFormat);
    L8:
        if (this.mCodec != null) goto L11;
        this.mInputFormat = null;
        handleDecoderError();
        return;
    L11:
        setupMediaCodecListener();
    }

    private void releaseAndCreateMediaCodec(MediaFormat r2, int r3, Surface r4) {
        releaseMediaCodec();
        if (disableSurfaceTexture() == false) goto L5;
        r4 = null;
    L5:
        this.mCodec = createDecoder(r4, r2);
        this.mPlayTaskID = r3;
    }

    private void releaseMediaCodec() {
        MediaCodec r0 = this.mCodec;
        if (r0 != null) goto L17;
        return;
    L17:
        r0.stop();     // Catch: Throwable -> L6 Exception -> L8
        this.mCodec.release();     // Catch: Throwable -> L6 Exception -> L8
    L5:
        this.mCodec.release();
        this.mCodec = null;
        return;
    L8:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L6
        TLog.error(this, "VideoHwDecodeFilter mediaCodec stop error");     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        this.mCodec.release();
        throw th;
    }

    private void releaseSurface() {
        TLog.info(this, "VideoHwDecodeFilter.releaseSurface enter.");
        super.onStop();
        TLog.info(this, "VideoHwDecodeFilter.releaseSurface leave.");
    }

    private void removeSurfaceParentSizeChangeListen(View r2) {
        Object r3 = r2.getParent();
        if (r3 == null) goto L8;
        ViewTreeObserver r4 = ((View) r3).getViewTreeObserver();
        if (r4.isAlive() == false) goto L9;
        r4.removeOnGlobalLayoutListener(this.mGlobalLayoutListener);
        return;
    L9:
        return;
    }

    private void setupMediaCodecListener() {
        IVideoRender r0 = this.mVideoRender.get();
        if (disableSurfaceTexture() == false) goto L5;
    L12:
        r0.setOnViewSurfaceListener(null);
        removeSurfaceParentSizeChangeListen(r0.getView());
        r0.disableGlSurface(false);
        return;
    L5:
        if (this.mDirectRenderToSurface == false) goto L12;
        if (Build.VERSION.SDK_INT < 23) goto L9;
        qw.a(this.mCodec, new AnonymousClass1(this), this.mThread.getHandle());
    L9:
        r0.setOnViewSurfaceListener(this.mViewSurfaceListener);
        addSurfaceParentSizeChangeListen(r0.getView());
        r0.disableGlSurface(true);
        if (this.mDirectRenderAvailable == true) goto L14;
        this.mViewSurfaceListener.onViewSurfaceCreate();
        return;
    }

    private void startCodecSubThread() {
        if (this.mCodecSubThreadWorking == false) goto L5;
        return;
    L5:
        TLog.info(this, "codecSubThread start");
        this.mCodecSubThreadWorking = true;
        f r0 = new f(new AnonymousClass5(this), "\u200bcom.yy.transvod.player.mediafilter.VideoMediaCodecDecodeFilter", "com.yy.transvod.player.mediafilter.VideoMediaCodecDecodeFilter#startCodecSubThread");
        this.mCodecSubThread = r0;
        r0.setName(f.f("MediaCodecSubThread", "\u200bcom.yy.transvod.player.mediafilter.VideoMediaCodecDecodeFilter"));
        f.h(this.mCodecSubThread, "\u200bcom.yy.transvod.player.mediafilter.VideoMediaCodecDecodeFilter").start();
    }

    private void stopCodecSubThread() {
        if (this.mCodecSubThreadWorking == false) goto L12;
        this.mCodecSubThreadWorking = false;
        TLog.info(this, "stop codecSubThread start");     // Catch: Exception -> L7
        this.mCodecSubThread.join();     // Catch: Exception -> L7
        this.mCodecSubThread = null;     // Catch: Exception -> L7
        TLog.info(this, "stop codecSubThread end");     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    public static boolean testHEVCProfileMain10HDR10() {
        MediaFormat r5 = MediaFormat.createVideoFormat("video/hevc", 720, 1280);     // Catch: Throwable -> L15 Exception -> L17
        r5.setInteger("color-format", 2130708361);     // Catch: Throwable -> L15 Exception -> L17
        r5.setInteger("bitrate", 1500000);     // Catch: Throwable -> L15 Exception -> L17
        r5.setInteger("frame-rate", 24);     // Catch: Throwable -> L15 Exception -> L17
        r5.setInteger("i-frame-interval", 24);     // Catch: Throwable -> L15 Exception -> L17
        MediaCodec r0 = MediaCodec.createEncoderByType("video/hevc");     // Catch: Throwable -> L15 Exception -> L17
    L13:
        Exception e = e;
    L19:
        TLog.error("[HDR]", "testHEVCProfileMain10HDR10, reason:" + e.getMessage());     // Catch: Throwable -> L28
        if (r0 != null) goto L40;
    L25:
        boolean r6 = true;
    L27:
        return !r6;
    L40:
        r0.stop();     // Catch: Exception -> L23
        r0.release();     // Catch: Exception -> L23
    L23:
        e = move-exception;
        TLog.error("[HDR]", "release test encoder error! reason:" + e.getMessage());
    L28:
        Throwable th = th;
    L29:
        if (r0 != null) goto L35;
    L34:
        throw th;
    L35:
        r0.stop();     // Catch: Exception -> L32
        r0.release();     // Catch: Exception -> L32
    L32:
        e = move-exception;
        TLog.error("[HDR]", "release test encoder error! reason:" + e.getMessage());
        goto L34
    L5:
        if (checkAndSetHDR10ProfileLevel(r0, r5) == true) goto L7;
        r6 = true;
    L8:
        r0.configure(r5, null, null, 1);     // Catch: Exception -> L13 Throwable -> L28
        r0.start();     // Catch: Exception -> L13 Throwable -> L28
        r0.stop();     // Catch: Exception -> L11
        r0.release();     // Catch: Exception -> L11
    L11:
        e = move-exception;
        TLog.error("[HDR]", "release test encoder error! reason:" + e.getMessage());
        goto L27
    L7:
        r6 = false;
        goto L8
    L17:
        e = move-exception;
        e = e;
        r0 = null;
    L15:
        th = move-exception;
        th = th;
        r0 = null;
        goto L29
    }

    public String getRenderFormatDes() {
        MediaFormat r0 = this.mFormat;
        if (r0 != null) goto L6;
        return "null";
    L6:
        int r1 = r0.getInteger("color-format");
        if (disableSurfaceTexture() == true) goto L49;
        if (this.mDirectRenderToSurface == false) goto L72;
        if (r1 != 279) goto L14;
        return String.format("HDR(%s)", new Object[]{"ARGB10"});
    L14:
        if (r1 != 280) goto L17;
        return String.format("HDR(%s)", new Object[]{"RGBX10"});
    L17:
        if (r1 != 281) goto L20;
        return String.format("HDR(%s)", new Object[]{"XRGB10"});
    L20:
        if (r1 != 282) goto L23;
        return String.format("HDR(%s)", new Object[]{"BGRA10"});
    L23:
        if (r1 != 283) goto L26;
        return String.format("HDR(%s)", new Object[]{"ABGR10"});
    L26:
        if (r1 != 284) goto L29;
        return String.format("HDR(%s)", new Object[]{"BGRX10"});
    L29:
        if (r1 != 285) goto L32;
        return String.format("HDR(%s)", new Object[]{"XBGR10"});
    L32:
        if (r1 != 287) goto L35;
        return String.format("HDR(%s)", new Object[]{"420P010"});
    L35:
        if (r1 != 292) goto L38;
        return String.format("HDR(%s)", new Object[]{"420P010UBWC"});
    L38:
        if (r1 != 2141391881) goto L41;
        return String.format("HDR(%s)", new Object[]{"420TP10UBWC"});
    L41:
        if (r1 != 2141391882) goto L44;
        return String.format("HDR(%s)", new Object[]{"420P010VENUS"});
    L44:
        if (r1 != 54) goto L71;
        return String.format("HDR(%s)", new Object[]{"YUVP010"});
    L71:
        return String.format(Locale.getDefault(), "SDR?(%d)", new Object[]{Integer.valueOf(r1)});
    L72:
        return String.format(Locale.getDefault(), "SDR(Texture%d)", new Object[]{Integer.valueOf(r1)});
    L49:
        if (r1 == 21) goto L58;
        if (r1 == 2135033992) goto L58;
        if (r1 != 19) goto L74;
        return String.format("SDR(%s)", new Object[]{"I420"});
    L74:
        return String.format(Locale.getDefault(), "SDR(NV12%d)", new Object[]{Integer.valueOf(r1)});
    L58:
        return String.format("SDR(%s)", new Object[]{"NV12"});
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter
    public void handleCreateDecoder(MediaFormat r7, int r8) {
        this.mInputFormat = r7;
        IVideoRender r0 = this.mVideoRender.get();
        boolean r2 = false;
        if (disableSurfaceTexture() == false) goto L5;
        Surface r1 = null;
    L15:
        StringBuilder r3 = new StringBuilder();
        r3.append("openGL surface handleCreateDecoder: ");
        r3.append(r1);
        r3.append(" useSurfaceTexture = ");
        if (this.mForceUse601ColorStandard == false) goto L18;
    L20:
        r3.append(r2);
        r3.append(" directRenderToSurface = ");
        r3.append(this.mDirectRenderToSurface);
        r3.append(" mDirectRenderAvailable = ");
        r3.append(this.mDirectRenderAvailable);
        TLog.info(this, r3.toString());
        releaseAndCreateMediaCodec(r7, r8, r1);
        if (this.mCodec == null) goto L12;
        setupMediaCodecListener();
        return;
    L12:
        this.mInputFormat = null;
        handleDecoderError();
        return;
    L18:
        if (this.isRenderExceptionModel == true) goto L20;
        r2 = true;
        goto L20
    L5:
        if (this.mDirectRenderToSurface == false) goto L10;
        r0.disableGlSurface(true);
        r1 = (Surface) r0.getWindow();
        if (r1 != null) goto L9;
        r1 = r0.getInputSurface();
        this.mDirectRenderAvailable = false;
        goto L15
    L9:
        this.mDirectRenderAvailable = true;
        goto L15
    L10:
        r1 = r0.getInputSurface();
        if (r1 != null) goto L15;
        goto L12
    }

    @Override // com.yy.transvod.player.mediafilter.MediaCodecDecodecFilter, com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    @SuppressLint({"NewApi"})
    public void handleMessage(Message r8) {
        int r0 = r8.what;
        if (r0 != 1002) goto L5;
        releaseSurface();
    L40:
        super.handleMessage(r8);
        return;
    L5:
        if (r0 != 2401) goto L43;
        Surface r1 = (Surface) this.mVideoRender.get().getWindow();     // Catch: Exception -> L37
        TLog.info(this, "directRender handleMessage msg.what = " + r8.what + " surface = " + r1 + " mDirectRenderAvailable = " + this.mDirectRenderAvailable);     // Catch: Exception -> L37
        if (r1 != null) goto L30;
        return;
    L30:
        if (isSurfaceValid(r1) == true) goto L33;
        TLog.warn(this, "isSurfaceValid : render.getWindow() " + r1);     // Catch: Exception -> L37
        return;
    L33:
        this.mDirectRenderAvailable = true;     // Catch: Exception -> L37
        MediaCodec r2 = this.mCodec;     // Catch: Exception -> L37
        if (r2 == null) goto L40;
        pw.a(r2, r1);     // Catch: Exception -> L37
        TLog.info(this, "directRender handleMessage msg.what = " + r8.what + " setOutputSurface surface = " + r1 + " mDirectRenderAvailable = " + this.mDirectRenderAvailable);     // Catch: Exception -> L37
    L37:
        e = move-exception;
        TLog.error(this, "directRender OPENGL_RENDER_CREATE_SURFACE setOutputSurface error = " + e.toString());
        e.printStackTrace();
        reInitCodecOnDirectRenderToSurfaceMode((Surface) this.mVideoRender.get().getWindow());
        goto L40
    L43:
        if (r0 != 2402) goto L40;
        Surface r3 = this.mVideoRender.get().getInputSurface();     // Catch: Throwable -> L19 Exception -> L21
        TLog.info(this, "directRender handleMessage msg.what = " + r8.what + " surface = " + r3 + " mDirectRenderAvailable = " + this.mDirectRenderAvailable);     // Catch: Throwable -> L19 Exception -> L21
        if (isSurfaceValid(r3) == true) goto L15;
        TLog.warn(this, "isSurfaceValid : render.getInputSurface() " + r3);     // Catch: Throwable -> L19 Exception -> L21
        ((DummyRenderPayload) r8.obj).markAsProcessed();
        return;
    L15:
        this.mDirectRenderAvailable = false;     // Catch: Throwable -> L19 Exception -> L21
        MediaCodec r4 = this.mCodec;     // Catch: Throwable -> L19 Exception -> L21
        if (r4 == null) goto L23;
        pw.a(r4, r3);     // Catch: Throwable -> L19 Exception -> L21
        TLog.info(this, "directRender handleMessage msg.what = " + r8.what + " setOutputSurface surface = " + r3 + " mDirectRenderAvailable = " + this.mDirectRenderAvailable);     // Catch: Throwable -> L19 Exception -> L21
    L23:
        ((DummyRenderPayload) r8.obj).markAsProcessed();
    L21:
        e = move-exception;
        TLog.error(this, "directRender OPENGL_RENDER_DESTROY_SURFACE setOutputSurface error = " + e.toString());     // Catch: Throwable -> L19
        e.printStackTrace();     // Catch: Throwable -> L19
        reInitCodecOnDirectRenderToSurfaceMode(this.mVideoRender.get().getInputSurface());     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        ((DummyRenderPayload) r8.obj).markAsProcessed();
        throw th;
    }

    public boolean isSurfaceValid(Object r2) {
        if ((r2 instanceof SurfaceHolder) == false) goto L7;
        return ((SurfaceHolder) r2).getSurface().isValid();
    L7:
        if ((r2 instanceof SurfaceView) == false) goto L11;
        return ((SurfaceView) r2).getHolder().getSurface().isValid();
    L11:
        if ((r2 instanceof Surface) == true) goto L13;
        TLog.error(this, "param surface is invalid.");
        return false;
    L13:
        return ((Surface) r2).isValid();
    }

    @Override // com.yy.transvod.player.mediafilter.MediaCodecDecodecFilter
    public int mediaCodecProcessOutput(MediaSample r1, long r2) {
        return onMediaCodecProcessOutput(r2);
    }

    @Override // com.yy.transvod.player.mediafilter.VideoGopFilter.VideoGopFilterCallback
    public boolean onDecoderBuffer(ByteBuffer r13, long r14, long r16, boolean r18, byte[] r19) {
        MediaCodec r0 = this.mCodec;
        if (r0 != null) goto L23;
        return false;
    L23:
        int r6 = r0.dequeueInputBuffer(50000);     // Catch: Exception -> L20
        ByteBuffer r1 = this.mCodecInputBuffers[r6];     // Catch: Exception -> L20
        r1.clear();     // Catch: Exception -> L20
        MediaUtils.avccToAnnexbCopy(r13, r1);     // Catch: Exception -> L20
        this.mCodec.queueInputBuffer(r6, 0, r1.position(), 1000 * r16, r18 ? 1 : 0);     // Catch: Exception -> L20
    L7:
        int r2 = this.mCodec.dequeueOutputBuffer(this.mBufferInfo, 50000);     // Catch: Exception -> L20
        if (r2 == (-3)) goto L9;
        if (r2 != (-2)) goto L14;
        MediaFormat r3 = this.mCodec.getOutputFormat();     // Catch: Exception -> L20
        TLog.error(this, "onDecoderBuffer : output format has been changed from " + this.mFormat + " to " + r3);     // Catch: Exception -> L20
        onFormatChanged(r3);     // Catch: Exception -> L20
        goto L7
    L14:
        if (r2 != (-1)) goto L16;
        return true;
    L16:
        if (r2 < 0) goto L19;
        this.mCodec.releaseOutputBuffer(r2, false);     // Catch: Exception -> L20
        return true;
    L19:
        return false;
    L9:
        this.mCodecOutputBuffers = this.mCodec.getOutputBuffers();     // Catch: Exception -> L20
        TLog.info(this, "onDecoderBuffer : output buffers have been changed.");     // Catch: Exception -> L20
    L20:
        e = move-exception;
        TLog.error(this, "onDecoderBuffer : error = " + e.getMessage());
        return false;
    }

    @Override // com.yy.transvod.player.mediafilter.CodecFilter, com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        super.release();
    }

    @Override // com.yy.transvod.player.mediafilter.MediaCodecDecodecFilter
    public void setDirectRenderToSurface(boolean r1) {
        this.mDirectRenderToSurface = r1;
        if (r1 == false) goto L6;
        this.mForceUse601ColorStandard = false;
        this.isRenderExceptionModel = false;
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaCodecDecodecFilter
    public void stopCodec() {
        super.stopCodec();
        this.mInputFormat = null;
        this.mMediaInfo.reset();
        this.lastPts = 0;
        this.errorCount = 0;
        this.mVideoFpsStaticsTimeStart = 0;
        this.mIsLogFirstVideoSampleForDirectRenderToSurfaceMode = false;
        if (disableSurfaceTexture() == false) goto L5;
    L9:
        this.mVideoGopFilter.flush();
        return;
    L5:
        if (this.mDirectRenderToSurface == false) goto L9;
        IVideoRender r1 = this.mVideoRender.get();
        if (r1 == null) goto L9;
        r1.setOnViewSurfaceListener(null);
        removeSurfaceParentSizeChangeListen(r1.getView());
        goto L9
    }
}
