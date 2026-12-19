package com.ycloud.svplayer;

import android.annotation.TargetApi;
import android.media.AudioTrack;
import android.media.MediaFormat;
import com.applovin.mediation.MaxErrorCodes;
import com.ycloud.audio.AudioPlaybackRateProcessor;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
@TargetApi(16)
class AudioPlayback {
    public static long PTS_NOT_SET = Long.MIN_VALUE;
    private static final String TAG = "AudioPlayback";
    private MediaFormat mAudioFormat;
    private AudioPlaybackRateProcessor mAudioPlaybackRateProcessor;
    private int mAudioSessionId;
    private int mAudioStreamType;
    private AudioThread mAudioThread;
    private AudioTrack mAudioTrack;
    private BufferQueue mBufferQueue;
    private int mChannelCount;
    private long mCustomPlaybackHeadPosition;
    private int mFrameChunkSize;
    private int mFrameSize;
    private long mLastAudioTrackPlaybackHeadPosition;
    private long mLastPlaybackHeadPositionUs;
    private long mLastPresentationTimeUs;
    private int mPlaybackBufferSize;
    private long mPresentationTimeOffsetUs;
    private int mSampleRate;
    private byte[] mSoundtouchBuffer;
    private float mSpeed;
    private byte[] mTransferBuffer;
    private float mVolumeLeft;
    private float mVolumeRight;

    private class AudioThread extends Thread {
        private boolean mPaused;
        private final Object sync;
        final /* synthetic */ AudioPlayback this$0;

        AudioThread(AudioPlayback r2) {
            this.this$0 = r2;
            super(f.f(AudioPlayback.access$300(), "\u200bcom.ycloud.svplayer.AudioPlayback$AudioThread"));
            this.sync = new Object();
            this.mPaused = true;
        }

        static /* synthetic */ boolean access$200(AudioThread r0) {
            return r0.mPaused;
        }

        public void notifyOfNewBufferInQueue() {
            Object r0 = this.sync;
            monitor-enter(r0);
            this.sync.notify();     // Catch: Throwable -> L7
            monitor-exit(r0);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
        L3:
            if (isInterrupted() == true) goto L24;
            monitor-enter(this);     // Catch: InterruptedException -> L23
        L27:
            if (this.mPaused == false) goto L8;
            c.l(AudioPlayback.access$300(), "audio thread wait for paused");     // Catch: Throwable -> L20
            wait();     // Catch: Throwable -> L20
            goto L27
        L8:
            monitor-exit(this);     // Catch: Throwable -> L20
            Object r0 = this.sync;     // Catch: InterruptedException -> L23
            monitor-enter(r0);     // Catch: InterruptedException -> L23
        L25:
            BufferQueue.Item r1 = AudioPlayback.access$400(this.this$0).take();     // Catch: Throwable -> L17
            if (r1 != null) goto L14;
            this.sync.wait();     // Catch: Throwable -> L17
            goto L25
        L14:
            monitor-exit(r0);     // Catch: Throwable -> L17
            AudioPlayback.access$500(this.this$0, r1.buffer, r1.presentationTimeUs);     // Catch: InterruptedException -> L23
            AudioPlayback.access$400(this.this$0).put(r1);     // Catch: InterruptedException -> L23
            goto L3
        L17:
            th = move-exception;
            throw th;     // Catch: InterruptedException -> L23
        L20:
            th = move-exception;
            throw th;     // Catch: InterruptedException -> L23
        L23:
            interrupt();
            goto L3
        }

