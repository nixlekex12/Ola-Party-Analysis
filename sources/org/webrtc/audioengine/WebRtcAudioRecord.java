package org.webrtc.audioengine;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioPlaybackCaptureConfiguration$Builder;
import android.media.AudioRecord;
import android.media.AudioRecord$Builder;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.projection.MediaProjection;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.yy.base.taskexecutor.hook.f;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.twebrtc.audio.j;
import org.twebrtc.audio.k;
import org.twebrtc.audio.l;

/* JADX INFO: loaded from: classes12.dex */
class WebRtcAudioRecord {
    private final ActivityManager activityManager;
    private AcousticEchoCanceler aec;
    private final AudioManager audioManager;
    private AudioRecord audioRecord;
    private AudioRecordThread audioThread;
    private ByteBuffer byteBuffer;
    private int bytesPerBuffer;
    private int channelCount;
    private final Context context;
    private int framesPerBuffer;
    private boolean isRecordBackgroundSoundOn;
    private MediaProjection mediaProjection;
    private final long nativeAudioRecord;
    private int sampleRate;
    private final Set<Long> threadIds;
    private boolean useBuiltInAEC;

    private class AudioRecordThread extends Thread {
        private volatile boolean keepAlive;
        final /* synthetic */ WebRtcAudioRecord this$0;

        public AudioRecordThread(WebRtcAudioRecord r1, String r2) {
            this.this$0 = r1;
            super(f.f(r2, "\u200borg.webrtc.audioengine.WebRtcAudioRecord$AudioRecordThread"));
            this.keepAlive = true;
        }

        public void joinThread() {
            this.keepAlive = false;
        L4:
            if (isAlive() == false) goto L8;
            join();     // Catch: InterruptedException -> L7
            goto L4
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            WebRtcAudioRecord.access$100(this.this$0, "AudioRecordThread" + WebRtcAudioRecord.access$000());
            WebRtcAudioRecord r0 = this.this$0;
            if (WebRtcAudioRecord.access$300(r0, WebRtcAudioRecord.access$200(r0), "android.permission.RECORD_AUDIO") == true) goto L49;
            WebRtcAudioRecord r1 = this.this$0;
            WebRtcAudioRecord.access$500(r1, -1, WebRtcAudioRecord.access$400(r1));
            WebRtcAudioRecord.access$100(this.this$0, "AudioRecordThread has no rec permission");
            return;
        L49:
            WebRtcAudioRecord.access$600(this.this$0).startRecording();     // Catch: Exception -> L46
            if (WebRtcAudioRecord.access$600(this.this$0).getRecordingState() != 3) goto L9;
            boolean r2 = true;
        L10:
            if (r2 == true) goto L22;
            WebRtcAudioRecord.access$700(this.this$0, "AudioRecord.startRecording first failed: " + WebRtcAudioRecord.access$600(this.this$0).getRecordingState());     // Catch: Exception -> L46
            WebRtcAudioRecord.access$600(this.this$0).stop();     // Catch: Exception -> L46
            WebRtcAudioRecord.access$600(this.this$0).startRecording();     // Catch: Exception -> L46
            if (WebRtcAudioRecord.access$600(this.this$0).getRecordingState() != 3) goto L14;
            r2 = true;
        L15:
            if (r2 == true) goto L22;
            WebRtcAudioRecord.access$700(this.this$0, "AudioRecord.startRecording second failed: " + WebRtcAudioRecord.access$600(this.this$0).getRecordingState());     // Catch: Exception -> L46
            WebRtcAudioRecord.access$600(this.this$0).stop();     // Catch: Exception -> L46
            WebRtcAudioRecord.access$600(this.this$0).startRecording();     // Catch: Exception -> L46
            if (WebRtcAudioRecord.access$600(this.this$0).getRecordingState() != 3) goto L19;
            r2 = true;
        L20:
            if (r2 == true) goto L22;
            WebRtcAudioRecord.access$700(this.this$0, "AudioRecord.startRecording third failed: " + WebRtcAudioRecord.access$600(this.this$0).getRecordingState());     // Catch: Exception -> L46
            WebRtcAudioRecord r5 = this.this$0;     // Catch: Exception -> L46
            WebRtcAudioRecord.access$500(r5, -2, WebRtcAudioRecord.access$400(r5));     // Catch: Exception -> L46
            WebRtcAudioRecord.access$800(this.this$0);     // Catch: Exception -> L46
            goto L22
        L19:
            r2 = false;
            goto L20
        L14:
            r2 = false;
        L22:
            if (r2 == false) goto L24;
            WebRtcAudioRecord r6 = this.this$0;
            WebRtcAudioRecord.access$500(r6, -100, WebRtcAudioRecord.access$400(r6));
        L24:
            System.nanoTime();
        L25:
            int r7 = 0;
            boolean r8 = false;
        L27:
            if (this.keepAlive == false) goto L44;
            int r9 = WebRtcAudioRecord.access$600(this.this$0).read(WebRtcAudioRecord.access$900(this.this$0), WebRtcAudioRecord.access$900(this.this$0).capacity());     // Catch: Exception -> L30
        L33:
            if (r9 == WebRtcAudioRecord.access$900(this.this$0).capacity()) goto L34;
            if (r9 != (-3)) goto L39;
            if (r2 == false) goto L39;
            WebRtcAudioRecord r3 = this.this$0;
            WebRtcAudioRecord.access$500(r3, -3, WebRtcAudioRecord.access$400(r3));
            WebRtcAudioRecord.access$800(this.this$0);
            this.keepAlive = false;
        L39:
            if (r8 == true) goto L43;
            r7 = r7 + 1;
            if (r7 <= 3) goto L43;
            WebRtcAudioRecord r10 = this.this$0;
            WebRtcAudioRecord.access$500(r10, -4, WebRtcAudioRecord.access$400(r10));
            WebRtcAudioRecord.access$800(this.this$0);
            r8 = true;
        L43:
            SystemClock.sleep(100);
            goto L27
        L34:
            WebRtcAudioRecord r11 = this.this$0;
            WebRtcAudioRecord.access$500(r11, r9, WebRtcAudioRecord.access$400(r11));
        L30:
            e = move-exception;
            WebRtcAudioRecord.access$700(this.this$0, "AudioRecord.read failed: " + e.getMessage());
            r9 = -1;
        L44:
            WebRtcAudioRecord.access$1000(this.this$0);
            return;
        L9:
            r2 = false;
        L46:
            e = move-exception;
            WebRtcAudioRecord r4 = this.this$0;
            WebRtcAudioRecord.access$500(r4, -1, WebRtcAudioRecord.access$400(r4));
            WebRtcAudioRecord.access$800(this.this$0);
            WebRtcAudioRecord.access$700(this.this$0, "AudioRecord.startRecording failed: " + e.getMessage());
        }
    }

