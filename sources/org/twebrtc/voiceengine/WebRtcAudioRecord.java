package org.twebrtc.voiceengine;

import android.media.AudioRecord;
import android.os.Build;
import android.os.Process;
import androidx.annotation.Nullable;
import com.android.tools.r8.a;
import com.yy.base.taskexecutor.hook.f;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.twebrtc.Logging;
import org.twebrtc.ThreadUtils;
import org.twebrtc.audio.d;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcAudioRecord {
    public static final int DEFAULT_AUDIO_SOURCE = 0;

    @Nullable
    public static WebRtcAudioRecordSamplesReadyCallback audioSamplesReadyCallback;
    public static int audioSource;

    @Nullable
    public static WebRtcAudioRecordErrorCallback errorCallback;
    public static volatile boolean microphoneMute;

    @Nullable
    public AudioRecord audioRecord;

    @Nullable
    public AudioRecordThread audioThread;
    public ByteBuffer byteBuffer;

    @Nullable
    public WebRtcAudioEffects effects;
    public byte[] emptyBytes;
    public final long nativeAudioRecord;

    /* JADX INFO: renamed from: org.twebrtc.voiceengine.WebRtcAudioRecord$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public static final enum AudioRecordStartErrorCode extends Enum<AudioRecordStartErrorCode> {
        public static final /* synthetic */ AudioRecordStartErrorCode[] $VALUES = null;
        public static final AudioRecordStartErrorCode AUDIO_RECORD_START_EXCEPTION = null;
        public static final AudioRecordStartErrorCode AUDIO_RECORD_START_STATE_MISMATCH = null;

        static {
            AudioRecordStartErrorCode r0 = new AudioRecordStartErrorCode("AUDIO_RECORD_START_EXCEPTION", 0);
            AUDIO_RECORD_START_EXCEPTION = r0;
            AudioRecordStartErrorCode r1 = new AudioRecordStartErrorCode("AUDIO_RECORD_START_STATE_MISMATCH", 1);
            AUDIO_RECORD_START_STATE_MISMATCH = r1;
            $VALUES = new AudioRecordStartErrorCode[]{r0, r1};
        }

        public AudioRecordStartErrorCode(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioRecordStartErrorCode valueOf(String r1) {
            return (AudioRecordStartErrorCode) Enum.valueOf(AudioRecordStartErrorCode.class, r1);
        }

        public static AudioRecordStartErrorCode[] values() {
            return (AudioRecordStartErrorCode[]) $VALUES.clone();
        }
    }

    public class AudioRecordThread extends Thread {
        public volatile boolean keepAlive;
        public final /* synthetic */ WebRtcAudioRecord this$0;

        public AudioRecordThread(WebRtcAudioRecord r1, String r2) {
            this.this$0 = r1;
            super(f.f(r2, "\u200borg.twebrtc.voiceengine.WebRtcAudioRecord$AudioRecordThread"));
            this.keepAlive = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(-19);
            Logging.d("WebRtcAudioRecord", "AudioRecordThread" + WebRtcAudioUtils.getThreadInfo());
            if (WebRtcAudioRecord.access$000(this.this$0).getRecordingState() != 3) goto L5;
            boolean r0 = true;
        L6:
            WebRtcAudioRecord.access$100(r0);
            System.nanoTime();
        L8:
            if (this.keepAlive == false) goto L30;
            int r1 = WebRtcAudioRecord.access$000(this.this$0).read(WebRtcAudioRecord.access$200(this.this$0), WebRtcAudioRecord.access$200(this.this$0).capacity());
            if (r1 == WebRtcAudioRecord.access$200(this.this$0).capacity()) goto L12;
            String r3 = "AudioRecord.read failed: " + r1;
            Logging.e("WebRtcAudioRecord", r3);
            if (r1 != (-3)) goto L8;
            this.keepAlive = false;
            WebRtcAudioRecord.access$900(this.this$0, r3);
            goto L8
        L12:
            if (WebRtcAudioRecord.access$300() == false) goto L15;
            WebRtcAudioRecord.access$200(this.this$0).clear();
            WebRtcAudioRecord.access$200(this.this$0).put(WebRtcAudioRecord.access$400(this.this$0));
        L15:
            if (this.keepAlive == false) goto L18;
            WebRtcAudioRecord r4 = this.this$0;
            WebRtcAudioRecord.access$600(r4, r1, WebRtcAudioRecord.access$500(r4));
        L18:
            if (WebRtcAudioRecord.access$700() == null) goto L8;
            WebRtcAudioRecord.access$700().onWebRtcAudioRecordSamplesReady(new AudioSamples(WebRtcAudioRecord.access$000(this.this$0), Arrays.copyOf(WebRtcAudioRecord.access$200(this.this$0).array(), WebRtcAudioRecord.access$200(this.this$0).capacity()), null));
            goto L8
        L30:
        L27:
            e = move-exception;
            StringBuilder r2 = a.a("AudioRecord.stop failed: ");
            r2.append(e.getMessage());
            Logging.e("WebRtcAudioRecord", r2.toString());
            return;
        L24:
            if (WebRtcAudioRecord.access$000(this.this$0) == null) goto L41;
            WebRtcAudioRecord.access$000(this.this$0).stop();     // Catch: IllegalStateException -> L27
            return;
        L41:
            return;
        L5:
            r0 = false;
            goto L6
        }

        public void stopThread() {
            Logging.d("WebRtcAudioRecord", "stopThread");
            this.keepAlive = false;
        }
    }

    public static class AudioSamples {
        public final int audioFormat;
        public final int channelCount;
        public final byte[] data;
        public final int sampleRate;

        public AudioSamples(AudioRecord r2, byte[] r3) {
            this.audioFormat = r2.getAudioFormat();
            this.channelCount = r2.getChannelCount();
            this.sampleRate = r2.getSampleRate();
            this.data = r3;
        }

        public /* synthetic */ AudioSamples(AudioRecord r1, byte[] r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        public int getAudioFormat() {
            return this.audioFormat;
        }

        public int getChannelCount() {
            return this.channelCount;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getSampleRate() {
            return this.sampleRate;
        }
    }

    public interface WebRtcAudioRecordErrorCallback {
        void onWebRtcAudioRecordError(String r1);

        void onWebRtcAudioRecordInitError(String r1);

        void onWebRtcAudioRecordStartError(AudioRecordStartErrorCode r1, String r2);
    }

    public interface WebRtcAudioRecordSamplesReadyCallback {
        void onWebRtcAudioRecordSamplesReady(AudioSamples r1);
    }

    static {
        int r0 = getDefaultAudioSource();
        DEFAULT_AUDIO_SOURCE = r0;
        audioSource = r0;
    }

    public WebRtcAudioRecord(long r3) {
        StringBuilder r0 = a.a("ctor");
        r0.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("WebRtcAudioRecord", r0.toString());
        this.nativeAudioRecord = r3;
        this.effects = WebRtcAudioEffects.create();
    }

    public static /* synthetic */ AudioRecord access$000(WebRtcAudioRecord r0) {
        return r0.audioRecord;
    }

    public static /* synthetic */ void access$100(boolean r0) {
        assertTrue(r0);
    }

    public static /* synthetic */ ByteBuffer access$200(WebRtcAudioRecord r0) {
        return r0.byteBuffer;
    }

    public static /* synthetic */ boolean access$300() {
        return microphoneMute;
    }

    public static /* synthetic */ byte[] access$400(WebRtcAudioRecord r0) {
        return r0.emptyBytes;
    }

    public static /* synthetic */ long access$500(WebRtcAudioRecord r2) {
        return r2.nativeAudioRecord;
    }

    public static /* synthetic */ void access$600(WebRtcAudioRecord r0, int r1, long r2) {
        r0.nativeDataIsRecorded(r1, r2);
    }

    public static /* synthetic */ WebRtcAudioRecordSamplesReadyCallback access$700() {
        return audioSamplesReadyCallback;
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

    private int channelCountToConfiguration(int r2) {
        if (r2 != 1) goto L5;
        return 16;
    L5:
        return 12;
    }

    private boolean enableBuiltInAEC(boolean r3) {
        Logging.d("WebRtcAudioRecord", "enableBuiltInAEC(" + r3 + ')');
        WebRtcAudioEffects r0 = this.effects;
        if (r0 != null) goto L7;
        Logging.e("WebRtcAudioRecord", "Built-in AEC is not supported on this platform");
        return false;
    L7:
        return r0.setAEC(r3);
    }

    private boolean enableBuiltInNS(boolean r3) {
        Logging.d("WebRtcAudioRecord", "enableBuiltInNS(" + r3 + ')');
        WebRtcAudioEffects r0 = this.effects;
        if (r0 != null) goto L7;
        Logging.e("WebRtcAudioRecord", "Built-in NS is not supported on this platform");
        return false;
    L7:
        return r0.setNS(r3);
    }

    public static int getDefaultAudioSource() {
        return 7;
    }

    private int initRecording(int r13, int r14) {
        Logging.d("WebRtcAudioRecord", "initRecording(sampleRate=" + r13 + ", channels=" + r14 + ")");
        if (this.audioRecord == null) goto L6;
        reportWebRtcAudioRecordInitError("InitRecording called twice without StopRecording.");
        return -1;
    L6:
        int r3 = r13 / 100;
        this.byteBuffer = ByteBuffer.allocateDirect((r14 * 2) * r3);
        StringBuilder r0 = a.a("byteBuffer.capacity: ");
        r0.append(this.byteBuffer.capacity());
        Logging.d("WebRtcAudioRecord", r0.toString());
        this.emptyBytes = new byte[this.byteBuffer.capacity()];
        nativeCacheDirectBufferAddress(this.byteBuffer, this.nativeAudioRecord);
        int r9 = channelCountToConfiguration(r14);
        int r1 = AudioRecord.getMinBufferSize(r13, r9, 2);
        if (r1 != (-1)) goto L9;
    L25:
        reportWebRtcAudioRecordInitError("AudioRecord.getMinBufferSize failed: " + r1);
        return -1;
    L9:
        if (r1 == (-2)) goto L25;
        Logging.d("WebRtcAudioRecord", "AudioRecord.getMinBufferSize: " + r1);
        int r11 = Math.max(r1 * 2, this.byteBuffer.capacity());
        Logging.d("WebRtcAudioRecord", "bufferSizeInBytes: " + r11);
        AudioRecord r15 = new AudioRecord(audioSource, r13, r9, 2, r11);     // Catch: IllegalArgumentException -> L22
        this.audioRecord = r15;     // Catch: IllegalArgumentException -> L22
        if (r15.getState() == 1) goto L17;
        reportWebRtcAudioRecordInitError("Failed to create a new AudioRecord instance");
        releaseAudioResources();
        return -1;
    L17:
        WebRtcAudioEffects r16 = this.effects;
        if (r16 == null) goto L20;
        r16.enable(this.audioRecord.getAudioSessionId());
    L20:
        logMainParameters();
        logMainParametersExtended();
        return r3;
    L22:
        e = move-exception;
        StringBuilder r17 = a.a("AudioRecord ctor error: ");
        r17.append(e.getMessage());
        reportWebRtcAudioRecordInitError(r17.toString());
        releaseAudioResources();
        return -1;
    }

    private void logMainParameters() {
        StringBuilder r0 = a.a("AudioRecord: session ID: ");
        r0.append(this.audioRecord.getAudioSessionId());
        r0.append(", channels: ");
        r0.append(this.audioRecord.getChannelCount());
        r0.append(", sample rate: ");
        r0.append(this.audioRecord.getSampleRate());
        Logging.d("WebRtcAudioRecord", r0.toString());
    }

    private void logMainParametersExtended() {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StringBuilder r0 = a.a("AudioRecord: buffer size in frames: ");
        r0.append(d.a(this.audioRecord));
        Logging.d("WebRtcAudioRecord", r0.toString());
        return;
    }

    private native void nativeCacheDirectBufferAddress(ByteBuffer r1, long r2);

    private native void nativeDataIsRecorded(int r1, long r2);

    private void releaseAudioResources() {
        Logging.d("WebRtcAudioRecord", "releaseAudioResources");
        AudioRecord r0 = this.audioRecord;
        if (r0 == null) goto L6;
        r0.release();
        this.audioRecord = null;
        return;
    }

    private void reportWebRtcAudioRecordError(String r3) {
        Logging.e("WebRtcAudioRecord", "Run-time recording error: " + r3);
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
        WebRtcAudioRecordErrorCallback r0 = errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioRecordError(r3);
        return;
    }

    private void reportWebRtcAudioRecordInitError(String r3) {
        Logging.e("WebRtcAudioRecord", "Init recording error: " + r3);
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
        WebRtcAudioRecordErrorCallback r0 = errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioRecordInitError(r3);
        return;
    }

    private void reportWebRtcAudioRecordStartError(AudioRecordStartErrorCode r3, String r4) {
        Logging.e("WebRtcAudioRecord", "Start recording error: " + r3 + ". " + r4);
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
        WebRtcAudioRecordErrorCallback r0 = errorCallback;
        if (r0 == null) goto L6;
        r0.onWebRtcAudioRecordStartError(r3, r4);
        return;
    }

    public static synchronized void setAudioSource(int r3) {
        monitor-enter(WebRtcAudioRecord.class);
        StringBuilder r1 = a.a("Audio source is changed from: ");     // Catch: Throwable -> L7
        r1.append(audioSource);     // Catch: Throwable -> L7
        r1.append(" to ");     // Catch: Throwable -> L7
        r1.append(r3);     // Catch: Throwable -> L7
        Logging.w("WebRtcAudioRecord", r1.toString());     // Catch: Throwable -> L7
        audioSource = r3;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioRecord.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setErrorCallback(WebRtcAudioRecordErrorCallback r2) {
        Logging.d("WebRtcAudioRecord", "Set error callback");
        errorCallback = r2;
    }

    public static void setMicrophoneMute(boolean r2) {
        Logging.w("WebRtcAudioRecord", "setMicrophoneMute(" + r2 + ")");
        microphoneMute = r2;
    }

    public static void setOnAudioSamplesReady(WebRtcAudioRecordSamplesReadyCallback r0) {
        audioSamplesReadyCallback = r0;
    }

    private boolean startRecording() {
        Logging.d("WebRtcAudioRecord", "startRecording");
        if (this.audioRecord == null) goto L5;
        boolean r0 = true;
    L6:
        assertTrue(r0);
        if (this.audioThread != null) goto L9;
        boolean r1 = true;
    L10:
        assertTrue(r1);
        this.audioRecord.startRecording();     // Catch: IllegalStateException -> L18
        if (this.audioRecord.getRecordingState() == 3) goto L16;
        AudioRecordStartErrorCode r2 = AudioRecordStartErrorCode.AUDIO_RECORD_START_STATE_MISMATCH;
        StringBuilder r3 = a.a("AudioRecord.startRecording failed - incorrect state :");
        r3.append(this.audioRecord.getRecordingState());
        reportWebRtcAudioRecordStartError(r2, r3.toString());
        return false;
    L16:
        AudioRecordThread r4 = new AudioRecordThread(this, "AudioRecordJavaThread");
        this.audioThread = r4;
        f.h(r4, "\u200borg.twebrtc.voiceengine.WebRtcAudioRecord").start();
        return true;
    L18:
        e = move-exception;
        AudioRecordStartErrorCode r5 = AudioRecordStartErrorCode.AUDIO_RECORD_START_EXCEPTION;
        StringBuilder r6 = a.a("AudioRecord.startRecording failed: ");
        r6.append(e.getMessage());
        reportWebRtcAudioRecordStartError(r5, r6.toString());
        return false;
    L9:
        r1 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    private boolean stopRecording() {
        Logging.d("WebRtcAudioRecord", "stopRecording");
        if (this.audioThread == null) goto L5;
        boolean r1 = true;
    L6:
        assertTrue(r1);
        this.audioThread.stopThread();
        if (ThreadUtils.joinUninterruptibly(this.audioThread, 2000) == true) goto L9;
        Logging.e("WebRtcAudioRecord", "Join of AudioRecordJavaThread timed out");
        WebRtcAudioUtils.logAudioState("WebRtcAudioRecord");
    L9:
        this.audioThread = null;
        WebRtcAudioEffects r0 = this.effects;
        if (r0 == null) goto L12;
        r0.release();
    L12:
        releaseAudioResources();
        return true;
    L5:
        r1 = false;
        goto L6
    }
}