        void setPaused(boolean r4) {
            c.l(AudioPlayback.access$300(), "setPaused:" + r4);
            this.mPaused = r4;
            monitor-enter(this);
            c.l(AudioPlayback.access$300(), "audio thread notify for paused");     // Catch: Throwable -> L7
            notify();     // Catch: Throwable -> L7
            monitor-exit(this);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    private static class BufferQueue {
        private Queue<Item> bufferQueue;
        private int bufferSize;
        private List<Item> emptyBuffers;
        private int mQueuedDataSize;

        private static class Item {
            ByteBuffer buffer;
            long presentationTimeUs;

            Item(int r1) {
                this.buffer = ByteBuffer.allocate(r1);
            }
        }

        BufferQueue() {
            this.bufferQueue = new LinkedList();
            this.emptyBuffers = new ArrayList();
        }

        static /* synthetic */ Queue access$000(BufferQueue r0) {
            return r0.bufferQueue;
        }

        static /* synthetic */ int access$100(BufferQueue r0) {
            return r0.mQueuedDataSize;
        }

        synchronized void flush() {
            monitor-enter(this);
        L12:
            Item r0 = this.bufferQueue.poll();     // Catch: Throwable -> L9
            if (r0 == null) goto L6;
            put(r0);     // Catch: Throwable -> L9
            goto L12
        L6:
            this.mQueuedDataSize = 0;     // Catch: Throwable -> L9
            monitor-exit(this);
            return;
        L9:
            th = move-exception;
            throw th;
        }

        synchronized void put(Item r3) {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (r3.buffer.capacity() == this.bufferSize) goto L7;
            monitor-exit(this);
            return;
        L7:
            r3.buffer.rewind();     // Catch: Throwable -> L10
            this.emptyBuffers.add(r3);     // Catch: Throwable -> L10
            monitor-exit(this);
        }

        synchronized void put(ByteBuffer r4, long r5) {
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L4:
            if (r4.remaining() <= this.bufferSize) goto L7;
            this.emptyBuffers.clear();     // Catch: Throwable -> L13
            this.bufferSize = r4.remaining();     // Catch: Throwable -> L13
        L7:
            if (this.emptyBuffers.isEmpty() == true) goto L9;
            Item r0 = this.emptyBuffers.remove(0);     // Catch: Throwable -> L13
        L10:
            r0.buffer.limit(r4.remaining());     // Catch: Throwable -> L13
            r0.buffer.mark();     // Catch: Throwable -> L13
            r0.buffer.put(r4);     // Catch: Throwable -> L13
            r0.buffer.reset();     // Catch: Throwable -> L13
            r0.presentationTimeUs = r5;     // Catch: Throwable -> L13
            this.bufferQueue.add(r0);     // Catch: Throwable -> L13
            this.mQueuedDataSize += r0.buffer.remaining();     // Catch: Throwable -> L13
            monitor-exit(this);
            return;
        L9:
            r0 = new Item(r4.remaining());     // Catch: Throwable -> L13
            goto L10
        }

        synchronized void put(byte[] r4, int r5) {
            monitor-enter(this);
        L13:
            th = move-exception;
            throw th;
        L4:
            if (r5 <= this.bufferSize) goto L7;
            this.emptyBuffers.clear();     // Catch: Throwable -> L13
            this.bufferSize = r5;     // Catch: Throwable -> L13
        L7:
            if (this.emptyBuffers.isEmpty() == true) goto L9;
            Item r0 = this.emptyBuffers.remove(0);     // Catch: Throwable -> L13
        L10:
            r0.buffer.limit(r5);     // Catch: Throwable -> L13
            r0.buffer.mark();     // Catch: Throwable -> L13
            r0.buffer.put(r4, 0, r5);     // Catch: Throwable -> L13
            r0.buffer.reset();     // Catch: Throwable -> L13
            r0.presentationTimeUs = 0;     // Catch: Throwable -> L13
            this.bufferQueue.add(r0);     // Catch: Throwable -> L13
            this.mQueuedDataSize += r0.buffer.remaining();     // Catch: Throwable -> L13
            monitor-exit(this);
            return;
        L9:
            r0 = new Item(r5);     // Catch: Throwable -> L13
            goto L10
        }

        synchronized Item take() {
            monitor-enter(this);
            Item r0 = this.bufferQueue.poll();     // Catch: Throwable -> L8
            if (r0 == null) goto L6;
            this.mQueuedDataSize -= r0.buffer.remaining();     // Catch: Throwable -> L8
        L6:
            monitor-exit(this);
            return r0;
        L8:
            th = move-exception;
            throw th;
        }
    }

    static {
    }

    AudioPlayback() {
        this.mVolumeLeft = 1.0f;
        this.mVolumeRight = 1.0f;
        this.mSpeed = 1.0f;
        this.mFrameChunkSize = Segment.SIZE;
        this.mBufferQueue = new BufferQueue();
        this.mAudioSessionId = 0;
        this.mAudioStreamType = 3;
    }

    static /* synthetic */ String access$300() {
        return TAG;
    }

    static /* synthetic */ BufferQueue access$400(AudioPlayback r0) {
        return r0.mBufferQueue;
    }

    static /* synthetic */ void access$500(AudioPlayback r0, ByteBuffer r1, long r2) {
        r0.writeToPlaybackBuffer(r1, r2);
    }

    private boolean checkIfReinitializationRequired(MediaFormat r3) {
        if (this.mAudioFormat.getInteger("channel-count") == r3.getInteger("channel-count")) goto L5;
    L10:
        return true;
    L5:
        if (this.mAudioFormat.getInteger("sample-rate") != r3.getInteger("sample-rate")) goto L10;
        if (this.mAudioFormat.getString("mime").equals(r3.getString("mime")) == false) goto L10;
        return false;
    }

    private long getPlaybackheadPositionUs() {
        AudioTrack r0 = this.mAudioTrack;
        if (r0 != null) goto L6;
        return 0;
    L6:
        long r1 = ((long) r0.getPlaybackHeadPosition()) & 4294967295L;
        if (this.mLastAudioTrackPlaybackHeadPosition != PTS_NOT_SET) goto L9;
        this.mLastAudioTrackPlaybackHeadPosition = r1;
        this.mCustomPlaybackHeadPosition = r1;
        this.mLastPlaybackHeadPositionUs = r1;
    L9:
        long r2 = (long) (this.mCustomPlaybackHeadPosition + ((r1 - this.mLastAudioTrackPlaybackHeadPosition) * ((double) this.mSpeed)));
        this.mLastAudioTrackPlaybackHeadPosition = r1;
        this.mCustomPlaybackHeadPosition = r2;
        return (long) ((r2 / ((double) this.mSampleRate)) * 1000000.0d);
    }

    private void stopAndRelease(boolean r2) {
        if (r2 == false) goto L7;
        if (this.mAudioThread == null) goto L7;
        c.v(TAG, "stopAndRelease interrupt audio thread!!!");
        this.mAudioThread.interrupt();
        BufferQueue.access$000(this.mBufferQueue).clear();
    L7:
        if (this.mAudioTrack != null) goto L9;
    L12:
        AudioPlaybackRateProcessor r3 = this.mAudioPlaybackRateProcessor;
        if (r3 == null) goto L15;
        r3.j();
        this.mAudioPlaybackRateProcessor = null;
    L15:
        this.mAudioTrack = null;
        return;
    L9:
        if (isInitialized() == false) goto L11;
        this.mAudioTrack.stop();
    L11:
        this.mAudioTrack.release();
        goto L12
    }

    private void writeToPlaybackBuffer(ByteBuffer r4, long r5) {
        int r0 = r4.remaining();
        byte[] r1 = this.mTransferBuffer;
        if (r1 != null) goto L5;
    L6:
        this.mTransferBuffer = new byte[r0];
    L7:
        r4.get(this.mTransferBuffer, 0, r0);
        this.mLastPresentationTimeUs = r5;
        AudioTrack r6 = this.mAudioTrack;
        if (r6 == null) goto L11;
        r6.write(this.mTransferBuffer, 0, r0);
        return;
    L11:
        return;
    L5:
        if (r1.length >= r0) goto L7;
        goto L6
    }

    public void flush() {
        if (isInitialized() == false) goto L24;
        boolean r0 = isPlaying();
        AudioTrack r1 = this.mAudioTrack;
        if (r1 == null) goto L9;
        if (r0 == false) goto L8;
        r1.pause();
    L8:
        this.mAudioTrack.flush();
    L9:
        c.l(TAG, "flush playbackHeadPositionUs: " + getCurrentPresentationTimeUs() + ",bufferQueue size:" + BufferQueue.access$000(this.mBufferQueue).size());
        this.mBufferQueue.flush();
        AudioPlaybackRateProcessor r2 = this.mAudioPlaybackRateProcessor;
        if (r2 == null) goto L12;
        r2.a();
    L12:
        monitor-enter(this);
        long r3 = PTS_NOT_SET;     // Catch: Throwable -> L20
        this.mPresentationTimeOffsetUs = r3;     // Catch: Throwable -> L20
        this.mLastPlaybackHeadPositionUs = 0;     // Catch: Throwable -> L20
        this.mLastAudioTrackPlaybackHeadPosition = r3;     // Catch: Throwable -> L20
        monitor-exit(this);     // Catch: Throwable -> L20
        if (r0 == false) goto L27;
        AudioTrack r4 = this.mAudioTrack;
        if (r4 == null) goto L28;
        r4.play();
        return;
    L28:
        return;
    L27:
        return;
    L20:
        th = move-exception;
        throw th;
    L24:
        throw new IllegalStateException();
    }

    public int getAudioSessionId() {
        return this.mAudioSessionId;
    }

    public int getAudioStreamType() {
        return this.mAudioStreamType;
    }

    public long getCurrentPresentationTimeUs() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.mPresentationTimeOffsetUs != PTS_NOT_SET) goto L8;
        long r0 = this.mLastPresentationTimeUs;     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return r0;
    L8:
        long r1 = getPlaybackheadPositionUs();     // Catch: Throwable -> L14
        if (r1 >= this.mLastPlaybackHeadPositionUs) goto L11;
        c.l(TAG, "playback head has wrapped " + r1 + " >> " + this.mLastAudioTrackPlaybackHeadPosition + " >> " + this.mLastPlaybackHeadPositionUs + " >> " + this.mPresentationTimeOffsetUs);     // Catch: Throwable -> L14
        this.mPresentationTimeOffsetUs = this.mPresentationTimeOffsetUs + ((long) (((-1.0d) / ((double) this.mSampleRate)) * 1000000.0d));     // Catch: Throwable -> L14
    L11:
        this.mLastPlaybackHeadPositionUs = r1;     // Catch: Throwable -> L14
        long r2 = this.mPresentationTimeOffsetUs + r1;     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
        return r2;
    }

