package org.twebrtc.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;
import java.util.concurrent.ScheduledExecutorService;
import org.twebrtc.JniCommon;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes12.dex */
public class JavaAudioDeviceModule implements AudioDeviceModule {
    public final WebRtcAudioRecord audioInput;
    public final AudioManager audioManager;
    public final WebRtcAudioTrack audioOutput;
    public final Context context;
    public final int inputSampleRate;
    public long nativeAudioDeviceModule;
    public final Object nativeLock;
    public final int outputSampleRate;
    public final boolean useStereoInput;
    public final boolean useStereoOutput;

    /* JADX INFO: renamed from: org.twebrtc.audio.JavaAudioDeviceModule$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
    }

    public interface AudioRecordErrorCallback {
        void onWebRtcAudioRecordError(String r1);

        void onWebRtcAudioRecordInitError(String r1);

        void onWebRtcAudioRecordStartError(AudioRecordStartErrorCode r1, String r2);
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

    public interface AudioRecordStateCallback {
        void onWebRtcAudioRecordStart();

        void onWebRtcAudioRecordStop();
    }

    public static class AudioSamples {
        public final int audioFormat;
        public final int channelCount;
        public final byte[] data;
        public final int sampleRate;

        public AudioSamples(int r1, int r2, int r3, byte[] r4) {
            this.audioFormat = r1;
            this.channelCount = r2;
            this.sampleRate = r3;
            this.data = r4;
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

    public interface AudioTrackErrorCallback {
        void onWebRtcAudioTrackError(String r1);

        void onWebRtcAudioTrackInitError(String r1);

        void onWebRtcAudioTrackStartError(AudioTrackStartErrorCode r1, String r2);
    }

    public static final enum AudioTrackStartErrorCode extends Enum<AudioTrackStartErrorCode> {
        public static final /* synthetic */ AudioTrackStartErrorCode[] $VALUES = null;
        public static final AudioTrackStartErrorCode AUDIO_TRACK_START_EXCEPTION = null;
        public static final AudioTrackStartErrorCode AUDIO_TRACK_START_STATE_MISMATCH = null;

        static {
            AudioTrackStartErrorCode r0 = new AudioTrackStartErrorCode("AUDIO_TRACK_START_EXCEPTION", 0);
            AUDIO_TRACK_START_EXCEPTION = r0;
            AudioTrackStartErrorCode r1 = new AudioTrackStartErrorCode("AUDIO_TRACK_START_STATE_MISMATCH", 1);
            AUDIO_TRACK_START_STATE_MISMATCH = r1;
            $VALUES = new AudioTrackStartErrorCode[]{r0, r1};
        }

        public AudioTrackStartErrorCode(String r1, int r2) {
            super(r1, r2);
        }

        public static AudioTrackStartErrorCode valueOf(String r1) {
            return (AudioTrackStartErrorCode) Enum.valueOf(AudioTrackStartErrorCode.class, r1);
        }