    WebRtcAudioRecord(Context r2, long r3) {
        this.threadIds = new HashSet();
        this.mediaProjection = null;
        this.isRecordBackgroundSoundOn = false;
        this.context = r2;
        this.nativeAudioRecord = r3;
        this.audioManager = (AudioManager) r2.getSystemService("audio");
        this.activityManager = (ActivityManager) r2.getSystemService("activity");
        this.sampleRate = 0;
        this.bytesPerBuffer = 0;
        this.framesPerBuffer = 0;
    }

    static /* synthetic */ String access$000() {
        return getThreadInfo();
    }

    static /* synthetic */ void access$100(WebRtcAudioRecord r0, String r1) {
        r0.doLog(r1);
    }

    static /* synthetic */ void access$1000(WebRtcAudioRecord r0) {
        r0.removeThreadId();
    }

    static /* synthetic */ Context access$200(WebRtcAudioRecord r0) {
        return r0.context;
    }

    static /* synthetic */ boolean access$300(WebRtcAudioRecord r0, Context r1, String r2) {
        return r0.hasRecPermission(r1, r2);
    }

    static /* synthetic */ long access$400(WebRtcAudioRecord r2) {
        return r2.nativeAudioRecord;
    }

    static /* synthetic */ void access$500(WebRtcAudioRecord r0, int r1, long r2) {
        r0.nativeDataIsRecorded(r1, r2);
    }

    static /* synthetic */ AudioRecord access$600(WebRtcAudioRecord r0) {
        return r0.audioRecord;
    }

    static /* synthetic */ void access$700(WebRtcAudioRecord r0, String r1) {
        r0.doLogErr(r1);
    }

    static /* synthetic */ void access$800(WebRtcAudioRecord r0) {
        r0.printCurrentThreadName();
    }

    static /* synthetic */ ByteBuffer access$900(WebRtcAudioRecord r0) {
        return r0.byteBuffer;
    }

    private void addThreadId() {
        this.threadIds.add(Long.valueOf(Thread.currentThread().getId()));
        doLog("addThreadId threadIds: " + this.threadIds + " (#threads=" + this.threadIds.size() + ")");
    }

