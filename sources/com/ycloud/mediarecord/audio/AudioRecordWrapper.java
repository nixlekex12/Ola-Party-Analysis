package com.ycloud.mediarecord.audio;

import android.media.AudioRecord;
import android.os.Process;
import com.ycloud.api.videorecord.a;
import com.ycloud.api.videorecord.j;
import com.ycloud.audio.g;
import com.ycloud.toolbox.log.c;
import com.yy.base.taskexecutor.hook.f;
import java.util.concurrent.atomic.AtomicBoolean;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class AudioRecordWrapper {
    private static int SAMPLE_RATE = 0;
    private static final String TAG = "AudioRecordWrapper";
    public static final int US_PER_FRAME = 0;
    private static int mChannels;
    private AudioCaptureThread mAudioCaptureThread;
    private IPcmFrameListener mAudioDataListener;
    private AudioRecord mAudioRecord;
    private a mAudioRecordListener;
    private int mAvgAmplitude;
    private Object mCaptureReady;
    private int mFrameSize;
    private j mInfoErrorListener;
    AtomicBoolean mIsCapturing;
    private int mMaxAmplitude;
    private int mReadCnt;
    private Object mStopReady;
    private int mVolDetectFreq;

    /* JADX INFO: renamed from: com.ycloud.mediarecord.audio.AudioRecordWrapper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private class AudioCaptureThread extends Thread {
        final /* synthetic */ AudioRecordWrapper this$0;

        private AudioCaptureThread(AudioRecordWrapper r1) {
            this.this$0 = r1;
            super("\u200bcom.ycloud.mediarecord.audio.AudioRecordWrapper$AudioCaptureThread");
        }

        /* synthetic */ AudioCaptureThread(AudioRecordWrapper r1, AnonymousClass1 r2) {
            this(r1);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            c.l(AudioRecordWrapper.access$000(), "[audio] AudioCaptureThread begin");
            Process.setThreadPriority(-19);
            Thread.currentThread().setName(f.f("ymrsdk_AudioRecordWrapper", "\u200bcom.ycloud.mediarecord.audio.AudioRecordWrapper$AudioCaptureThread"));
            if (this.this$0.createAudioRecord() == true) goto L70;
            Object r0 = AudioRecordWrapper.access$300(this.this$0);
            monitor-enter(r0);
            AudioRecordWrapper.access$300(this.this$0).notify();     // Catch: Throwable -> L56
            monitor-exit(r0);     // Catch: Throwable -> L56
            c.e(AudioRecordWrapper.access$000(), "[audio] create AudioRecord fail");
        L47:
            Object r1 = AudioRecordWrapper.access$600(this.this$0);
            monitor-enter(r1);
            AudioRecordWrapper.access$600(this.this$0).notify();     // Catch: Throwable -> L53
            monitor-exit(r1);     // Catch: Throwable -> L53
            c.l(AudioRecordWrapper.access$000(), "[audio] AudioCaptureThread end");
            return;
        L53:
            th = move-exception;
            throw th;
        L56:
            th = move-exception;
            throw th;
        L70:
            int r2 = AudioRecordWrapper.access$100() * 2048;     // Catch: Throwable -> L26 Exception -> L28
            byte[] r3 = new byte[r2];     // Catch: Throwable -> L26 Exception -> L28
            c.l(AudioRecordWrapper.access$000(), "AudioRecord startRecording");     // Catch: Throwable -> L26 Exception -> L28
            AudioRecordWrapper.access$200(this.this$0).startRecording();     // Catch: Throwable -> L26 Exception -> L28
            Object r4 = AudioRecordWrapper.access$300(this.this$0);     // Catch: Throwable -> L26 Exception -> L28
            monitor-enter(r4);     // Catch: Throwable -> L26 Exception -> L28
            AudioRecordWrapper.access$300(this.this$0).notify();     // Catch: Throwable -> L23
            monitor-exit(r4);     // Catch: Throwable -> L23
        L9:
            int r5 = 0;
        L11:
            if (this.this$0.mIsCapturing.get() == false) goto L17;
            int r6 = AudioRecordWrapper.access$200(this.this$0).read(r3, r5, r2 - r5);     // Catch: Throwable -> L26 Exception -> L28
            if (r6 <= 0) goto L11;
            r5 = r5 + r6;     // Catch: Throwable -> L26 Exception -> L28
            if (r5 != r2) goto L11;
            AudioRecordWrapper.access$400(this.this$0, r3, r2);     // Catch: Throwable -> L26 Exception -> L28
            AudioRecordWrapper.access$500(this.this$0).onGetPcmFrame(r3, r2);     // Catch: Throwable -> L26 Exception -> L28
            goto L9
        L17:
            c.l(AudioRecordWrapper.access$000(), "[audio] AudioRecord stop");     // Catch: Throwable -> L26 Exception -> L28
            AudioRecordWrapper.access$200(this.this$0).stop();     // Catch: Throwable -> L26 Exception -> L28
            c.l(AudioRecordWrapper.access$000(), "[audio] AudioRecord release");
            AudioRecordWrapper.access$200(this.this$0).release();     // Catch: Exception -> L21
        L21:
            e = e;
            String r7 = AudioRecordWrapper.access$000();
            StringBuilder r8 = new StringBuilder();
        L35:
            r8.append("[audio] releaseAudioRecord error: ");
            r8.append(e.getMessage());
            c.e(r7, r8.toString());
            e.printStackTrace();
        L23:
            th = move-exception;
            throw th;     // Catch: Throwable -> L26 Exception -> L28
        L28:
            e = move-exception;
            c.e(AudioRecordWrapper.access$000(), "[audio] AudioRecord exception: " + e.getMessage());     // Catch: Throwable -> L26
            e.printStackTrace();     // Catch: Throwable -> L26
            c.l(AudioRecordWrapper.access$000(), "[audio] AudioRecord release");
            AudioRecordWrapper.access$200(this.this$0).release();     // Catch: Exception -> L33
        L33:
            e = e;
            r7 = AudioRecordWrapper.access$000();
            r8 = new StringBuilder();
        L26:
            th = move-exception;
            c.l(AudioRecordWrapper.access$000(), "[audio] AudioRecord release");
            AudioRecordWrapper.access$200(this.this$0).release();     // Catch: Exception -> L39
        L41:
            throw th;
        L39:
            e = move-exception;
            c.e(AudioRecordWrapper.access$000(), "[audio] releaseAudioRecord error: " + e.getMessage());
            e.printStackTrace();
            goto L41
        }
    }

    static {
        SAMPLE_RATE = AudioRecordConstant.SAMPLE_RATE;
        mChannels = AudioRecordConstant.CHANNELS;
        US_PER_FRAME = (int) (1024000000 / ((long) SAMPLE_RATE));
    }

    public AudioRecordWrapper() {
        this.mVolDetectFreq = 5;
        this.mStopReady = new Object();
        this.mCaptureReady = new Object();
        this.mAvgAmplitude = 0;
        this.mMaxAmplitude = 0;
        this.mIsCapturing = new AtomicBoolean(false);
        this.mAudioCaptureThread = null;
    }

    static /* synthetic */ String access$000() {
        return TAG;
    }

    static /* synthetic */ int access$100() {
        return mChannels;
    }

    static /* synthetic */ AudioRecord access$200(AudioRecordWrapper r0) {
        return r0.mAudioRecord;
    }

    static /* synthetic */ Object access$300(AudioRecordWrapper r0) {
        return r0.mCaptureReady;
    }

    static /* synthetic */ void access$400(AudioRecordWrapper r0, byte[] r1, int r2) {
        r0.detectVolume(r1, r2);
    }

    static /* synthetic */ IPcmFrameListener access$500(AudioRecordWrapper r0) {
        return r0.mAudioDataListener;
    }

    static /* synthetic */ Object access$600(AudioRecordWrapper r0) {
        return r0.mStopReady;
    }

    private void detectVolume(byte[] r7, int r8) {
        if (this.mAudioRecordListener == null) goto L20;
        int r0 = this.mReadCnt + 1;
        this.mReadCnt = r0;
        if (r0 < this.mVolDetectFreq) goto L21;
        int r1 = 0;
        this.mReadCnt = 0;
        int r2 = r8 / 2;
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L7:
        if (r3 >= r2) goto L13;
        int r6 = Math.abs(g.a(r7, r3 * 2));
        r4 = r4 + r6;
        if (r5 > r6) goto L12;
        r5 = r6;
    L12:
        r3 = r3 + 1;
        goto L7
    L13:
        if (r8 <= 0) goto L15;
        r1 = (r4 * 2) / r8;
    L15:
        this.mAvgAmplitude = r1;
        this.mMaxAmplitude = r5;
        this.mAudioRecordListener.a(r1, r5);
        return;
    L21:
        return;
    }

    public static int getChannels() {
        return mChannels;
    }

    public static int getSampleRate() {
        return SAMPLE_RATE;
    }

    public boolean createAudioRecord() {
        String r0 = TAG;
        c.l(r0, "[audio] createAudioRecord begin");
        int r1 = AudioRecord.getMinBufferSize(SAMPLE_RATE, 16, 2);
        if ((-2) != r1) goto L8;
        c.e(r0, "[audio] createAudioRecord AUDIO_ERROR_GET_MIN_BUFFER_SIZE_NOT_SUPPORT");
        j r2 = this.mInfoErrorListener;
        if (r2 == null) goto L7;
        r2.onVideoRecordError(1, null);
    L7:
        return false;
    L8:
        int r7 = (mChannels * Segment.SHARE_MINIMUM) * 2;
        this.mFrameSize = r7;
        int r8 = r7 * 25;
        if (r7 < r1) goto L11;
        r1 = r7 * 2;
    L11:
        if (r8 >= r1) goto L13;
        r8 = (((r1 / r7) + 1) * r7) * 2;
    L13:
        c.l(r0, "[audio] mSampleRate: " + SAMPLE_RATE + " minBufferSize: " + r1 + " mFrameSize[" + this.mFrameSize + "] buffer_size[" + r8 + "]");
        AudioRecord r3 = AudioRecorderCreator.create(SAMPLE_RATE, 16, r8);
        this.mAudioRecord = r3;
        if (r3 != null) goto L19;
        c.e(r0, "[audio] createAudioRecord AUDIO_ERROR_CREATE_FAILED");
        j r4 = this.mInfoErrorListener;
        if (r4 == null) goto L18;
        r4.onVideoRecordError(2, null);
    L18:
        return false;
    L19:
        c.l(r0, "createAudioRecord success");
        return true;
    }

    public int getAvgAmplitude() {
        return this.mAvgAmplitude;
    }

    public int getMaxAmplitude() {
        return this.mMaxAmplitude;
    }

    public void release() {
        if (this.mAudioCaptureThread == null) goto L5;
        this.mAudioCaptureThread = null;
    L5:
        c.l(TAG, "AudioRecordWrapper request release");
    }

    public void setAudioDataListener(IPcmFrameListener r1) {
        this.mAudioDataListener = r1;
    }

    public void setAudioInfoErrorListerner(j r1) {
        this.mInfoErrorListener = r1;
    }

    public void setAudioRecordListener(a r1) {
        this.mAudioRecordListener = r1;
    }

    public synchronized void startAudioCapture() {
        monitor-enter(this);
        this.mAvgAmplitude = 0;     // Catch: Throwable -> L28
        this.mMaxAmplitude = 0;     // Catch: Throwable -> L28
        Object r0 = this.mStopReady;     // Catch: Throwable -> L28
        monitor-enter(r0);     // Catch: Throwable -> L28
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L28
    L7:
        if (this.mIsCapturing.get() == true) goto L22;
        this.mIsCapturing.set(true);     // Catch: Throwable -> L25
        if (this.mAudioCaptureThread != null) goto L22;
        AudioCaptureThread r1 = new AudioCaptureThread(this, null);     // Catch: Throwable -> L25
        this.mAudioCaptureThread = r1;     // Catch: Throwable -> L25
        f.h(r1, "\u200bcom.ycloud.mediarecord.audio.AudioRecordWrapper").start();     // Catch: Throwable -> L25
        Object r2 = this.mCaptureReady;     // Catch: Throwable -> L25
        monitor-enter(r2);     // Catch: Throwable -> L25
        this.mCaptureReady.wait(3000);     // Catch: Throwable -> L14 InterruptedException -> L16
    L18:
        monitor-exit(r2);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L25
    L16:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L14
    L22:
        monitor-exit(r0);     // Catch: Throwable -> L25
        monitor-exit(this);
        return;
    L28:
        th = move-exception;
        throw th;
    }

    public synchronized void stopAudioCapture() {
        monitor-enter(this);
        c.l(TAG, "AudioRecordWrapper request stopRecord!!");     // Catch: Throwable -> L19
        this.mAvgAmplitude = 0;     // Catch: Throwable -> L19
        this.mMaxAmplitude = 0;     // Catch: Throwable -> L19
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L19
        Object r3 = this.mStopReady;     // Catch: Throwable -> L19
        monitor-enter(r3);     // Catch: Throwable -> L19
    L16:
        th = move-exception;
        throw th;     // Catch: Throwable -> L19
    L6:
        if (this.mIsCapturing.get() == false) goto L13;
        this.mIsCapturing.set(false);     // Catch: Throwable -> L16
        this.mStopReady.wait(3000);     // Catch: InterruptedException -> L10 Throwable -> L16
    L12:
        c.l(TAG, "stopAudioCapture time:" + (System.currentTimeMillis() - r1));     // Catch: Throwable -> L16
        goto L13
    L10:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L16
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L19:
        th = move-exception;
        throw th;
    }
}