        public static AudioTrackStartErrorCode[] values() {
            return (AudioTrackStartErrorCode[]) $VALUES.clone();
        }
    }

    public interface AudioTrackStateCallback {
        void onWebRtcAudioTrackStart();

        void onWebRtcAudioTrackStop();
    }

    public static class Builder {
        public AudioAttributes audioAttributes;
        public int audioFormat;
        public final AudioManager audioManager;
        public AudioRecordErrorCallback audioRecordErrorCallback;
        public AudioRecordStateCallback audioRecordStateCallback;
        public int audioSource;
        public AudioTrackErrorCallback audioTrackErrorCallback;
        public AudioTrackStateCallback audioTrackStateCallback;
        public final Context context;
        public boolean enableCustomAudioCapture;
        public boolean enableVolumeLogger;
        public int inputSampleRate;
        public int outputSampleRate;
        public SamplesReadyCallback samplesReadyCallback;
        public ScheduledExecutorService scheduler;
        public boolean useHardwareAcousticEchoCanceler;
        public boolean useHardwareNoiseSuppressor;
        public boolean useLowLatency;
        public boolean useStereoInput;
        public boolean useStereoOutput;

        public Builder(Context r2) {
            this.audioSource = 7;
            this.audioFormat = 2;
            this.useHardwareAcousticEchoCanceler = JavaAudioDeviceModule.isBuiltInAcousticEchoCancelerSupported();
            this.useHardwareNoiseSuppressor = JavaAudioDeviceModule.isBuiltInNoiseSuppressorSupported();
            this.context = r2;
            AudioManager r3 = (AudioManager) r2.getSystemService("audio");
            this.audioManager = r3;
            this.inputSampleRate = WebRtcAudioManager.getSampleRate(r3);
            this.outputSampleRate = WebRtcAudioManager.getSampleRate(r3);
            this.useLowLatency = false;
            this.enableVolumeLogger = true;
        }

        public /* synthetic */ Builder(Context r1, AnonymousClass1 r2) {
            this(r1);
        }

        public JavaAudioDeviceModule createAudioDeviceModule() {
            Logging.d("JavaAudioDeviceModule", "createAudioDeviceModule");
            if (this.useHardwareNoiseSuppressor == false) goto L7;
            String r2 = "HW NS will be used.";
        L5:
            Logging.d("JavaAudioDeviceModule", r2);
            if (this.useHardwareAcousticEchoCanceler == false) goto L15;
            String r3 = "HW AEC will be used.";
        L13:
            Logging.d("JavaAudioDeviceModule", r3);
            if (this.useLowLatency == true) goto L21;
        L23:
            ScheduledExecutorService r1 = this.scheduler;
            if (r1 != null) goto L26;
            r1 = WebRtcAudioRecord.newDefaultScheduler();
        L26:
            Context r4 = this.context;
            WebRtcAudioRecord r5 = new WebRtcAudioRecord(r4, r1, this.audioManager, this.audioSource, this.audioFormat, this.audioRecordErrorCallback, this.audioRecordStateCallback, this.samplesReadyCallback, this.useHardwareAcousticEchoCanceler, this.useHardwareNoiseSuppressor, this.enableCustomAudioCapture);
            WebRtcAudioTrack r9 = new WebRtcAudioTrack(this.context, this.audioManager, this.audioAttributes, this.audioTrackErrorCallback, this.audioTrackStateCallback, this.useLowLatency, this.enableVolumeLogger);
            return new JavaAudioDeviceModule(this.context, this.audioManager, r5, r9, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput, null);
        L21:
            if (Build.VERSION.SDK_INT < 26) goto L23;
            Logging.d("JavaAudioDeviceModule", "Low latency mode will be used.");
            goto L23
        L15:
            if (JavaAudioDeviceModule.isBuiltInAcousticEchoCancelerSupported() == false) goto L17;
            Logging.d("JavaAudioDeviceModule", "Overriding default behavior; now using WebRTC AEC!");
        L17:
            r3 = "HW AEC will not be used.";
            goto L13
        L7:
            if (JavaAudioDeviceModule.isBuiltInNoiseSuppressorSupported() == false) goto L9;
            Logging.d("JavaAudioDeviceModule", "Overriding default behavior; now using WebRTC NS!");
        L9:
            r2 = "HW NS will not be used.";
            goto L5
        }

        public Builder setAudioAttributes(AudioAttributes r1) {
            this.audioAttributes = r1;
            return this;
        }

        public Builder setAudioFormat(int r1) {
            this.audioFormat = r1;
            return this;
        }

        public Builder setAudioRecordErrorCallback(AudioRecordErrorCallback r1) {
            this.audioRecordErrorCallback = r1;
            return this;
        }

        public Builder setAudioRecordStateCallback(AudioRecordStateCallback r1) {
            this.audioRecordStateCallback = r1;
            return this;
        }

        public Builder setAudioSource(int r1) {
            this.audioSource = r1;
            return this;
        }

        public Builder setAudioTrackErrorCallback(AudioTrackErrorCallback r1) {
            this.audioTrackErrorCallback = r1;
            return this;
        }

        public Builder setAudioTrackStateCallback(AudioTrackStateCallback r1) {
            this.audioTrackStateCallback = r1;
            return this;
        }

        public Builder setEnableCustomAudioCapture(boolean r1) {
            this.enableCustomAudioCapture = r1;
            return this;
        }

        public Builder setEnableVolumeLogger(boolean r1) {
            this.enableVolumeLogger = r1;
            return this;
        }

        public Builder setInputSampleRate(int r3) {
            Logging.d("JavaAudioDeviceModule", "Input sample rate overridden to: " + r3);
            this.inputSampleRate = r3;
            return this;
        }

        public Builder setOutputSampleRate(int r3) {
            Logging.d("JavaAudioDeviceModule", "Output sample rate overridden to: " + r3);
            this.outputSampleRate = r3;
            return this;
        }

        public Builder setSampleRate(int r3) {
            Logging.d("JavaAudioDeviceModule", "Input/Output sample rate overridden to: " + r3);
            this.inputSampleRate = r3;
            this.outputSampleRate = r3;
            return this;
        }

        public Builder setSamplesReadyCallback(SamplesReadyCallback r1) {
            this.samplesReadyCallback = r1;
            return this;
        }

        public Builder setScheduler(ScheduledExecutorService r1) {
            this.scheduler = r1;
            return this;
        }

        public Builder setUseHardwareAcousticEchoCanceler(boolean r2) {
            if (r2 == true) goto L4;
        L6:
            this.useHardwareAcousticEchoCanceler = r2;
            return this;
        L4:
            if (JavaAudioDeviceModule.isBuiltInAcousticEchoCancelerSupported() == true) goto L6;
            Logging.e("JavaAudioDeviceModule", "HW AEC not supported");
            r2 = false;
            goto L6
        }

        public Builder setUseHardwareNoiseSuppressor(boolean r2) {
            if (r2 == true) goto L4;
        L6:
            this.useHardwareNoiseSuppressor = r2;
            return this;
        L4:
            if (JavaAudioDeviceModule.isBuiltInNoiseSuppressorSupported() == true) goto L6;
            Logging.e("JavaAudioDeviceModule", "HW NS not supported");
            r2 = false;
            goto L6
        }

        public Builder setUseLowLatency(boolean r1) {
            this.useLowLatency = r1;
            return this;
        }

        public Builder setUseStereoInput(boolean r1) {
            this.useStereoInput = r1;
            return this;
        }

        public Builder setUseStereoOutput(boolean r1) {
            this.useStereoOutput = r1;
            return this;
        }
    }

    public interface SamplesReadyCallback {
        void onWebRtcAudioRecordSamplesReady(AudioSamples r1);
    }

    public JavaAudioDeviceModule(Context r2, AudioManager r3, WebRtcAudioRecord r4, WebRtcAudioTrack r5, int r6, int r7, boolean r8, boolean r9) {
        this.nativeLock = new Object();
        this.context = r2;
        this.audioManager = r3;
        this.audioInput = r4;
        this.audioOutput = r5;
        this.inputSampleRate = r6;
        this.outputSampleRate = r7;
        this.useStereoInput = r8;
        this.useStereoOutput = r9;
    }

    public /* synthetic */ JavaAudioDeviceModule(Context r1, AudioManager r2, WebRtcAudioRecord r3, WebRtcAudioTrack r4, int r5, int r6, boolean r7, boolean r8, AnonymousClass1 r9) {
        this(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public static Builder builder(Context r2) {
        return new Builder(r2, null);
    }

    public static boolean isBuiltInAcousticEchoCancelerSupported() {
        return WebRtcAudioEffects.isAcousticEchoCancelerSupported();
    }

    public static boolean isBuiltInNoiseSuppressorSupported() {
        return WebRtcAudioEffects.isNoiseSuppressorSupported();
    }

    public static native long nativeCreateAudioDeviceModule(Context r0, AudioManager r1, WebRtcAudioRecord r2, WebRtcAudioTrack r3, int r4, int r5, boolean r6, boolean r7);

    @Override // org.twebrtc.audio.AudioDeviceModule
    public long getNativeAudioDeviceModulePointer() {
        Object r0 = this.nativeLock;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.nativeAudioDeviceModule != 0) goto L7;
        this.nativeAudioDeviceModule = nativeCreateAudioDeviceModule(this.context, this.audioManager, this.audioInput, this.audioOutput, this.inputSampleRate, this.outputSampleRate, this.useStereoInput, this.useStereoOutput);     // Catch: Throwable -> L10
    L7:
        long r1 = this.nativeAudioDeviceModule;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    }

    @Override // org.twebrtc.audio.AudioDeviceModule
    public void release() {
        Object r0 = this.nativeLock;
        monitor-enter(r0);
        long r1 = this.nativeAudioDeviceModule;     // Catch: Throwable -> L9
        if (r1 == 0) goto L7;
        JniCommon.nativeReleaseRef(r1);     // Catch: Throwable -> L9
        this.nativeAudioDeviceModule = 0;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void sendCustomAudioData(ByteBuffer r2, long r3) {
        this.audioInput.sendCustomAudioData(r2, r3);
    }

    @Override // org.twebrtc.audio.AudioDeviceModule
    public void setMicrophoneMute(boolean r3) {
        Logging.d("JavaAudioDeviceModule", "setMicrophoneMute: " + r3);
        this.audioInput.setMicrophoneMute(r3);
    }

    @RequiresApi
    public void setPreferredInputDevice(AudioDeviceInfo r3) {
        Logging.d("JavaAudioDeviceModule", "setPreferredInputDevice: " + r3);
        this.audioInput.setPreferredDevice(r3);
    }

    @Override // org.twebrtc.audio.AudioDeviceModule
    public void setSpeakerMute(boolean r3) {
        Logging.d("JavaAudioDeviceModule", "setSpeakerMute: " + r3);
        this.audioOutput.setSpeakerMute(r3);
    }
}
