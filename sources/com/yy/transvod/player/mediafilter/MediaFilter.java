package com.yy.transvod.player.mediafilter;

import android.media.MediaFormat;
import android.os.Message;
import android.os.SystemClock;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.ConcurrentLinkedQueueX;
import com.yy.transvod.player.common.IQueue;
import com.yy.transvod.player.common.MediaAllocator;
import com.yy.transvod.player.core.IVodMessageHandler;
import com.yy.transvod.player.core.TransVodMisc;
import com.yy.transvod.player.core.TransVodProxy;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.mediacodec.MediaUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public abstract class MediaFilter implements IMediaFilter {
    protected MediaController mController;
    protected boolean mDisableVideoDecode;
    protected IMediaFilter mDownStream;
    protected boolean mFilterEnable;
    protected IQueue<MediaSample> mInputQueue;
    protected Object mLock;
    protected String mMediaSource;
    protected WeakReference<IVodMessageHandler> mMessageHander;
    protected IQueue<MediaSample> mOutputQueue;
    protected int mPlayTaskID;
    protected boolean mResumeVideoDecode;
    protected int mTrackId;
    protected VideoGopFilter mVideoGopFilter;
    private final String tag;

    public MediaFilter() {
        this.tag = MediaFilter.class.getSimpleName();
        this.mTrackId = -1;
        this.mPlayTaskID = 0;
        this.mDownStream = null;
        this.mController = null;
        this.mInputQueue = createInputQueue();
        this.mOutputQueue = createOutputQueue();
        this.mMessageHander = new WeakReference(null);
        this.mMediaSource = null;
        this.mFilterEnable = true;
        this.mLock = new Object();
    }

    public final void checkVideoSizeChanged(int r2, int r3, MediaInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r2 == r4.width) goto L6;
    L8:
        IVodMessageHandler r5 = this.mMessageHander.get();
        if (r5 == null) goto L13;
        Message r6 = Message.obtain();
        r6.what = 5015;
        r6.arg1 = r4.width;
        r6.arg2 = r4.height;
        r5.handleMessage(r6);
        return;
    L13:
        return;
    L6:
        if (r3 != r4.height) goto L8;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void config(String r3, Object r4, int r5, boolean r6) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        IMediaFilter r1 = this.mDownStream;     // Catch: Throwable -> L10
        if (r1 == null) goto L8;
        if (r6 == false) goto L8;
        r1.config(r3, r4, r5, r6);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public final void connect(IMediaFilter r2) {
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mDownStream = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    protected MediaFormat createAudioMediaFormat(MediaSample r2) {
        AVframe r3 = r2.avFrame;
        if (MediaUtils.isAACFormat(r3.netCodec) == true) goto L7;
        return null;
    L7:
        return MediaUtils.createAACMediaFormat(r3);
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public IQueue<MediaSample> createInputQueue() {
        return new ConcurrentLinkedQueueX();
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public IQueue<MediaSample> createOutputQueue() {
        return new ConcurrentLinkedQueueX();
    }

    protected MediaFormat createVideoMediaFormat(MediaSample r3) {
        AVframe r4 = r3.avFrame;
        int r0 = r4.netCodec;
        if (r0 != 2000) goto L6;
        return MediaUtils.createAVCFormat(r4);
    L6:
        if (r0 == 2002) goto L11;
        return null;
    L11:
        return MediaUtils.createHevcFormat(r4);
    }

    public boolean disableVideoDecode(boolean r3) {
        TLog.info(this, "disableVideoDecode : " + this.mDisableVideoDecode + " --> " + r3);
        if (r3 == false) goto L5;
    L7:
        this.mDisableVideoDecode = r3;
        return true;
    L5:
        if (this.mDisableVideoDecode == false) goto L7;
        this.mResumeVideoDecode = true;
        goto L7
    }

    public final void disconnect() {
        this.mTrackId = -1;
        Object r0 = this.mLock;
        monitor-enter(r0);
        this.mDownStream = null;     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void errorReport(int r3) {
        int r0 = this.mController.getStatus();
        if (r0 != 4) goto L5;
    L6:
        TransVodProxy r1 = this.mController.getVodProxy();
        if (r1 == null) goto L11;
        r1.error(r3);
        return;
    L11:
        return;
    L5:
        if (r0 == 5) goto L6;
    }

    public final void freeSample(MediaSample r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        MediaAllocator.getInstance().free(r2);
    }

    public final long getAudioHardwareDelay() {
        TransVodStatistic r0 = this.mController.getStatistic();
        if (r0 != null) goto L7;
        return 50;
    L7:
        return r0.getAudioHardwareDelay();
    }

    public final long getCurAudioPts() {
        TransVodStatistic r0 = this.mController.getStatistic();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.getCurAudioPts();
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void handlerror(int r1) {
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public boolean isFilterEnabled() {
        return this.mFilterEnable;
    }

    protected void notifyFirstFrame(MediaSample r7, int r8, int r9) {
        long r0 = System.currentTimeMillis() - this.mController.getPlayStartTime();
        IVodMessageHandler r2 = this.mMessageHander.get();
        if (r2 == null) goto L5;
        r2.handleMessage(Message.obtain(null, 5102, r8, r9, Long.valueOf(r0)));
    L5:
        TLog.info(this, "onFirstFramePresented : first video show,  disPlayWidth = " + r8 + " disPlayHeight = " + r9 + " costMs = " + r0 + " pts = " + r7.pts + "[trace-vfvs] end");
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void pause(int r1) {
    }

    public final void processAVExtraInfo(MediaSample r4) {
        TransVodMisc r0 = this.mController.getVodMisc();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.processAVExtraInfo(r4, this.mMessageHander.get(), this.mMediaSource);
        AVframe r1 = r4.avFrame;
        if (r1 == null) goto L8;
        r1.sei = null;
    L8:
        r4.mAudioExtraInfoList = null;
        r4.mSendStampsList = null;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void processClear() {
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void processMediaSample(MediaSample r1) {
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void resume(int r1) {
    }

    public final void setController(MediaController r1) {
        this.mController = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setFilterEnable(boolean r1) {
        this.mFilterEnable = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setMediaSource(String r1) {
        this.mMediaSource = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setMessageHandler(IVodMessageHandler r2) {
        this.mMessageHander = new WeakReference(r2);
    }

    public final void setTrackId(int r1) {
        this.mTrackId = r1;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void setVolume(int r1) {
    }

    public boolean shouldIgnoreJankForBackground() {
        if (this.mController.isAppBackground() == false) goto L5;
    L8:
        return true;
    L5:
        if ((SystemClock.elapsedRealtime() - this.mController.getAppStateUpdateTime()) < 5000) goto L8;
        return false;
    }

    public final void statisticDrop(MediaSample r1, int r2, String r3) {
        int r4 = this.mController.getStatus();
        if (r4 != 4) goto L5;
    L6:
        this.mController.getStatistic();
        return;
    L5:
        if (r4 == 5) goto L6;
    }

    public final boolean statisticReport(MediaSample r3, boolean r4) {
        int r0 = this.mController.getStatus();
        if (r0 != 4) goto L5;
    L6:
        TransVodStatistic r1 = this.mController.getStatistic();
        if (r1 != null) goto L9;
        return false;
    L9:
        return r1.report(r3, r4);
    L5:
        if (r0 == 5) goto L6;
        return false;
    }

    @Override // com.yy.transvod.player.mediafilter.IMediaFilter
    public void stop() {
    }
}