    public long getLastPresentationTimeUs() {
        return this.mLastPresentationTimeUs;
    }

    public long getPlaybackBufferTimeUs() {
        return (long) ((((double) (this.mPlaybackBufferSize / this.mFrameSize)) / ((double) this.mSampleRate)) * 1000000.0d);
    }

    public float getPlaybackRate() {
        if (this.mAudioPlaybackRateProcessor != null) goto L7;
        return -1.0f;
    L7:
        return this.mSpeed;
    }

    public long getQueueBufferTimeUs() {
        return (long) ((((double) (BufferQueue.access$100(this.mBufferQueue) / this.mFrameSize)) / ((double) this.mSampleRate)) * 1000000.0d);
    }

    public void init(MediaFormat r13) {
        c.l(TAG, "init");
        if (isInitialized() == true) goto L5;
        AudioThread r0 = new AudioThread(this);
        this.mAudioThread = r0;
        r0.setPaused(true);
        f.h(this.mAudioThread, "\u200bcom.ycloud.svplayer.AudioPlayback").start();
        boolean r1 = false;
    L10:
        this.mAudioFormat = r13;
        int r3 = r13.getInteger("channel-count");
        this.mFrameSize = r3 * 2;
        this.mSampleRate = r13.getInteger("sample-rate");
        this.mChannelCount = r3;
        AudioPlaybackRateProcessor r14 = this.mAudioPlaybackRateProcessor;
        if (r14 == null) goto L14;
        r14.j();
        this.mAudioPlaybackRateProcessor.c(this.mSampleRate, this.mChannelCount, false);
    L14:
        if (r3 != 1) goto L16;
        int r7 = 4;
    L28:
        this.mPlaybackBufferSize = this.mFrameChunkSize * r3;
        AudioTrack r15 = new AudioTrack(this.mAudioStreamType, this.mSampleRate, r7, 2, this.mPlaybackBufferSize, 1, this.mAudioSessionId);
        this.mAudioTrack = r15;
        if (r15.getState() != 1) goto L34;
        this.mAudioSessionId = this.mAudioTrack.getAudioSessionId();
        this.mAudioStreamType = this.mAudioTrack.getStreamType();
        setStereoVolume(this.mVolumeLeft, this.mVolumeRight);
        long r2 = PTS_NOT_SET;
        this.mPresentationTimeOffsetUs = r2;
        this.mLastPlaybackHeadPositionUs = 0;
        this.mLastAudioTrackPlaybackHeadPosition = r2;
        if (r1 == false) goto L36;
        play();
        return;
    L36:
        return;
    L34:
        stopAndRelease();
        throw new IllegalStateException("audio track init failed");
    L16:
        if (r3 == 2) goto L26;
        if (r3 != 4) goto L19;
        r7 = MaxErrorCodes.NO_FILL;
        goto L28
    L19:
        if (r3 != 6) goto L21;
        r7 = 252;
        goto L28
    L21:
        if (r3 == 8) goto L23;
        r7 = 1;
        goto L28
    L23:
        r7 = 1020;
        goto L28
    L26:
        r7 = 12;
        goto L28
    L5:
        if (checkIfReinitializationRequired(r13) == true) goto L8;
        this.mAudioFormat = r13;
        return;
    L8:
        r1 = isPlaying();
        pause();
        stopAndRelease(false);
        goto L10
    }

