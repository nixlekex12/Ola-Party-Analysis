package com.yy.transvod.player.mediafilter;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.os.Message;
import com.applovin.mediation.MaxErrorCodes;
import com.yy.transvod.player.common.MediaAllocator;
import com.yy.transvod.player.core.TransVodStatistic;
import com.yy.transvod.player.log.TLog;
import com.yy.transvod.player.mediacodec.MediaInfo;
import com.yy.transvod.player.mediacodec.MediaSample;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes10.dex */
public final class AudioTrackFilter extends ThreadFilter {
    private Method getLatencyMethod;
    private boolean isDashProto;
    private long mAudioLatency;
    private AudioTrack mAudioTrack;
    private final List<AudioTrackInnerBuffer> mAudioTrackPtsQueue;
    private long mAudioTrackWriteIndex;
    private int mChannels;
    private volatile MediaFormat mCurrentFormat;
    private byte[] mInputData;
    private boolean mIsGetTimestampSucceed;
    private AtomicBoolean mIsPause;
    private AtomicBoolean mIsStop;
    private long mLastAudioTrackPts;
    private long mLastTimestampSampleTimeUs;
    private long mLatencyUs;
    private volatile MediaFormat mNewFormat;
    private int mSampleRate;
    private int mVideoID;
    private AtomicInteger mVolume;
    private long mWritedDuration;
    private long mWritedSamples;
    private final String tag;

    private static class AudioTrackInnerBuffer {
        long position;
        long pts;

        AudioTrackInnerBuffer(long r1, long r3) {
            this.position = r1;
            this.pts = r3;
        }
    }

    public AudioTrackFilter() {
        this.tag = AudioTrackFilter.class.getSimpleName();
        this.mInputData = null;
        this.mVideoID = -1;
        this.mNewFormat = null;
        this.mCurrentFormat = null;
        this.mAudioTrack = null;
        this.mIsStop = new AtomicBoolean(false);
        this.mIsPause = new AtomicBoolean(false);
        this.mVolume = new AtomicInteger(-1);
        this.mWritedSamples = 0;
        this.mWritedDuration = 0;
        this.mLastTimestampSampleTimeUs = 0;
        this.isDashProto = false;
        this.mAudioTrackPtsQueue = new LinkedList();
        this.mAudioTrackWriteIndex = 0;
        this.mLastAudioTrackPts = 0;
        this.mIsGetTimestampSucceed = false;
        this.mAudioLatency = 0;
        this.mThread.setName("audio playback");
        this.mThread.setPriority(-16);
    }

    private boolean calcCurSampleRenderTime(MediaSample r9) {
        TransVodStatistic.plant(r9, 10);
        if (this.mIsGetTimestampSucceed == true) goto L5;
    L10:
        AudioTimestamp r0 = new AudioTimestamp();
        if (this.mAudioTrack.getTimestamp(r0) == false) goto L16;
        long r4 = ((framePositionToPts(r0.framePosition) * 1000000) + (System.nanoTime() - r0.nanoTime)) / 1000000;
        if (Math.abs(r9.pts - r4) > 250) goto L18;
        this.mIsGetTimestampSucceed = true;
        long r2 = r9.pts - r4;
        this.mAudioLatency = r2;
        r9.afterRenderTick += r2;
        return true;
    L18:
        return false;
    L16:
        return false;
    L5:
        if ((this.mAudioTrackWriteIndex % 21) == 0) goto L10;
        r9.afterRenderTick += this.mAudioLatency;
        if (TLog.isDebug() == false) goto L9;
        TLog.traceLog(this, "[trace-av-sync]", "syncDelta mAudioLatency = " + this.mAudioLatency);
    L9:
        return true;
    }

