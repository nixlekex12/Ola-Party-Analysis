package org.twebrtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecord$Builder;
import android.media.AudioRecordingConfiguration;
import android.media.AudioTimestamp;
import android.os.Build;
import android.os.Process;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.applovin.impl.sdk.j1;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.twebrtc.CalledByNative;
import org.twebrtc.Logging;
import org.twebrtc.ThreadUtils;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcAudioRecord {
    public static final AtomicInteger nextSchedulerId = null;
    public final int audioFormat;
    public final AudioManager audioManager;

    @Nullable
    public AudioRecord audioRecord;

    @Nullable
    public final JavaAudioDeviceModule.SamplesReadyCallback audioSamplesReadyCallback;
    public final int audioSource;
    public final AtomicReference<Boolean> audioSourceMatchesRecordingSessionRef;

    @Nullable
    public AudioRecordThread audioThread;

    @Nullable
    public ByteBuffer byteBuffer;
    public final Context context;
    public final WebRtcAudioEffects effects;
    public byte[] emptyBytes;
    public final boolean enableCustomAudioCapture;

    @Nullable
    public final JavaAudioDeviceModule.AudioRecordErrorCallback errorCallback;
    public final ScheduledExecutorService executor;

    @Nullable
    public ScheduledFuture<String> future;
    public final boolean isAcousticEchoCancelerSupported;
    public final boolean isNoiseSuppressorSupported;
    public volatile boolean microphoneMute;
    public long nativeAudioRecord;

    @Nullable
    public AudioDeviceInfo preferredDevice;

    @Nullable
    public final JavaAudioDeviceModule.AudioRecordStateCallback stateCallback;

    public class AudioRecordThread extends Thread {
        public volatile boolean keepAlive;
        public final /* synthetic */ WebRtcAudioRecord this$0;

        public AudioRecordThread(WebRtcAudioRecord r1, String r2) {
            this.this$0 = r1;
            super(com.yy.base.taskexecutor.hook.f.f(r2, "\u200borg.twebrtc.audio.WebRtcAudioRecord$AudioRecordThread"));
            this.keepAlive = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            Logging.d("WebRtcAudioRecordExternal", "AudioRecordThread" + WebRtcAudioUtils.getThreadInfo());
            if (WebRtcAudioRecord.access$000(this.this$0).getRecordingState() != 3) goto L5;
            boolean r0 = true;
        L6:
            WebRtcAudioRecord.access$100(r0);
            WebRtcAudioRecord.access$200(this.this$0, 0);
            System.nanoTime();
            AudioTimestamp r1 = null;
            if (Build.VERSION.SDK_INT < 24) goto L10;
            r1 = new AudioTimestamp();
        L10:
            if (this.keepAlive == false) goto L37;
            int r11 = WebRtcAudioRecord.access$000(this.this$0).read(WebRtcAudioRecord.access$300(this.this$0), WebRtcAudioRecord.access$300(this.this$0).capacity());
            if (r11 == WebRtcAudioRecord.access$300(this.this$0).capacity()) goto L14;
            String r4 = "AudioRecord.read failed: " + r11;
            Logging.e("WebRtcAudioRecordExternal", r4);
            if (r11 != (-3)) goto L10;
            this.keepAlive = false;
            WebRtcAudioRecord.access$900(this.this$0, r4);
            goto L10
        L14:
            if (WebRtcAudioRecord.access$400(this.this$0) == false) goto L17;
            WebRtcAudioRecord.access$300(this.this$0).clear();
            WebRtcAudioRecord.access$300(this.this$0).put(WebRtcAudioRecord.access$500(this.this$0));
        L17:
            if (this.keepAlive == false) goto L25;
            long r6 = 0;
            if (Build.VERSION.SDK_INT >= 24) goto L21;
        L23:
            WebRtcAudioRecord r8 = this.this$0;
            WebRtcAudioRecord.access$700(r8, WebRtcAudioRecord.access$600(r8), r11, r6);
            goto L25
        L21:
            if (w.a(WebRtcAudioRecord.access$000(this.this$0), r1, 0) != 0) goto L23;
            r6 = r1.nanoTime;
        L25:
            if (WebRtcAudioRecord.access$800(this.this$0) == null) goto L10;
            WebRtcAudioRecord.access$800(this.this$0).onWebRtcAudioRecordSamplesReady(new JavaAudioDeviceModule.AudioSamples(WebRtcAudioRecord.access$000(this.this$0).getAudioFormat(), WebRtcAudioRecord.access$000(this.this$0).getChannelCount(), WebRtcAudioRecord.access$000(this.this$0).getSampleRate(), Arrays.copyOfRange(WebRtcAudioRecord.access$300(this.this$0).array(), WebRtcAudioRecord.access$300(this.this$0).arrayOffset(), WebRtcAudioRecord.access$300(this.this$0).arrayOffset() + WebRtcAudioRecord.access$300(this.this$0).capacity())));
            goto L10
        L37:
        L34:
            e = move-exception;
            StringBuilder r2 = com.android.tools.r8.a.a("AudioRecord.stop failed: ");
            r2.append(e.getMessage());
            Logging.e("WebRtcAudioRecordExternal", r2.toString());
            return;
        L31:
            if (WebRtcAudioRecord.access$000(this.this$0) == null) goto L49;
            WebRtcAudioRecord.access$000(this.this$0).stop();     // Catch: IllegalStateException -> L34
            WebRtcAudioRecord.access$200(this.this$0, 1);     // Catch: IllegalStateException -> L34
            return;
        L49:
            return;
        L5:
            r0 = false;
            goto L6
        }

        public void stopThread() {
            Logging.d("WebRtcAudioRecordExternal", "stopThread");
            this.keepAlive = false;
        }
    }

    static {
        nextSchedulerId = new AtomicInteger(0);
    }

    @CalledByNative
    public WebRtcAudioRecord(Context r12, AudioManager r13) {
        this(r12, newDefaultScheduler(), r13, 7, 2, null, null, null, WebRtcAudioEffects.isAcousticEchoCancelerSupported(), WebRtcAudioEffects.isNoiseSuppressorSupported());
    }

    public WebRtcAudioRecord(Context r13, ScheduledExecutorService r14, AudioManager r15, int r16, int r17, @Nullable JavaAudioDeviceModule.AudioRecordErrorCallback r18, @Nullable JavaAudioDeviceModule.AudioRecordStateCallback r19, @Nullable JavaAudioDeviceModule.SamplesReadyCallback r20, boolean r21, boolean r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, false);
    }

    public WebRtcAudioRecord(Context r2, ScheduledExecutorService r3, AudioManager r4, int r5, int r6, @Nullable JavaAudioDeviceModule.AudioRecordErrorCallback r7, @Nullable JavaAudioDeviceModule.AudioRecordStateCallback r8, @Nullable JavaAudioDeviceModule.SamplesReadyCallback r9, boolean r10, boolean r11, boolean r12) {
        this.effects = new WebRtcAudioEffects();
        this.audioSourceMatchesRecordingSessionRef = new AtomicReference();
        if (r10 == true) goto L5;
    L9:
        if (r11 == true) goto L11;
    L15:
        this.context = r2;
        this.executor = r3;
        this.audioManager = r4;
        this.audioSource = r5;
        this.audioFormat = r6;
        this.errorCallback = r7;
        this.stateCallback = r8;
        this.audioSamplesReadyCallback = r9;
        this.isAcousticEchoCancelerSupported = r10;
        this.isNoiseSuppressorSupported = r11;
        this.enableCustomAudioCapture = r12;
        StringBuilder r13 = com.android.tools.r8.a.a("ctor");
        r13.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("WebRtcAudioRecordExternal", r13.toString());
        return;
    L11:
        if (WebRtcAudioEffects.isNoiseSuppressorSupported() == true) goto L15;
        throw new IllegalArgumentException("HW NS not supported");
    L5:
        if (WebRtcAudioEffects.isAcousticEchoCancelerSupported() == true) goto L9;
        throw new IllegalArgumentException("HW AEC not supported");
    }

    private /* synthetic */ String a(AudioRecord r2) throws Exception {
        if (this.audioRecord != r2) goto L5;
        logRecordingConfigurations(r2, true);
        return "Scheduled task is done";
    L5:
        Logging.d("WebRtcAudioRecordExternal", "audio record has changed");
        return "Scheduled task is done";
    }

    public static /* synthetic */ String a(WebRtcAudioRecord r0, AudioRecord r1) {
        return r0.a(r1);
    }

    public static /* synthetic */ AudioRecord access$000(WebRtcAudioRecord r0) {
        return r0.audioRecord;
    }

    public static /* synthetic */ void access$100(boolean r0) {
        assertTrue(r0);
    }

    public static /* synthetic */ AtomicInteger access$1000() {
        return nextSchedulerId;
    }

    public static /* synthetic */ void access$200(WebRtcAudioRecord r0, int r1) {
        r0.doAudioRecordStateCallback(r1);
    }

    public static /* synthetic */ ByteBuffer access$300(WebRtcAudioRecord r0) {
        return r0.byteBuffer;
    }

    public static /* synthetic */ boolean access$400(WebRtcAudioRecord r0) {
        return r0.microphoneMute;
    }

    public static /* synthetic */ byte[] access$500(WebRtcAudioRecord r0) {
        return r0.emptyBytes;
    }

    public static /* synthetic */ long access$600(WebRtcAudioRecord r2) {
        return r2.nativeAudioRecord;
    }

    public static /* synthetic */ void access$700(WebRtcAudioRecord r0, long r1, int r3, long r4) {
        r0.nativeDataIsRecorded(r1, r3, r4);
    }

    public static /* synthetic */ JavaAudioDeviceModule.SamplesReadyCallback access$800(WebRtcAudioRecord r0) {
        return r0.audioSamplesReadyCallback;
    }

    public static /* synthetic */ void access$900(WebRtcAudioRecord r0, String r1) {
        r0.reportWebRtcAudioRecordError(r1);
    }

    public static void assertTrue(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new AssertionError("Expected condition to be true");
    }

    public static String audioStateToString(int r1) {
        if (r1 != 0) goto L4;
        return "START";
    L4:
        if (r1 == 1) goto L7;
        return "INVALID";
    L7:
        return "STOP";
    }

    private int channelCountToConfiguration(int r2) {
        if (r2 != 1) goto L5;
        return 16;
    L5:
        return 12;
    }

    @TargetApi(24)
    public static boolean checkDeviceMatch(AudioDeviceInfo r2, AudioDeviceInfo r3) {
        if (m.a(r2) == m.a(r3)) goto L5;
    L7:
        return false;
    L5:
        if (j1.a(r2) != j1.a(r3)) goto L7;
        return true;
    }

    public static AudioRecord createAudioRecordOnLowerThanM(int r8, int r9, int r10, int r11, int r12) {
        Logging.d("WebRtcAudioRecordExternal", "createAudioRecordOnLowerThanM");
        return new AudioRecord(r8, r9, r10, r11, r12);
    }

    @TargetApi(23)
    public static AudioRecord createAudioRecordOnMOrHigher(int r2, int r3, int r4, int r5, int r6) {
        Logging.d("WebRtcAudioRecordExternal", "createAudioRecordOnMOrHigher");
        return l.a(k.a(j.a(i.a(new AudioRecord$Builder(), r2), new AudioFormat.Builder().setEncoding(r5).setSampleRate(r3).setChannelMask(r4).build()), r6));
    }

    private void doAudioRecordStateCallback(int r4) {
        StringBuilder r0 = com.android.tools.r8.a.a("doAudioRecordStateCallback: ");
        r0.append(audioStateToString(r4));
        Logging.d("WebRtcAudioRecordExternal", r0.toString());
        JavaAudioDeviceModule.AudioRecordStateCallback r1 = this.stateCallback;
        if (r1 == null) goto L11;
        if (r4 != 0) goto L7;
        r1.onWebRtcAudioRecordStart();
        return;
    L7:
        if (r4 != 1) goto L9;
        r1.onWebRtcAudioRecordStop();
        return;
    L9:
        Logging.e("WebRtcAudioRecordExternal", "Invalid audio state");
        return;
    }

    @CalledByNative
    private boolean enableBuiltInAEC(boolean r3) {
        Logging.d("WebRtcAudioRecordExternal", "enableBuiltInAEC(" + r3 + ")");
        return this.effects.setAEC(r3);
    }

    @CalledByNative
    private boolean enableBuiltInNS(boolean r3) {
        Logging.d("WebRtcAudioRecordExternal", "enableBuiltInNS(" + r3 + ")");
        return this.effects.setNS(r3);
    }

    public static int getBytesPerSample(int r3) {
        if (r3 != 13) goto L5;
    L15:
        return 2;
    L5:
        if (r3 == 1) goto L15;
        if (r3 == 2) goto L15;
        if (r3 != 3) goto L10;
        return 1;
    L10:
        if (r3 != 4) goto L13;
        return 4;
    L13:
        throw new IllegalArgumentException("Bad audio format " + r3);
    }

    @CalledByNative
    private int initRecording(int r8, int r9) {
        Logging.d("WebRtcAudioRecordExternal", "initRecording(sampleRate=" + r8 + ", channels=" + r9 + ")");
        if (this.audioRecord == null) goto L6;
        reportWebRtcAudioRecordInitError("InitRecording called twice without StopRecording.");
        return -1;
    L6:
        int r3 = r8 / 100;
        ByteBuffer r0 = ByteBuffer.allocateDirect((getBytesPerSample(this.audioFormat) * r9) * r3);
        this.byteBuffer = r0;
        if (r0.hasArray() == true) goto L10;
        reportWebRtcAudioRecordInitError("ByteBuffer does not have backing array.");
        return -1;
    L10:
        StringBuilder r1 = com.android.tools.r8.a.a("byteBuffer.capacity: ");
        r1.append(this.byteBuffer.capacity());
        Logging.d("WebRtcAudioRecordExternal", r1.toString());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.nativeAudioRecord, this.byteBuffer);
        if (this.enableCustomAudioCapture == false) goto L14;
        Logging.d("WebRtcAudioRecordExternal", "enableCustomAudioCapture");
        return r3;
    L14:
        int r10 = channelCountToConfiguration(r9);
        int r2 = AudioRecord.getMinBufferSize(r8, r10, this.audioFormat);
        if (r2 != (-1)) goto L17;
    L42:
        reportWebRtcAudioRecordInitError("AudioRecord.getMinBufferSize failed: " + r2);
        return -1;
    L17:
        if (r2 == (-2)) goto L42;
        Logging.d("WebRtcAudioRecordExternal", "AudioRecord.getMinBufferSize: " + r2);
        int r4 = Math.max(r2 * 2, this.byteBuffer.capacity());
        Logging.d("WebRtcAudioRecordExternal", "bufferSizeInBytes: " + r4);
    L37:
        e = move-exception;
        reportWebRtcAudioRecordInitError(e.getMessage());
        releaseAudioResources();
        return -1;
    L21:
        if (Build.VERSION.SDK_INT < 23) goto L25;
        this.audioRecord = createAudioRecordOnMOrHigher(this.audioSource, r8, r10, this.audioFormat, r4);     // Catch: Throwable -> L37 IllegalArgumentException -> L39
        this.audioSourceMatchesRecordingSessionRef.set(null);     // Catch: Throwable -> L37 IllegalArgumentException -> L39
        AudioDeviceInfo r11 = this.preferredDevice;     // Catch: Throwable -> L37 IllegalArgumentException -> L39
        if (r11 == null) goto L26;
        setPreferredDevice(r11);     // Catch: Throwable -> L37 IllegalArgumentException -> L39
    L26:
        AudioRecord r12 = this.audioRecord;
        if (r12 != null) goto L29;
    L35:
        reportWebRtcAudioRecordInitError("Creation or initialization of audio recorder failed.");
        releaseAudioResources();
        return -1;
    L29:
        if (r12.getState() != 1) goto L35;
        this.effects.enable(this.audioRecord.getAudioSessionId());
        logMainParameters();
        logMainParametersExtended();
        int r13 = logRecordingConfigurations(this.audioRecord, false);
        if (r13 == 0) goto L34;
        Logging.w("WebRtcAudioRecordExternal", "Potential microphone conflict. Active sessions: " + r13);
    L34:
        return r3;
    L25:
        this.audioRecord = createAudioRecordOnLowerThanM(this.audioSource, r8, r10, this.audioFormat, r4);     // Catch: Throwable -> L37 IllegalArgumentException -> L39
        this.audioSourceMatchesRecordingSessionRef.set(null);     // Catch: Throwable -> L37 IllegalArgumentException -> L39
        goto L26
    }

    @TargetApi(24)
    public static boolean logActiveRecordingConfigs(int r12, List<AudioRecordingConfiguration> r13) {
        assertTrue(!r13.isEmpty());
        Iterator<AudioRecordingConfiguration> r14 = r13.iterator();
        String r2 = "AudioRecordingConfigurations: ";
    L3:
        Logging.d("WebRtcAudioRecordExternal", r2);
        if (r14.hasNext() == false) goto L9;
        AudioRecordingConfiguration r3 = r14.next();
        StringBuilder r4 = new StringBuilder();
        int r5 = q.a(r3);
        r4.append("  client audio source=");
        r4.append(WebRtcAudioUtils.audioSourceToString(r5));
        r4.append(", client session id=");
        r4.append(r.a(r3));
        r4.append(" (");
        r4.append(r12);
        r4.append(")");
        r4.append("\n");
        AudioFormat r6 = o.a(r3);
        r4.append("  Device AudioFormat: ");
        r4.append("channel count=");
        r4.append(u.a(r6));
        r4.append(", channel index mask=");
        r4.append(p.a(r6));
        r4.append(", channel mask=");
        r4.append(WebRtcAudioUtils.channelMaskToString(r6.getChannelMask()));
        r4.append(", encoding=");
        r4.append(WebRtcAudioUtils.audioEncodingToString(r6.getEncoding()));
        r4.append(", sample rate=");
        r4.append(r6.getSampleRate());
        r4.append("\n");
        AudioFormat r7 = s.a(r3);
        r4.append("  Client AudioFormat: ");
        r4.append("channel count=");
        r4.append(u.a(r7));
        r4.append(", channel index mask=");
        r4.append(p.a(r7));
        r4.append(", channel mask=");
        r4.append(WebRtcAudioUtils.channelMaskToString(r7.getChannelMask()));
        r4.append(", encoding=");
        r4.append(WebRtcAudioUtils.audioEncodingToString(r7.getEncoding()));
        r4.append(", sample rate=");
        r4.append(r7.getSampleRate());
        r4.append("\n");
        AudioDeviceInfo r8 = n.a(r3);
        if (r8 == null) goto L8;
        assertTrue(e.a(r8));
        r4.append("  AudioDevice: ");
        r4.append("type=");
        r4.append(WebRtcAudioUtils.deviceTypeToString(j1.a(r8)));
        r4.append(", id=");
        r4.append(m.a(r8));
    L8:
        r2 = r4.toString();
        goto L3
    L9:
        return true;
    }

    private void logMainParameters() {
        StringBuilder r0 = com.android.tools.r8.a.a("AudioRecord: session ID: ");
        r0.append(this.audioRecord.getAudioSessionId());
        r0.append(", channels: ");
        r0.append(this.audioRecord.getChannelCount());
        r0.append(", sample rate: ");
        r0.append(this.audioRecord.getSampleRate());
        Logging.d("WebRtcAudioRecordExternal", r0.toString());
    }

    @TargetApi(23)
    private void logMainParametersExtended() {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StringBuilder r0 = com.android.tools.r8.a.a("AudioRecord: buffer size in frames: ");
        r0.append(d.a(this.audioRecord));
        Logging.d("WebRtcAudioRecordExternal", r0.toString());
        return;
    }

    @TargetApi(24)
    private int logRecordingConfigurations(AudioRecord r6, boolean r7) {
        if (Build.VERSION.SDK_INT >= 24) goto L6;
        Logging.w("WebRtcAudioRecordExternal", "AudioManager#getActiveRecordingConfigurations() requires N or higher");
        return 0;
    L6:
        if (r6 != null) goto L8;
        return 0;
    L8:
        List r0 = f.a(this.audioManager);
        int r1 = r0.size();
        Logging.d("WebRtcAudioRecordExternal", "Number of active recording sessions: " + r1);
        if (r1 <= 0) goto L13;
        logActiveRecordingConfigs(r6.getAudioSessionId(), r0);
        if (r7 == false) goto L13;
        this.audioSourceMatchesRecordingSessionRef.set(Boolean.valueOf(verifyAudioConfig(r6.getAudioSource(), r6.getAudioSessionId(), g.a(r6), h.a(r6), r0)));
    L13:
        return r1;
    }

    private native void nativeCacheDirectBufferAddress(long r1, ByteBuffer r3);

    private native void nativeDataIsRecorded(long r1, int r3, long r4);

    public static ScheduledExecutorService newDefaultScheduler() {
        final AtomicInteger r0 = new AtomicInteger(0);
        return com.yy.base.taskexecutor.hook.a.g(0, new AnonymousClass1(r0), "\u200borg.twebrtc.audio.WebRtcAudioRecord", "org.twebrtc.audio.WebRtcAudioRecord#newDefaultScheduler");
    }

    private void releaseAudioResources() {
        Logging.d("WebRtcAudioRecordExternal", "releaseAudioResources");
        AudioRecord r0 = this.audioRecord;
        if (r0 == null) goto L5;
        r0.release();
        this.audioRecord = null;
    L5:
        this.audioSourceMatchesRecordingSessionRef.set(null);
    }

    private void reportWebRtcAudioRecordError(String r4) {
        Logging.e("WebRtcAudioRecordExternal", "Run-time recording error: " + r4);
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
        JavaAudioDeviceModule.AudioRecordErrorCallback r0 = this.errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioRecordError(r4);
        return;
    }

    private void reportWebRtcAudioRecordInitError(String r4) {
        Logging.e("WebRtcAudioRecordExternal", "Init recording error: " + r4);
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
        logRecordingConfigurations(this.audioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback r0 = this.errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioRecordInitError(r4);
        return;
    }

    private void reportWebRtcAudioRecordStartError(JavaAudioDeviceModule.AudioRecordStartErrorCode r4, String r5) {
        Logging.e("WebRtcAudioRecordExternal", "Start recording error: " + r4 + ". " + r5);
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
        logRecordingConfigurations(this.audioRecord, false);
        JavaAudioDeviceModule.AudioRecordErrorCallback r0 = this.errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioRecordStartError(r4, r5);
        return;
    }

    private void scheduleLogRecordingConfigurationsTask(final AudioRecord r5) {
        Logging.d("WebRtcAudioRecordExternal", "scheduleLogRecordingConfigurationsTask");
        if (Build.VERSION.SDK_INT >= 24) goto L5;
        return;
    L5:
        Callable r0 = new v(this, r5);
        ScheduledFuture<String> r6 = this.future;
        if (r6 != null) goto L8;
    L10:
        this.future = this.executor.schedule(r0, 100, TimeUnit.MILLISECONDS);
        return;
    L8:
        if (r6.isDone() == true) goto L10;
        this.future.cancel(true);
        goto L10
    }

    @CalledByNative
    private boolean startRecording() {
        Logging.d("WebRtcAudioRecordExternal", "startRecording");
        if (this.enableCustomAudioCapture == false) goto L6;
        return true;
    L6:
        if (this.audioRecord == null) goto L8;
        boolean r0 = true;
    L9:
        assertTrue(r0);
        if (this.audioThread != null) goto L12;
        boolean r1 = true;
    L13:
        assertTrue(r1);
        this.audioRecord.startRecording();     // Catch: IllegalStateException -> L21
        if (this.audioRecord.getRecordingState() == 3) goto L19;
        JavaAudioDeviceModule.AudioRecordStartErrorCode r2 = JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH;
        StringBuilder r3 = com.android.tools.r8.a.a("AudioRecord.startRecording failed - incorrect state: ");
        r3.append(this.audioRecord.getRecordingState());
        reportWebRtcAudioRecordStartError(r2, r3.toString());
        return false;
    L19:
        AudioRecordThread r4 = new AudioRecordThread(this, "AudioRecordJavaThread");
        this.audioThread = r4;
        com.yy.base.taskexecutor.hook.f.h(r4, "\u200borg.twebrtc.audio.WebRtcAudioRecord").start();
        scheduleLogRecordingConfigurationsTask(this.audioRecord);
        return true;
    L21:
        e = move-exception;
        JavaAudioDeviceModule.AudioRecordStartErrorCode r5 = JavaAudioDeviceModule.AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION;
        StringBuilder r6 = com.android.tools.r8.a.a("AudioRecord.startRecording failed: ");
        r6.append(e.getMessage());
        reportWebRtcAudioRecordStartError(r5, r6.toString());
        return false;
    L12:
        r1 = false;
        goto L13
    L8:
        r0 = false;
        goto L9
    }

    @CalledByNative
    private boolean stopRecording() {
        Logging.d("WebRtcAudioRecordExternal", "stopRecording");
        if (this.enableCustomAudioCapture == false) goto L6;
        return true;
    L6:
        if (this.audioThread == null) goto L8;
        boolean r1 = true;
    L9:
        assertTrue(r1);
        ScheduledFuture<String> r2 = this.future;
        if (r2 != null) goto L12;
    L15:
        this.audioThread.stopThread();
        if (ThreadUtils.joinUninterruptibly(this.audioThread, 2000) == true) goto L18;
        Logging.e("WebRtcAudioRecordExternal", "Join of AudioRecordJavaThread timed out");
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecordExternal", this.context, this.audioManager);
    L18:
        this.audioThread = null;
        this.effects.release();
        releaseAudioResources();
        return true;
    L12:
        if (r2.isDone() == true) goto L14;
        this.future.cancel(true);
    L14:
        this.future = null;
        goto L15
    L8:
        r1 = false;
        goto L9
    }

    @TargetApi(24)
    public static boolean verifyAudioConfig(int r6, int r7, AudioFormat r8, AudioDeviceInfo r9, List<AudioRecordingConfiguration> r10) {
        assertTrue(!r10.isEmpty());
        Iterator<AudioRecordingConfiguration> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L32;
        AudioRecordingConfiguration r0 = r11.next();
        AudioDeviceInfo r3 = n.a(r0);
        if (r3 == null) goto L4;
        if (q.a(r0) != r6) goto L4;
        if (r.a(r0) != r7) goto L4;
        if (s.a(r0).getEncoding() != r8.getEncoding()) goto L4;
        if (s.a(r0).getSampleRate() != r8.getSampleRate()) goto L4;
        if (s.a(r0).getChannelMask() != r8.getChannelMask()) goto L4;
        if (p.a(s.a(r0)) != p.a(r8)) goto L4;
        if (o.a(r0).getEncoding() == 0) goto L4;
        if (o.a(r0).getSampleRate() <= 0) goto L4;
        if (o.a(r0).getChannelMask() != 0) goto L29;
        if (p.a(o.a(r0)) == 0) goto L4;
    L29:
        if (checkDeviceMatch(r3, r9) == false) goto L4;
        Logging.d("WebRtcAudioRecordExternal", "verifyAudioConfig: PASS");
        return true;
    L32:
        Logging.e("WebRtcAudioRecordExternal", "verifyAudioConfig: FAILED");
        return false;
    }

    @CalledByNative
    public boolean isAcousticEchoCancelerSupported() {
        return this.isAcousticEchoCancelerSupported;
    }

    @CalledByNative
    public boolean isAudioConfigVerified() {
        if (this.audioSourceMatchesRecordingSessionRef.get() == null) goto L5;
        return true;
    L5:
        return false;
    }

    @CalledByNative
    public boolean isAudioSourceMatchingRecordingSession() {
        Boolean r0 = this.audioSourceMatchesRecordingSessionRef.get();
        if (r0 != null) goto L7;
        Logging.w("WebRtcAudioRecordExternal", "Audio configuration has not yet been verified");
        return false;
    L7:
        return r0.booleanValue();
    }

    @CalledByNative
    public boolean isNoiseSuppressorSupported() {
        return this.isNoiseSuppressorSupported;
    }

    public void sendCustomAudioData(ByteBuffer r9, long r10) {
        if (this.enableCustomAudioCapture == true) goto L6;
        Logging.w("WebRtcAudioRecordExternal", "sendCustomAudioData failed, you should enableCustomAudioCapture first!");
        return;
    L6:
        ByteBuffer r0 = this.byteBuffer;
        if (r0 == null) goto L14;
        r0.clear();
        int r5 = r9.remaining();
        if (r5 == this.byteBuffer.capacity()) goto L12;
        Logging.e("WebRtcAudioRecordExternal", "AudioRecord.read failed: " + r5);
        return;
    L12:
        this.byteBuffer.put(r9);
        nativeDataIsRecorded(this.nativeAudioRecord, r5, r10);
        return;
    }

    public void setMicrophoneMute(boolean r3) {
        Logging.w("WebRtcAudioRecordExternal", "setMicrophoneMute(" + r3 + ")");
        this.microphoneMute = r3;
    }

    @CalledByNative
    public void setNativeAudioRecord(long r1) {
        this.nativeAudioRecord = r1;
    }

    @RequiresApi
    @TargetApi(23)
    public void setPreferredDevice(@Nullable AudioDeviceInfo r3) {
        StringBuilder r0 = com.android.tools.r8.a.a("setPreferredDevice ");
        if (r3 == null) goto L5;
        Integer r1 = Integer.valueOf(m.a(r3));
    L6:
        r0.append(r1);
        Logging.d("WebRtcAudioRecordExternal", r0.toString());
        this.preferredDevice = r3;
        AudioRecord r2 = this.audioRecord;
        if (r2 != null) goto L9;
        return;
    L9:
        if (t.a(r2, r3) == true) goto L13;
        Logging.e("WebRtcAudioRecordExternal", "setPreferredDevice failed");
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }
}