    private static void assertIsTrue(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new AssertionError("Expected condition to be true");
    }

    public static boolean builtInAECIsAvailable() {
        if (runningOnJellyBeanOrHigher() == true) goto L7;
        return false;
    L7:
        return AcousticEchoCanceler.isAvailable();
    }

    private void doLog(String r3) {
        AudioManagerAndroid.doLog("[AudioRecord]" + r3);
    }

    private void doLogErr(String r3) {
        AudioManagerAndroid.doLog("[AudioRecord][Error]" + r3);
    }

    private boolean enableBuiltInAEC(boolean r3) {
        doLog("EnableBuiltInAEC(" + r3 + ')');
        if (runningOnJellyBeanOrHigher() == true) goto L5;
        return false;
    L5:
        this.useBuiltInAEC = r3;
        AcousticEchoCanceler r0 = this.aec;
        if (r0 != null) goto L8;
        return true;
    L8:
        if (r0.setEnabled(r3) == 0) goto L11;
        doLogErr("AcousticEchoCanceler.setEnabled failed");
        return false;
    L11:
        doLog("AcousticEchoCanceler.getEnabled: " + this.aec.getEnabled());
        return true;
    }

    private int getNativeSampleRate() {
        if (runningOnJellyBeanMR1OrHigher() == true) goto L5;
        return 44100;
    L5:
        String r0 = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (r0 != null) goto L9;
        return 44100;
    L9:
        return Integer.parseInt(r0);
    }

    private static String getThreadInfo() {
        return "@[name=" + Thread.currentThread().getName() + ", id=" + Thread.currentThread().getId() + "]";
    }

