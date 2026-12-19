package com.yy.transvod.player.mediafilter;

import android.content.Context;
import android.os.Message;
import android.view.SurfaceView;
import android.view.TextureView;
import com.yy.transvod.player.common.AVframe;
import com.yy.transvod.player.common.MediaAllocator;
import com.yy.transvod.player.core.IVodMessageHandler;
import com.yy.transvod.player.core.QualityMonitor;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.custom.ICustomGLRender;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import com.yy.transvod.player.opengles.OpenGLRender;
import com.yy.transvod.player.opengles.OutputSurfaceView;
import com.yy.transvod.player.opengles.OutputTextureView;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public final class OpenGLFilter extends ThreadFilter {
    private AtomicBoolean mCanProcessInput;
    private AtomicBoolean mCanUpdateConfig;
    private boolean mClearRender;
    private boolean mEnableFastDraw;
    private boolean mIsLogFirstVideoSample;
    private AtomicBoolean mIsPause;
    private AtomicBoolean mIsSetup;
    private OpenGLRender.OnOpenGLRenderMessageListener mOnVideoRenderMessageListener;
    private OpenGLRender mOpenGLRender;
    private long mOutputFrameCount;
    protected WeakReference<QualityMonitor> mQualityMonitor;
    private long mSeekSeqNum;
    private long mStaticsTimeStart;
    private int mVideoID;
    private final String tag;

    public OpenGLFilter(Context r9, Object r10, int r11, boolean r12, int r13, QualityMonitor r14, ICustomGLRender r15) {
        super(true);
        this.tag = OpenGLFilter.class.getSimpleName();
        this.mOpenGLRender = null;
        this.mClearRender = false;
        this.mIsSetup = new AtomicBoolean(false);
        this.mIsPause = new AtomicBoolean(false);
        this.mCanProcessInput = new AtomicBoolean(false);
        this.mCanUpdateConfig = new AtomicBoolean(false);
        this.mSeekSeqNum = 0;
        this.mEnableFastDraw = false;
        this.mVideoID = -1;
        this.mQualityMonitor = new WeakReference(null);
        this.mIsLogFirstVideoSample = false;
        this.mOutputFrameCount = 0;
        this.mStaticsTimeStart = 0;
        this.mOnVideoRenderMessageListener = new AnonymousClass1(this);
        if ((r10 instanceof SurfaceView) == false) goto L7;
        OpenGLRender r0 = new OutputSurfaceView(r9, r11, r13, r14, r15);
    L5:
        this.mOpenGLRender = r0;
    L9:
        this.mClearRender = r12;
        this.mThread.setName("video render");
        this.mThread.setPriority(-8);
        this.mOpenGLRender.setYYThread(this.mThread);
        this.mOpenGLRender.setVideoRTypeAndDARatio(0, 0.0f);
        this.mOpenGLRender.setOnOpenGLRenderMessageListener(this.mOnVideoRenderMessageListener);
        this.mQualityMonitor = new WeakReference(r14);
        super.setup();
        this.mOpenGLRender.init(r10);
        return;
    L7:
        if ((r10 instanceof TextureView) == false) goto L9;
        r0 = new OutputTextureView(r9, r11, r13, r14, r15);
        goto L5
    }

    private void internalSampleClear() {
        if (this.mInputQueue.isEmpty() == true) goto L14;
        int r0 = 0;
    L5:
        MediaSample r2 = this.mInputQueue.poll();
        if (r2 == null) goto L15;
        r0 = r0 + 1;
        statisticDrop(r2, 9, "player is stopped");
        if (r2.info.data == null) goto L13;
        if (this.mFreeQueue.getElementCount() >= 25) goto L12;
        this.mFreeQueue.add(r2.info.data);
    L12:
        r2.info.data = null;
    L13:
        MediaAllocator.getInstance().free(r2);
    L15:
        TLog.info(this, String.format("there are still %d entries in queue that not presented, freeQueue %d entries.", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.mFreeQueue.getElementCount())}));
        this.mFreeQueue.clear();
        this.mIsLogFirstVideoSample = false;
        return;
    L14:
        r0 = 0;
        goto L15
    }

    private void setupRender() {
        TLog.info(this, "OpenGLFilter.setupRender enter.");
        this.mCanProcessInput.set(true);
        TLog.info(this, "OpenGLFilter.setupRender leave.");
    }

    private void updateConfig(MediaInfo r2) {
        if (this.mCanUpdateConfig.get() == true) goto L6;
        TLog.error(this, "render config error" + this.mCanUpdateConfig.get());
        return;
    L6:
        OpenGLRender r0 = this.mOpenGLRender;
        if (r0 == null) goto L10;
        r0.updateInfo(r2);
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void config(String r1, Object r2, int r3, boolean r4) {
        if (r1.compareTo("updateMediaInfo") == 0) goto L5;
        return;
    L5:
        if ((r2 instanceof MediaInfo) == false) goto L9;
        MediaInfo r5 = MediaInfo.alloc();
        r5.copy((MediaInfo) r2);
        this.mThread.removeMessages(2409);
        this.mThread.sendMessage(Message.obtain(null, 2409, r5));
        return;
    }

    protected void finalize() throws Throwable {
        super.finalize();
    }

    public OpenGLRender getVideoRender() {
        return this.mOpenGLRender;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public void handleMessage(Message r3) {
        int r0 = r3.what;
        if (r0 != 2202) goto L5;
        TLog.info(this, "handle message: PLAYBACK_RENDER_PENDING_CLEAR");
        OpenGLRender r1 = this.mOpenGLRender;
        if (r1 == null) goto L17;
        r1.drawClear();
    L17:
        OpenGLRender r2 = this.mOpenGLRender;
        if (r2 == null) goto L21;
        r2.handleMessage(r3);
        return;
    L21:
        return;
    L5:
        if (r0 != 2203) goto L7;
        TLog.info(this, "handle message: PLAYBACK_RENDER_SAMPLES_CLEAR");
        internalSampleClear();
        goto L17
    L7:
        if (r0 != 2408) goto L9;
        setupRender();
        goto L17
    L9:
        if (r0 == 2409) goto L11;
        super.handleMessage(r3);
        goto L17
    L11:
        updateConfig((MediaInfo) r3.obj);
        goto L17
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void handlerror(int r1) {
        super.handlerror(r1);
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter
    protected void onInputAvailable() {
        MediaSample r0 = this.mInputQueue.poll();
        if (r0 != null) goto L5;
        return;
    L5:
        boolean r2 = true;
        if (this.mIsLogFirstVideoSample == true) goto L8;
        this.mIsLogFirstVideoSample = true;
        TLog.info(this, "[trace-vfvs] processMediaSample : first video sample ready to rend, sample type = " + r0.info.type + " pts = " + r0.pts);
    L8:
        TransVodStatistic.plant(r0, 9);
        OpenGLRender r1 = this.mOpenGLRender;
        if (r1 == null) goto L18;
        r1.draw(r0);
        if (this.mOpenGLRender.available() == true) goto L13;
    L16:
        boolean r3 = true;
    L17:
        r0.ignoreJank = r3;
        goto L18
    L13:
        if (shouldIgnoreJankForBackground() == true) goto L16;
        r3 = false;
    L18:
        TransVodStatistic.plant(r0, 10);
        this.mOutputFrameCount++;
        long r4 = System.currentTimeMillis();
        long r6 = r4 - this.mStaticsTimeStart;
        if (r6 < 5000) goto L21;
        float r5 = this.mOutputFrameCount / (r6 / 1000.0f);
        this.mStaticsTimeStart = r4;
        this.mOutputFrameCount = 0;
        TLog.info(this, "openGlFilter render fps = " + r5);
    L21:
        QualityMonitor r7 = this.mQualityMonitor.get();
        long r8 = r0.afterRenderTick - r0.recvStamp;
        if (r7 == null) goto L24;
        r7.addRenderFramesInCycle();
        r7.setRecToRenderDelay((int) r8);
        r7.setLastRenderTimeStamp(System.currentTimeMillis());
    L24:
        int r9 = r0.avFrame.videoID;
        if (r9 == this.mVideoID) goto L28;
        this.mVideoID = r9;
        r0.firstFrameOfStream = true;
    L28:
        if (this.mController.getVodProxy().getSourceFormat() == 3) goto L31;
        r2 = false;
    L31:
        statisticReport(r0, r2);
        ByteBuffer r10 = r0.info.data;
        if (r10 == null) goto L34;
        this.mFreeQueue.add(r10);
    L34:
        freeSample(r0);
        if (this.mInputQueue.isEmpty() == true) goto L38;
        this.mThread.sendEmptyMessage(2102);
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void onResume() {
        super.onResume();
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public void onStart() {
        this.mOpenGLRender.onGLThreadStart();
        TLog.info(this, "OpenGLFilter.onStart.");
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public void onStop() {
        TLog.info(this, "OpenGLFilter.onStop.");
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void pause(int r3) {
        this.mIsPause.set(true);
        this.mPlayTaskID = r3;
        IVodMessageHandler r4 = this.mMessageHander.get();
        if (r4 == null) goto L5;
        r4.handleMessage(Message.obtain(null, 5201));
    L5:
        TLog.info(this, "OpenGLFilter pause");
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void processClear() {
        TLog.info(this, "sendEmptyMessage(PLAYBACK_RENDER_PENDING_CLEAR)");
        this.mThread.removeMessages(2202);
        this.mThread.sendEmptyMessage(2202);
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void processMediaSample(MediaSample r6) {
        if (r6 != null) goto L4;
    L58:
        TLog.error(this, "render process error");
        freeSample(r6);
        return;
    L4:
        if (r6.avFrame == null) goto L58;
        if (this.mCanProcessInput.get() == false) goto L58;
        if (this.mIsPause.get() == false) goto L11;
    L56:
        freeSample(r6);
        return;
    L11:
        if (this.mIsSetup.get() == false) goto L56;
        if (TLog.isDebug() == false) goto L16;
        TLog.debug(this.tag, "processMediaSample sample(bDiscard=" + r6.avFrame.bDiscarded + ", seqNum=" + r6.avFrame.seekSeqNum + ", pts=" + r6.avFrame.pts + ") currentSeqNum=" + this.mSeekSeqNum);
    L16:
        AVframe r0 = r6.avFrame;
        if (r0 == null) goto L25;
        if (r0.bDiscarded == false) goto L21;
    L22:
        freeSample(r6);
        return;
    L21:
        if (r0.seekSeqNum != this.mSeekSeqNum) goto L22;
    L25:
        if (r6.isSeekAccurteFlag == false) goto L31;
        if (this.mFilterEnable == true) goto L31;
        freeSample(r6);
        return;
    L31:
        if (this.mInputQueue.getElementCount() < 15) goto L37;
        MediaSample r1 = this.mInputQueue.poll();
        ByteBuffer r2 = r1.info.data;
        if (r2 == null) goto L35;
        this.mFreeQueue.add(r2);
    L35:
        freeSample(r1);
    L37:
        if (r6.info.type == 8) goto L45;
        ByteBuffer r3 = this.mFreeQueue.poll();
        int r4 = r6.info.data.remaining();
        if (r3 != null) goto L41;
    L42:
        r3 = ByteBuffer.allocateDirect(r4);
        TLog.info(this, "allocate a new one. capacity:" + r4);
    L43:
        r3.clear();
        r6.info.data.mark();
        r3.put(r6.info.data).flip();
        r6.info.data.reset();
        r6.info.data = r3;
        goto L45
    L41:
        if (r3.capacity() >= r4) goto L43;
    L45:
        if (this.mController.getStatus() == 4) goto L51;
        if (this.mController.getStatus() == 5) goto L51;
        freeSample(r6);
        return;
    L51:
        if (r6.info.type != 8) goto L53;
        long r5 = 0;
    L54:
        TransVodStatistic.plant(r6, 11, r5);
        TransVodStatistic.plant(r6, 8);
        this.mInputQueue.add(r6);
        this.mThread.sendEmptyMessage(2102);
        return;
    L53:
        r5 = 1;
        goto L54
    }

    public void readPixels(Executor r2, Object r3) {
        this.mOpenGLRender.readPixels(r2, r3);
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        this.mThread.removeMessages(2407);
        this.mThread.sendEmptyMessage(2407);
        this.mThread.stopAndrelease();
        this.mFreeQueue.clear();
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void resume(int r3) {
        this.mIsPause.set(false);
        this.mPlayTaskID = r3;
        IVodMessageHandler r4 = this.mMessageHander.get();
        if (r4 == null) goto L5;
        r4.handleMessage(Message.obtain(null, 5202));
    L5:
        TLog.info(this, "OpenGLFilter resume");
    }

    public void setClearColor(float r2, float r3, float r4, float r5) {
        OpenGLRender r0 = this.mOpenGLRender;
        if (r0 == null) goto L6;
        r0.setClearColor(r2, r3, r4, r5);
        return;
    }

    public void setDisplayMode(int r2) {
        OpenGLRender r0 = this.mOpenGLRender;
        if (r0 == null) goto L6;
        r0.setDisplayMode(r2);
        return;
    }

    public void setIsSpecialMp4WithAlpha(boolean r2) {
        OpenGLRender r0 = this.mOpenGLRender;
        if (r0 == null) goto L6;
        r0.setIsSpecialMp4WithAlpha(r2);
        return;
    }

    public void setOrientationMode(int r2) {
        OpenGLRender r0 = this.mOpenGLRender;
        if (r0 == null) goto L6;
        r0.setOrientateMode(r2);
        return;
    }

    public void setRotateMode(int r2) {
        OpenGLRender r0 = this.mOpenGLRender;
        if (r0 == null) goto L6;
        r0.setRotateMode(r2);
        return;
    }

    public void setVideoRTypeAndDARatio(int r2, float r3) {
        OpenGLRender r0 = this.mOpenGLRender;
        if (r0 == null) goto L6;
        r0.setVideoRTypeAndDARatio(r2, r3);
        return;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void setup() {
        TLog.info(this, "OpenGLFilter.setup enter.");
        if (this.mIsSetup.get() == false) goto L8;
        String r0 = "OpenGLFilter.setup return.";
    L5:
        TLog.info(this, r0);
        return;
    L8:
        if (this.mController.getVodProxy().getSourceFormat() != 3) goto L10;
        boolean r1 = true;
    L11:
        this.mEnableFastDraw = r1;
        this.mIsSetup.set(true);
        this.mCanUpdateConfig.set(true);
        this.mThread.removeMessages(2408);
        this.mThread.sendEmptyMessage(2408);
        r0 = "OpenGLFilter.setup leave.";
        goto L5
    L10:
        r1 = false;
        goto L11
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void stop() {
        TLog.info(this, "OpenGLFilter.stop enter.");
        if (this.mIsSetup.get() == true) goto L7;
        String r0 = "OpenGLFilter.stop return.";
    L5:
        TLog.info(this, r0);
        return;
    L7:
        this.mIsSetup.set(false);
        this.mIsPause.set(false);
        this.mCanUpdateConfig.set(false);
        this.mCanProcessInput.set(false);
        if (this.mClearRender == false) goto L10;
        this.mThread.removeMessages(2202);
        this.mThread.sendEmptyMessage(2202);
    L10:
        this.mThread.removeMessages(2203);
        this.mThread.sendEmptyMessage(2203);
        r0 = "OpenGLFilter.stop leave.";
        goto L5
    }

    public void updateSeekSeqNum(long r1) {
        this.mSeekSeqNum = r1;
    }
}
