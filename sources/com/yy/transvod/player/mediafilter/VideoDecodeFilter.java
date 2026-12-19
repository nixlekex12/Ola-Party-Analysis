package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import android.os.Message;
import com.yy.base.taskexecutor.hook.f;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.YYCodecRankReflector;
import com.yy.transvod.player.common.YYHDRCapacityReflector;
import com.yy.transvod.player.core.IVodMessageHandler;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.opengles.IVideoRender;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class VideoDecodeFilter extends MediaFilter {
    private static boolean mHdrDecodeSupportFromMediaCodec;
    private static boolean mIsCheckMediaCodecHdrDecode;
    private static final Object mLockForHdrCheck = null;
    private boolean isRenderExceptionModel;
    private long mCurrentStreamId;
    private long mCurrentVideoCodec;
    private boolean mDebugInfoIsHdrSteam;
    private CodecFilter mFfmpegDecoder;
    private boolean mFilterDisable;
    private boolean mForceUse601ColorStandard;
    private boolean mH264HwDecodeFirst;
    private boolean mH265SwDecodeFirst;
    private boolean mHWCodecBufferModeSwitch;
    private boolean mHWCodecNeedSwitch;
    private CodecFilter mHWDecoder;
    private CodecFilter mIttiamDecoder;
    private IVideoRender mOpenGLRender;
    private CodecFilter mOpenHevcDecoder;
    private QualityMonitor mQualityMonitor;
    private boolean mUserH264HwDecodeFirstFlag;
    private boolean mUserH265SwDecodeFirstFlag;
    private CodecFilter mVideoDecoder;

    static {
        mLockForHdrCheck = new Object();
    }

    public VideoDecodeFilter(QualityMonitor r3) {
        this.mUserH264HwDecodeFirstFlag = true;
        this.mCurrentVideoCodec = -1;
        this.mCurrentStreamId = -1;
        this.mQualityMonitor = r3;
    }

    static /* synthetic */ Object access$000() {
        return mLockForHdrCheck;
    }

    static /* synthetic */ boolean access$100() {
        return mHdrDecodeSupportFromMediaCodec;
    }

    static /* synthetic */ boolean access$102(boolean r0) {
        mHdrDecodeSupportFromMediaCodec = r0;
        return r0;
    }

    private void adjustDecodePlan(int r2) {
        if (2002 != r2) goto L11;
        if (this.mH265SwDecodeFirst == false) goto L7;
    L9:
        this.mH265SwDecodeFirst = true;
        return;
    L7:
        if (this.mHWCodecNeedSwitch == true) goto L9;
        this.mH265SwDecodeFirst = !YYCodecRankReflector.Instance().isSupportHW265Decode();
        return;
    L11:
        if (this.mH264HwDecodeFirst == true) goto L13;
    L15:
        boolean r3 = false;
    L16:
        this.mH264HwDecodeFirst = r3;
        return;
    L13:
        if (this.mHWCodecNeedSwitch == true) goto L15;
        r3 = YYCodecRankReflector.Instance().isSupportHW264Decode();
        goto L16
    }

    public static void checkIsSupportMediaCodecHdrDecode() {
        if (mIsCheckMediaCodecHdrDecode == false) goto L5;
        return;
    L5:
        mIsCheckMediaCodecHdrDecode = true;
        f.h(new f(new AnonymousClass1(), "testHEVCProfileMain10HDR10_Thread", "\u200bcom.yy.transvod.player.mediafilter.VideoDecodeFilter", "com.yy.transvod.player.mediafilter.VideoDecodeFilter#checkIsSupportMediaCodecHdrDecode"), "\u200bcom.yy.transvod.player.mediafilter.VideoDecodeFilter").start();
    }

    private boolean createVideoDecode(int r6, boolean r7) {
        adjustDecodePlan(r6);
        if (r7 == true) goto L5;
    L8:
        TLog.info(this, "createVideoDecode : netCodec = " + r6 + " mH264HwDecodeFirst = " + this.mH264HwDecodeFirst + " mH265SwDecodeFirst = " + this.mH265SwDecodeFirst + " isHdrStream = " + r7 + " isSupportHdrDecode = " + isSupportHdrDecode());
        if (2002 != r6) goto L29;
        if (this.mH265SwDecodeFirst == false) goto L23;
        if (r7 == false) goto L16;
        handleHdrNoSupportError();
        return false;
    L16:
        if (this.mIttiamDecoder != null) goto L20;
        this.mIttiamDecoder = new VideoIttiamDecodeFilter(this.mOpenGLRender, this.mQualityMonitor);
        IVodMessageHandler r8 = this.mMessageHander.get();
        if (r8 == null) goto L20;
        this.mIttiamDecoder.setMessageHandler(r8);
    L20:
        this.mVideoDecoder = this.mIttiamDecoder;
        QualityMonitor r9 = this.mQualityMonitor;
        int r10 = 3;
    L21:
        r9.setDecodeType(r10);
        this.mOpenGLRender.disableGlSurface(false);
    L47:
        this.mVideoDecoder.setMediaSource(this.mMediaSource);
        WeakReference<IVodMessageHandler> r11 = this.mMessageHander;
        if (r11 == null) goto L50;
        this.mVideoDecoder.setMessageHandler(r11.get());
    L50:
        this.mVideoDecoder.setTrackId(this.mTrackId);
        this.mVideoDecoder.setController(this.mController);
        this.mVideoDecoder.connect(this.mDownStream);
        this.mVideoDecoder.setup();
        return true;
    L23:
        if (this.mHWDecoder != null) goto L27;
        this.mHWDecoder = new VideoMediaCodecDecodeFilter(this.mOpenGLRender, this.mForceUse601ColorStandard, this.isRenderExceptionModel, this.mQualityMonitor);
        IVodMessageHandler r12 = this.mMessageHander.get();
        if (r12 == null) goto L27;
        this.mHWDecoder.setMessageHandler(r12);
    L27:
        ((VideoMediaCodecDecodeFilter) this.mHWDecoder).setDirectRenderToSurface(r7);
        this.mVideoDecoder = this.mHWDecoder;
        this.mQualityMonitor.setDecodeType(4);
        goto L47
    L29:
        if (2000 != r6) goto L47;
        if (this.mH264HwDecodeFirst == true) goto L33;
        if (r7 == false) goto L42;
        handleHdrNoSupportError();
        return false;
    L42:
        if (this.mFfmpegDecoder != null) goto L46;
        this.mFfmpegDecoder = new VideoFfmpegDecodeFilter(this.mOpenGLRender, this.mQualityMonitor);
        IVodMessageHandler r13 = this.mMessageHander.get();
        if (r13 == null) goto L46;
        this.mFfmpegDecoder.setMessageHandler(r13);
    L46:
        this.mVideoDecoder = this.mFfmpegDecoder;
        r9 = this.mQualityMonitor;
        r10 = 2;
        goto L21
    L33:
        if (this.mHWDecoder != null) goto L37;
        this.mHWDecoder = new VideoMediaCodecDecodeFilter(this.mOpenGLRender, this.mForceUse601ColorStandard, this.isRenderExceptionModel, this.mQualityMonitor);
        IVodMessageHandler r14 = this.mMessageHander.get();
        if (r14 == null) goto L37;
        this.mHWDecoder.setMessageHandler(r14);
    L37:
        ((VideoMediaCodecDecodeFilter) this.mHWDecoder).setDirectRenderToSurface(r7);
        this.mVideoDecoder = this.mHWDecoder;
        this.mQualityMonitor.setDecodeType(1);
        goto L47
    L5:
        if (isSupportHdrDecode() == true) goto L8;
        handleHdrNoSupportError();
        return false;
    }

    private void handleHdrNoSupportError() {
        TLog.error(this, "VideoDecodeFilter handleHdrNoSupportError");
        this.mFilterDisable = true;
        WeakReference<IVodMessageHandler> r0 = this.mMessageHander;
        if (r0 == null) goto L8;
        IVodMessageHandler r1 = r0.get();
        if (r1 == null) goto L9;
        TLog.error(this, "VideoDecodeFilter do handleHdrNoSupportError");
        r1.handleMessage(Message.obtain(null, 5100));
        return;
    L9:
        return;
    }

    public static boolean isSupportHdrDecode() {
        int r0 = YYHDRCapacityReflector.Instance().isSupportHDRDecode();
        if (r0 != YYHDRCapacityReflector.ReflectorError) goto L12;
        Object r1 = mLockForHdrCheck;
        monitor-enter(r1);
        boolean r2 = mHdrDecodeSupportFromMediaCodec;     // Catch: Throwable -> L9
        monitor-exit(r1);     // Catch: Throwable -> L9
        return r2;
    L9:
        th = move-exception;
        throw th;
    L12:
        if (r0 <= 0) goto L14;
        return true;
    L14:
        return false;
    }

    private void switchToHWBufferDecoder(MediaSample r6) {
        TLog.info(this, "switchToHWBufferDecoder start");
        this.mHWDecoder.stop();
        this.mHWDecoder.release();
        this.mHWDecoder = null;
        boolean r0 = this.mForceUse601ColorStandard;
        this.mForceUse601ColorStandard = true;
        AVframe r2 = r6.avFrame;
        createVideoDecode(r2.netCodec, r2.isHdrStream);
        MediaFormat r3 = createVideoMediaFormat(r6);
        this.mVideoDecoder.config("setFormat", r3, r6.avFrame.playTaskID, true);
        this.mForceUse601ColorStandard = r0;
        this.mHWCodecBufferModeSwitch = false;
        TLog.info(this, "switchToHWBufferDecoder end");
    }

    private void switchToSwVideoDecoder(MediaSample r5) {
        TLog.info(this, "VideoHwDecodeFilter switch start");
        this.mVideoDecoder.stop();
        AVframe r0 = r5.avFrame;
        createVideoDecode(r0.netCodec, r0.isHdrStream);
        MediaFormat r1 = createVideoMediaFormat(r5);
        this.mVideoDecoder.config("setFormat", r1, r5.avFrame.playTaskID, true);
        this.mHWCodecNeedSwitch = false;
        TLog.info(this, "VideoHwDecodeFilter switch end");
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter
    public boolean disableVideoDecode(boolean r2) {
        CodecFilter r0 = this.mVideoDecoder;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.disableVideoDecode(r2);
    }

    public long getCurrentVideoNetCodec() {
        return this.mCurrentVideoCodec;
    }

    public boolean getH264HwDecodeFirst() {
        return this.mH264HwDecodeFirst;
    }

    public boolean getH265SwDecodeFirst() {
        return this.mH265SwDecodeFirst;
    }

    public String getHDRDebugInfo() {
        StringBuilder r0 = new StringBuilder();
        r0.append("hdrStream = ");
        if (this.mDebugInfoIsHdrSteam == false) goto L5;
        String r1 = "yes";
    L6:
        r0.append(r1);
        String r2 = r0.toString();
        CodecFilter r3 = this.mVideoDecoder;
        if (r3 != null) goto L9;
        String r4 = "null";
    L14:
        return r2 + ", renderFormat = " + r4;
    L9:
        if ((r3 instanceof VideoMediaCodecDecodeFilter) == false) goto L11;
        r4 = ((VideoMediaCodecDecodeFilter) r3).getRenderFormatDes();
        goto L14
    L11:
        r4 = "sdr(yuv420)";
        goto L14
    L5:
        r1 = "no";
        goto L6
    }

    public void h264HwDecodeFirst(boolean r1) {
        this.mH264HwDecodeFirst = r1;
        this.mUserH264HwDecodeFirstFlag = r1;
    }

    public void h265SwDecodeFirst(boolean r1) {
        this.mH265SwDecodeFirst = r1;
        this.mUserH265SwDecodeFirstFlag = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void processMediaSample(MediaSample r9) {
        if (this.mFilterDisable == false) goto L7;
        TLog.warn(this, "VideoDecodeFilter is disable, processMediaSample : pts = " + r9.pts);
        freeSample(r9);
        return;
    L7:
        if (r9.keyFrame == false) goto L27;
        AVframe r0 = r9.avFrame;
        this.mDebugInfoIsHdrSteam = r0.isHdrStream;
        boolean r4 = false;
        if (r0.netCodec == this.mCurrentVideoCodec) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == false) goto L15;
        TLog.info(this, "processMediaSample : netCodec = " + r9.avFrame.netCodec + " mCurrentVideoCodec = " + this.mCurrentVideoCodec);
        this.mCurrentVideoCodec = (long) r9.avFrame.netCodec;
    L15:
        if (r9.avFrame.streamId == this.mCurrentStreamId) goto L17;
        r4 = true;
    L17:
        if (r4 == false) goto L19;
        TLog.info(this, "processMediaSample : streamId = " + r9.avFrame.streamId + " mCurrentStreamId = " + this.mCurrentStreamId);
        this.mCurrentStreamId = r9.avFrame.streamId;
    L19:
        if (r1 == true) goto L21;
        if (r4 == false) goto L27;
    L21:
        long r2 = System.currentTimeMillis();
        AVframe r3 = r9.avFrame;
        if (createVideoDecode(r3.netCodec, r3.isHdrStream) == true) goto L25;
        freeSample(r9);
        return;
    L25:
        this.mVideoDecoder.config("setFormat", createVideoMediaFormat(r9), r9.avFrame.playTaskID, true);
        TLog.info(this, "[trace-vfvs] createVideoDecode cost time = " + (System.currentTimeMillis() - r2));
        goto L27
    L11:
        r1 = false;
    L27:
        if (this.mHWCodecNeedSwitch == false) goto L36;
        if ((this.mVideoDecoder instanceof VideoMediaCodecDecodeFilter) == false) goto L36;
        if (r9.keyFrame == true) goto L34;
        TLog.warn(this, "VideoHwDecodeFilter HW switch to SW : drop non-keyFrame pts = " + r9.avFrame.pts);
        freeSample(r9);
        return;
    L34:
        switchToSwVideoDecoder(r9);
    L36:
        if (this.mHWCodecBufferModeSwitch == true) goto L38;
    L46:
        this.mVideoDecoder.processMediaSample(r9);
        return;
    L38:
        if (this.mForceUse601ColorStandard == true) goto L46;
        if ((this.mVideoDecoder instanceof VideoMediaCodecDecodeFilter) == false) goto L46;
        if (r9.keyFrame == true) goto L45;
        TLog.warn(this, "VideoHwDecodeFilter texture switch to buffer decode: drop non-keyFrame pts = " + r9.avFrame.pts);
        freeSample(r9);
        return;
    L45:
        switchToHWBufferDecoder(r9);
        goto L46
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        this.mVideoDecoder = null;
        CodecFilter r1 = this.mHWDecoder;
        if (r1 == null) goto L5;
        r1.release();
        this.mHWDecoder = null;
    L5:
        CodecFilter r2 = this.mFfmpegDecoder;
        if (r2 == null) goto L8;
        r2.release();
        this.mFfmpegDecoder = null;
    L8:
        CodecFilter r3 = this.mIttiamDecoder;
        if (r3 == null) goto L11;
        r3.release();
        this.mIttiamDecoder = null;
    L11:
        CodecFilter r4 = this.mOpenHevcDecoder;
        if (r4 == null) goto L14;
        r4.release();
        this.mOpenHevcDecoder = null;
    L14:
        this.mFilterDisable = false;
    }

    public void setHWCodecNeedSwitch(boolean r1) {
        this.mHWCodecNeedSwitch = r1;
    }

    public void setOpenGLRender(IVideoRender r1, boolean r2) {
        this.mOpenGLRender = r1;
        this.mForceUse601ColorStandard = r2;
    }

    public void setRenderExceptionModel(boolean r1) {
        this.isRenderExceptionModel = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setup() {
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void stop() {
        CodecFilter r0 = this.mVideoDecoder;
        if (r0 == null) goto L5;
        r0.stop();
        this.mVideoDecoder.postSyncMessage();
    L5:
        this.mCurrentVideoCodec = -1;
        this.mCurrentStreamId = -1;
        this.mH264HwDecodeFirst = this.mUserH264HwDecodeFirstFlag;
        this.mH265SwDecodeFirst = this.mUserH265SwDecodeFirstFlag;
        this.mFilterDisable = false;
    }

    public void switchToHWBufferMode() {
        this.mHWCodecBufferModeSwitch = true;
    }
}