    private void checkAudioTrack() {
        if (this.mCurrentFormat != null) goto L5;
    L6:
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L8:
        if (this.mCurrentFormat != null) goto L12;
        resetSourceFormat();     // Catch: Throwable -> L16
        internalCreatePlayback(this.mNewFormat);     // Catch: Throwable -> L16
        this.mCurrentFormat = this.mNewFormat;     // Catch: Throwable -> L16
        TLog.info(this, " create AudioTrack  current channel count  " + this.mCurrentFormat.getInteger("channel-count"));     // Catch: Throwable -> L16
    L10:
        internalSampleClear();     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);     // Catch: Throwable -> L16
        return;
    L12:
        if (this.mCurrentFormat.equals(this.mNewFormat) == true) goto L14;
        resetSourceFormat();     // Catch: Throwable -> L16
        internalCreatePlayback(this.mNewFormat);     // Catch: Throwable -> L16
        this.mCurrentFormat = this.mNewFormat;     // Catch: Throwable -> L16
        TLog.info(this, " create AudioTrack  current channel count  " + this.mCurrentFormat.getInteger("channel-count"));     // Catch: Throwable -> L16
        goto L10
    L5:
        if (this.mCurrentFormat.equals(this.mNewFormat) == false) goto L6;
    }

    private AudioTrack createAudioTrack(int r10, int r11) {
        this.mSampleRate = r10;
        this.mChannels = r11;
        resetSourceFormat();
        int r7 = ((r11 << 1) * 2048) * 1;
        if (r11 != 1) goto L5;
        int r5 = 4;
    L17:
        this.mInputData = new byte[r7];
        return new AudioTrack(3, r10, r5, 2, r7, 1);
    L20:
        e = move-exception;
        TLog.info(this, "createAudioTrack error = " + e.getMessage());
        return null;
    L5:
        if (r11 == 2) goto L15;
        if (r11 != 4) goto L8;
        r5 = MaxErrorCodes.NO_FILL;
        goto L17
    L8:
        if (r11 != 6) goto L10;
        r5 = 252;
        goto L17
    L10:
        if (r11 == 8) goto L12;
        r5 = 1;
        goto L17
    L12:
        r5 = 1020;
        goto L17
    L15:
        r5 = 12;
        goto L17
    }

    private long framePositionToPts(long r7) {
        long r0 = this.mLastAudioTrackPts;
    L4:
        if (this.mAudioTrackPtsQueue.isEmpty() == true) goto L10;
        AudioTrackInnerBuffer r2 = this.mAudioTrackPtsQueue.get(0);
        if (r2 == null) goto L10;
        if (r7 < r2.position) goto L10;
        r0 = r2.pts;
        this.mLastAudioTrackPts = r0;
        this.mAudioTrackPtsQueue.remove(r2);
    L10:
        return r0;
    }

    private void internalCreatePlayback(MediaFormat r6) {
        TLog.info(this, "AudioTrackFilter.internalCreatePlayback enter.");
        if (r6 != null) goto L6;
        TLog.error(this, "MediaFormat is null");
        return;
    L6:
        int r0 = r6.getInteger("sample-rate");
        int r7 = r6.getInteger("channel-count");
        AudioTrack r1 = this.mAudioTrack;
        if (r1 == null) goto L9;
        int r2 = r1.getSampleRate();
    L10:
        AudioTrack r3 = this.mAudioTrack;
        if (r3 == null) goto L13;
        int r4 = r3.getChannelCount();
    L14:
        AudioTrack r5 = this.mAudioTrack;
        if (r5 == null) goto L20;
        if (r0 != r2) goto L20;
        if (r7 != r4) goto L20;
        String r8 = "error: no need to create";
    L35:
        TLog.info(this, r8);
    L36:
        TLog.info(this, "AudioTrackFilter.internalCreatePlayback  leave.");
        return;
    L20:
        if (r5 != null) goto L22;
    L24:
        TLog.info(this, String.format("create AudioTrack. sampleRate:%d, channels:%d", new Object[]{Integer.valueOf(r0), Integer.valueOf(r7)}));
        AudioTrack r9 = createAudioTrack(r0, r7);
        this.mAudioTrack = r9;
        if (r9 != null) goto L27;
        r8 = "error: audioTrack create error";
        goto L35
    L27:
        if (r9.getState() != 0) goto L31;
        TLog.error(this, "create audio track failed, state is uninitialized!");
        return;
    L31:
        if (this.mVolume.get() == (-1)) goto L33;
        TLog.info(this.tag, "delay set volume:" + this.mVolume.get());
        setVolume(this.mVolume.get());
    L33:
        this.mAudioTrack.play();
        this.mIsStop.set(false);
        goto L36
    L22:
        if (r5.getState() == 0) goto L24;
        this.mAudioTrack.flush();
        this.mAudioTrack.stop();
        this.mAudioTrack.release();
        TLog.info(this, "remove AudioTrack.");
        goto L24
    L13:
        r4 = 0;
        goto L14
    L9:
        r2 = 0;
        goto L10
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
        TLog.info(this, String.format("there are still %d entries in audio queue that not presented, freeQueue %d entries.", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.mFreeQueue.getElementCount())}));
        return;
    L14:
        r0 = 0;
        goto L15
    }

    private void resetSourceFormat() {
        if (this.mController.getVodProxy().getSourceFormat() == 3) goto L5;
    L7:
        boolean r0 = false;
    L8:
        this.isDashProto = r0;
        return;
    L5:
        if (this.mController.getVodProxy().isVideoSWCodec() == true) goto L7;
        r0 = true;
        goto L8
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void config(String r1, Object r2, int r3, boolean r4) {
        TLog.info(this, "AudioTrackFilter.config  enter");
        this.mIsStop.set(false);
        MediaFormat r5 = (MediaFormat) r2;
        int r6 = r5.getInteger("sample-rate");
        int r7 = r5.getInteger("channel-count");
        monitor-enter(this);
        this.mNewFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", r6, r7);     // Catch: Throwable -> L8
        TLog.info(this, " create AudioTrack  new channel count  " + this.mNewFormat.getInteger("channel-count"));     // Catch: Throwable -> L8
        monitor-exit(this);     // Catch: Throwable -> L8
        TLog.info(this, "AudioTrackFilter.config leave");
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public final void handleMessage(Message r3) {
        int r0 = r3.what;
        if (r0 != 1002) goto L5;
        stopAudioTrack();
        return;
    L5:
        if (r0 == 2203) goto L7;
        super.handleMessage(r3);
        return;
    L7:
        TLog.info(this, "handle message: PLAYBACK_RENDER_SAMPLES_CLEAR");
        internalSampleClear();
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void handlerror(int r1) {
        super.handlerror(r1);
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter
    protected void onInputAvailable() {
        MediaSample r0 = this.mInputQueue.poll();
        if (r0 != null) goto L15;
        return;
    L15:
        checkAudioTrack();     // Catch: Exception -> L12
        MediaInfo r1 = r0.info;     // Catch: Exception -> L12
        int r2 = r1.data.remaining();     // Catch: Exception -> L12
        this.mWritedSamples += (long) ((r2 / 2) * this.mChannels);     // Catch: Exception -> L12
        r1.data.mark();     // Catch: Exception -> L12
        TransVodStatistic.plant(r0, 9);     // Catch: Exception -> L12
        AudioTrack r3 = this.mAudioTrack;     // Catch: Exception -> L12
        ByteBuffer r4 = r1.data;     // Catch: Exception -> L12
        boolean r5 = this.isDashProto;     // Catch: Exception -> L12
        r3.write(r4, r2, 0);     // Catch: Exception -> L12
        int r6 = r0.avFrame.videoID;     // Catch: Exception -> L12
        if (r6 == this.mVideoID) goto L8;
        this.mVideoID = r6;     // Catch: Exception -> L12
        r0.firstFrameOfStream = true;     // Catch: Exception -> L12
    L8:
        this.mAudioTrackPtsQueue.add(new AudioTrackInnerBuffer(this.mAudioTrackWriteIndex * 1024, r0.pts));     // Catch: Exception -> L12
        this.mAudioTrackWriteIndex++;     // Catch: Exception -> L12
        calcCurSampleRenderTime(r0);     // Catch: Exception -> L12
        statisticReport(r0, this.isDashProto);     // Catch: Exception -> L12
        r1.data.reset();     // Catch: Exception -> L12
        this.mFreeQueue.add(r1.data);     // Catch: Exception -> L12
        r1.data = null;     // Catch: Exception -> L12
        freeSample(r0);     // Catch: Exception -> L12
        if (this.mInputQueue.isEmpty() == true) goto L17;
        this.mThread.sendEmptyMessage(2102);     // Catch: Exception -> L12
        return;
    L17:
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        TLog.info(this, "onInputAvailable error = " + e.getMessage());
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
    public /* bridge */ /* synthetic */ void onStart() {
        super.onStart();
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.common.IYYThread.Callback
    public /* bridge */ /* synthetic */ void onStop() {
        super.onStop();
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void pause(int r3) {
        this.mIsPause.set(true);
        this.mPlayTaskID = r3;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void processMediaSample(MediaSample r5) {
        if (this.mIsStop.get() == false) goto L5;
    L26:
        MediaAllocator.getInstance().free(r5);
        return;
    L5:
        if (this.mIsPause.get() == true) goto L26;
        if (r5.info.data == null) goto L26;
        if (this.mInputQueue.getElementCount() < 15) goto L17;
        MediaSample r0 = this.mInputQueue.poll();
        if (r0 == null) goto L17;
        ByteBuffer r1 = r0.info.data;
        if (r1 == null) goto L16;
        this.mFreeQueue.add(r1);
        r0.info.data = null;
    L16:
        MediaAllocator.getInstance().free(r0);
    L17:
        ByteBuffer r2 = this.mFreeQueue.poll();
        int r3 = r5.info.data.remaining();
        if (r2 != null) goto L20;
    L21:
        r2 = ByteBuffer.allocateDirect(r3);
        TLog.info(this, "allocate a new one. capacity:" + r3);
    L22:
        r2.clear();
        r5.info.data.mark();
        r2.put(r5.info.data).flip();
        r5.info.data.reset();
        r5.info.data = r2;
        this.mInputQueue.add(r5);
        if (this.mController.getStatus() != 4) goto L28;
        this.mThread.sendEmptyMessage(2102);
        return;
    L28:
        return;
    L20:
        if (r2.capacity() >= r3) goto L22;
        goto L21
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void release() {
        TLog.info(this, "AudioTrackFilter.release enter");
        this.mThread.removeMessages(1002);
        this.mThread.sendEmptyMessage(1002);
        super.release();
        this.mFreeQueue.clear();
        TLog.info(this, "AudioTrackFilter.release leave");
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void resume(int r3) {
        this.mIsPause.set(false);
        this.mPlayTaskID = r3;
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void setVolume(int r4) {
        monitor-enter(this);
        this.mVolume.set(r4);     // Catch: Throwable -> L18
        if (this.mAudioTrack == null) goto L16;
        float r0 = AudioTrack.getMinVolume();     // Catch: Throwable -> L18
        float r1 = AudioTrack.getMaxVolume();     // Catch: Throwable -> L18
        float r5 = r4 / 1000.0f;
        if (r5 >= r0) goto L10;
    L21:
        this.mAudioTrack.setVolume(r0);     // Catch: Exception -> L15 Throwable -> L18
    L15:
        TLog.info(this, "set volume error");     // Catch: Throwable -> L18
        goto L16
    L10:
        if (r5 <= r1) goto L12;
        r0 = r1;
        goto L21
    L12:
        r0 = r5;
    L16:
        monitor-exit(this);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.transvod.player.mediafilter.ThreadFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public /* bridge */ /* synthetic */ void setup() {
        super.setup();
    }

    @Override // com.yy.transvod.player.mediafilter.MediaFilter, com.yy.transvod.player.mediafilter.IMediaFilter
    public void stop() {
        TLog.info(this, "AudioTrackFilter.stop enter");
        this.mIsStop.set(true);
        this.mAudioTrackPtsQueue.clear();
        this.mAudioTrackWriteIndex = 0;
        this.mLastAudioTrackPts = 0;
        this.mIsGetTimestampSucceed = false;
        this.mAudioLatency = 0;
        this.mThread.removeMessages(2203);
        this.mThread.sendEmptyMessage(2203);
        TLog.info(this, "AudioTrackFilter.stop leave");
    }

    public void stopAudioTrack() {
        TLog.info(this, "AudioTrackFilter.stopAudioTrack enter.");
        monitor-enter(this);
        AudioTrack r0 = this.mAudioTrack;     // Catch: Throwable -> L12
        if (r0 != null) goto L7;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L12
        internalSampleClear();
        this.mInputData = null;
        TLog.info(this, "AudioTrackFilter.stopAudioTrack leave.");
        return;
    L7:
        if (r0.getState() == 0) goto L9;
        this.mAudioTrack.flush();     // Catch: Throwable -> L12
        this.mAudioTrack.stop();     // Catch: Throwable -> L12
        this.mAudioTrack.release();     // Catch: Throwable -> L12
        this.mAudioTrack = null;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }
}