    public boolean isInitialized() {
        AudioTrack r0 = this.mAudioTrack;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getState() != 1) goto L7;
        return true;
    }

    public boolean isPlaying() {
        AudioTrack r0 = this.mAudioTrack;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.getPlayState() != 3) goto L9;
        return true;
    L9:
        return false;
    }

    public void pause() {
        pause(true);
    }

    public void pause(boolean r4) {
        c.l(TAG, "pause(" + r4 + ")");
        if (isInitialized() == false) goto L11;
        this.mAudioThread.setPaused(true);
        AudioTrack r0 = this.mAudioTrack;
        if (r0 == null) goto L7;
        r0.pause();
    L7:
        if (r4 == false) goto L12;
        flush();
        return;
    L12:
        return;
    L11:
        throw new IllegalStateException();
    }

    public void play() {
        if (isInitialized() == false) goto L10;
        AudioTrack r0 = this.mAudioTrack;
        if (r0 == null) goto L7;
        r0.play();
    L7:
        this.mAudioThread.setPaused(false);
        return;
    L10:
        throw new IllegalStateException();
    }

    public void seek(long r1) {
        this.mLastPresentationTimeUs = r1;
    }

    public void setAudioSessionId(int r2) {
        if (isInitialized() == true) goto L7;
        this.mAudioSessionId = r2;
        return;
    L7:
        throw new IllegalStateException("cannot set session id on an initialized audio track");
    }

    public void setAudioStreamType(int r1) {
        this.mAudioStreamType = r1;
    }

    public void setPlaybackSpeed(float r5) {
        if (this.mAudioPlaybackRateProcessor != null) goto L5;
        AudioPlaybackRateProcessor r0 = new AudioPlaybackRateProcessor();
        this.mAudioPlaybackRateProcessor = r0;
        r0.c(this.mSampleRate, this.mChannelCount, false);
    L5:
        this.mAudioPlaybackRateProcessor.i(r5);
        this.mSpeed = r5;
        c.l(TAG, " setPlaybackSpeed " + r5);
    }

    public void setStereoVolume(float r2, float r3) {
        this.mVolumeLeft = r2;
        this.mVolumeRight = r3;
        AudioTrack r0 = this.mAudioTrack;
        if (r0 == null) goto L6;
        r0.setStereoVolume(r2, r3);
        return;
    }

    public void setVolume(float r1) {
        setStereoVolume(r1, r1);
    }

    public void stop() {
        if (this.mAudioTrack != null) goto L5;
        return;
    L5:
        if (isInitialized() == true) goto L7;
        return;
    L7:
        if (BufferQueue.access$000(this.mBufferQueue).size() <= 0) goto L14;
        if (AudioThread.access$200(this.mAudioThread) == true) goto L14;
        c.e(TAG, "stop sleep 100, bufferQueue size:" + BufferQueue.access$000(this.mBufferQueue).size());     // Catch: InterruptedException -> L12
        Thread.sleep(100);     // Catch: InterruptedException -> L12
    L12:
        e = move-exception;
        e.printStackTrace();
    L14:
        this.mAudioTrack.stop();
        monitor-enter(this);
        c.l(TAG, "playbackHeadPositionUs after stop: " + getPlaybackheadPositionUs());     // Catch: Throwable -> L19
        long r0 = PTS_NOT_SET;     // Catch: Throwable -> L19
        this.mPresentationTimeOffsetUs = r0;     // Catch: Throwable -> L19
        this.mLastPlaybackHeadPositionUs = 0;     // Catch: Throwable -> L19
        this.mLastAudioTrackPlaybackHeadPosition = r0;     // Catch: Throwable -> L19
        monitor-exit(this);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }

    public void stopAndRelease() {
        stopAndRelease(true);
    }

    public void write(ByteBuffer r7, long r8) {
        int r0 = r7.remaining();
        if (this.mFrameChunkSize >= r0) goto L5;
        c.l(TAG, "incoming frame chunk size increased to " + r0);
        this.mFrameChunkSize = r0;
        init(this.mAudioFormat);
    L5:
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L7:
        if (this.mPresentationTimeOffsetUs != PTS_NOT_SET) goto L11;
        this.mPresentationTimeOffsetUs = r8;     // Catch: Throwable -> L25
        this.mLastPlaybackHeadPositionUs = 0;     // Catch: Throwable -> L25
        long r1 = getPlaybackheadPositionUs();     // Catch: Throwable -> L25
        if (r1 <= 0) goto L11;
        this.mPresentationTimeOffsetUs -= r1;     // Catch: Throwable -> L25
        c.l(TAG, "playback head not reset");     // Catch: Throwable -> L25
    L11:
        monitor-exit(this);     // Catch: Throwable -> L25
        if (this.mAudioPlaybackRateProcessor == null) goto L23;
        byte[] r9 = this.mSoundtouchBuffer;
        if (r9 != null) goto L17;
    L18:
        this.mSoundtouchBuffer = new byte[r0];
    L19:
        r7.get(this.mSoundtouchBuffer, 0, r0);
        this.mAudioPlaybackRateProcessor.h(this.mSoundtouchBuffer, r0);
    L20:
        int r10 = this.mAudioPlaybackRateProcessor.g(this.mSoundtouchBuffer, 0, r0);
        if (r10 <= 0) goto L31;
        this.mBufferQueue.put(this.mSoundtouchBuffer, r10);
        this.mAudioThread.notifyOfNewBufferInQueue();
        goto L20
    L31:
        return;
    L17:
        if (r0 <= r9.length) goto L19;
    L23:
        this.mBufferQueue.put(r7, r7.limit());
        c.b(TAG, "buffer queue size " + BufferQueue.access$000(this.mBufferQueue).size() + " data " + BufferQueue.access$100(this.mBufferQueue) + " time " + getQueueBufferTimeUs());
        this.mAudioThread.notifyOfNewBufferInQueue();
    }
}