    private boolean hasRecPermission(Context r3, String r4) {
        if (r3.checkPermission(r4, Process.myPid(), Process.myUid()) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @TargetApi(AvailableCode.HMS_IS_SPOOF)
    private int initBackgroundRecording(int r5, int r6, Object r7, int r8) {
        if (r7 == null) goto L15;
        this.mediaProjection = (MediaProjection) r7;
        AudioRecord r9 = l.a(c.a(k.a(j.a(new AudioRecord$Builder(), new AudioFormat.Builder().setEncoding(2).setSampleRate(r5).setChannelMask(r6).build()), r8), b.a(a.a(a.a(a.a(new AudioPlaybackCaptureConfiguration$Builder(this.mediaProjection), 1), 0), 14))));     // Catch: IllegalArgumentException -> L13
        this.audioRecord = r9;     // Catch: IllegalArgumentException -> L13
        if (r9.getState() == 1) goto L11;
        String r10 = "AudioRecord can not initialized";
    L9:
        doLogErr(r10);
        return -1;
    L11:
        doLog("AudioRecordJava: (BackgroundRecord)audio format: " + this.audioRecord.getAudioFormat() + ", channels: " + this.audioRecord.getChannelCount() + ", sample rate: " + this.audioRecord.getSampleRate());
        return this.framesPerBuffer;
    L13:
        e = move-exception;
        r10 = "AudioRecord parameter error, " + e.getMessage();
        goto L9
    L15:
        r10 = "AudioRecord MediaProjection is null!!!";
        goto L9
    }

    private int initRecording(int r10, int r11, boolean r12, Object r13) {
        this.isRecordBackgroundSoundOn = r12;
        if (r11 != 256) goto L5;
        this.channelCount = 2;
        int r6 = 12;
    L6:
        int r3 = r10 / 100;
        int r2 = (this.channelCount * 2) * r3;
        this.bytesPerBuffer = r2;
        this.framesPerBuffer = r3;
        ByteBuffer r4 = ByteBuffer.allocateDirect(r2);
        this.byteBuffer = r4;
        nativeCacheDirectBufferAddress(r4, this.nativeAudioRecord);
        int r1 = AudioRecord.getMinBufferSize(r10, r6, 2);
        AudioRecord r5 = this.audioRecord;     // Catch: Exception -> L11
        if (r5 == null) goto L13;
        r5.stop();     // Catch: Exception -> L11
        this.audioRecord.release();     // Catch: Exception -> L11
        this.audioRecord = null;     // Catch: Exception -> L11
    L13:
        int r8 = Math.max(this.byteBuffer.capacity(), r1 * 2);
        doLog("InitRecording, sampleRate:" + r10 + ", bufferSizeInBytes: " + r8 + ", capacity: " + this.byteBuffer.capacity() + ", minBufferSize: " + r1 + " ,audioSource: " + r11);
        if (r11 != 256) goto L16;
        r11 = 1;
    L16:
        boolean r14 = this.isRecordBackgroundSoundOn;
        if (r14 == true) goto L19;
    L21:
        if (r14 == false) goto L35;
        String r15 = "AudioRecord can not initialized : Andorid version " + Build.VERSION.SDK_INT + " low than 10, not support background capture";
    L23:
        doLogErr(r15);
        return -1;
    L35:
        this.audioRecord = new AudioRecord(r11, r10, r6, 2, r8);     // Catch: IllegalArgumentException -> L31
    L27:
        if (this.audioRecord.getState() == 1) goto L29;
        r15 = "AudioRecord can not initialized";
        goto L23
    L29:
        doLog("AudioRecordJava: audio format: " + this.audioRecord.getAudioFormat() + ", channels: " + this.audioRecord.getChannelCount() + ", sample rate: " + this.audioRecord.getSampleRate() + ", audio source: " + r11);
        return this.framesPerBuffer;
    L31:
        e = move-exception;
        r15 = "AudioRecord parameter error, " + e.getMessage();
        goto L23
    L19:
        if (Build.VERSION.SDK_INT < 29) goto L21;
        initBackgroundRecording(r10, r6, r13, r8);
    L11:
        e = move-exception;
        doLogErr("InitRecording audioRecord stop and release fail: " + e.getMessage());
        goto L13
    L5:
        this.channelCount = 1;
        r6 = 16;
        goto L6
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer r1, long r2);

    private native void nativeDataIsRecorded(int r1, long r2);

    private native long nativeGetTickCount();

    private void printCurrentThreadName() {
        List<ActivityManager.RunningAppProcessInfo> r0 = this.activityManager.getRunningAppProcesses();
        doLog("Begin Print Current Thread Name=====================================");
        Iterator<ActivityManager.RunningAppProcessInfo> r1 = r0.iterator();     // Catch: Exception -> L8
    L5:
        if (r1.hasNext() == false) goto L10;
        doLog("Current App Process Name:" + r1.next().processName);     // Catch: Exception -> L8
    L10:
        doLog("End Print Current Thread Name=======================================");
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    private void removeThreadId() {
        this.threadIds.remove(Long.valueOf(Thread.currentThread().getId()));
        doLog("removeThreadId threadIds: " + this.threadIds + " (#threads=" + this.threadIds.size() + ")");
    }

    private static boolean runningOnJellyBeanMR1OrHigher() {
        return true;
    }

    private static boolean runningOnJellyBeanOrHigher() {
        return true;
    }

    private boolean startRecording() {
        doLog("StartRecording");
        if (this.audioRecord != null) goto L8;
        String r0 = "start() called before init()";
    L5:
        doLogErr(r0);
        return false;
    L8:
        if (this.audioThread == null) goto L10;
        r0 = "start() was already called";
        goto L5
    L10:
        AudioRecordThread r1 = new AudioRecordThread(this, "YY_Aud_Record_Java");
        this.audioThread = r1;
        f.h(r1, "\u200borg.webrtc.audioengine.WebRtcAudioRecord").start();
        doLog("Create a Thread name:YY_Aud_Record_Java");
        return true;
    }

    private boolean stopRecording() {
        doLog("StopRecording...begin");
        AudioRecordThread r0 = this.audioThread;
        if (r0 != null) goto L6;
        doLogErr("start() was never called, or stop() was already called");
        return false;
    L6:
        r0.joinThread();
        this.audioThread = null;
        AcousticEchoCanceler r2 = this.aec;
        if (r2 == null) goto L20;
        r2.release();
        this.aec = null;
    L20:
        AudioRecord r3 = this.audioRecord;     // Catch: Exception -> L13
        if (r3 == null) goto L15;
        r3.stop();     // Catch: Exception -> L13
        this.audioRecord.release();     // Catch: Exception -> L13
        this.audioRecord = null;     // Catch: Exception -> L13
        this.mediaProjection = null;     // Catch: Exception -> L13
    L15:
        doLog("StopRecording...end");
        if (this.isRecordBackgroundSoundOn == true) goto L18;
        nativeDataIsRecorded(-6, this.nativeAudioRecord);
    L18:
        this.isRecordBackgroundSoundOn = false;
        return true;
    L13:
        e = move-exception;
        doLogErr("StopRecording audioRecord stop and release fail: " + e.getMessage());
        goto L15
    }
}
