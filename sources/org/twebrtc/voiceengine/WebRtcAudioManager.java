package org.twebrtc.voiceengine;

import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.os.Build;
import androidx.annotation.Nullable;
import com.android.tools.r8.a;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.hook.h;
import java.util.Timer;
import java.util.TimerTask;
import org.twebrtc.ContextUtils;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcAudioManager {
    public static boolean blacklistDeviceForOpenSLESUsage;
    public static boolean blacklistDeviceForOpenSLESUsageIsOverridden;
    public static boolean useStereoInput;
    public static boolean useStereoOutput;
    public boolean aAudio;
    public final AudioManager audioManager;
    public boolean hardwareAEC;
    public boolean hardwareAGC;
    public boolean hardwareNS;
    public boolean initialized;
    public int inputBufferSize;
    public int inputChannels;
    public boolean lowLatencyInput;
    public boolean lowLatencyOutput;
    public final long nativeAudioManager;
    public int nativeChannels;
    public int nativeSampleRate;
    public int outputBufferSize;
    public int outputChannels;
    public boolean proAudio;
    public int sampleRate;
    public final VolumeLogger volumeLogger;

    public static class VolumeLogger {
        public final AudioManager audioManager;

        @Nullable
        public Timer timer;

        public class LogVolumeTask extends TimerTask {
            public final int maxRingVolume;
            public final int maxVoiceCallVolume;
            public final /* synthetic */ VolumeLogger this$0;

            public LogVolumeTask(VolumeLogger r1, int r2, int r3) {
                this.this$0 = r1;
                this.maxRingVolume = r2;
                this.maxVoiceCallVolume = r3;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                int r0 = VolumeLogger.access$000(this.this$0).getMode();
                if (r0 != 1) goto L7;
                StringBuilder r1 = a.a("STREAM_RING stream volume: ");
                r1.append(VolumeLogger.access$000(this.this$0).getStreamVolume(2));
                r1.append(" (max=");
                int r3 = this.maxRingVolume;
            L5:
                r1.append(r3);
                r1.append(")");
                Logging.d("WebRtcAudioManager", r1.toString());
                return;
            L7:
                if (r0 != 3) goto L10;
                r1 = a.a("VOICE_CALL stream volume: ");
                r1.append(VolumeLogger.access$000(this.this$0).getStreamVolume(0));
                r1.append(" (max=");
                r3 = this.maxVoiceCallVolume;
                goto L5
            }
        }

        public VolumeLogger(AudioManager r1) {
            this.audioManager = r1;
        }

        public static /* synthetic */ AudioManager access$000(VolumeLogger r0) {
            return r0.audioManager;
        }

        public static /* synthetic */ void access$100(VolumeLogger r0) {
            r0.stop();
        }

        private void stop() {
            Timer r0 = this.timer;
            if (r0 == null) goto L6;
            r0.cancel();
            this.timer = null;
            return;
        }

        public void start() {
            h r0 = new h("WebRtcVolumeLevelLoggerThread", "\u200borg.twebrtc.voiceengine.WebRtcAudioManager$VolumeLogger", "org.twebrtc.voiceengine.WebRtcAudioManager$VolumeLogger#start");
            this.timer = r0;
            r0.schedule(new LogVolumeTask(this, this.audioManager.getStreamMaxVolume(2), this.audioManager.getStreamMaxVolume(0)), 0, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        }
    }

    public WebRtcAudioManager(long r18) {
        StringBuilder r0 = a.a("ctor");
        r0.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("WebRtcAudioManager", r0.toString());
        this.nativeAudioManager = r18;
        AudioManager r1 = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
        this.audioManager = r1;
        this.volumeLogger = new VolumeLogger(r1);
        storeAudioParameters();
        nativeCacheAudioParameters(this.sampleRate, this.outputChannels, this.inputChannels, this.hardwareAEC, this.hardwareAGC, this.hardwareNS, this.lowLatencyOutput, this.lowLatencyInput, this.proAudio, this.aAudio, this.outputBufferSize, this.inputBufferSize, r18);
        WebRtcAudioUtils.logAudioState("WebRtcAudioManager");
    }

    public static void assertTrue(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new AssertionError("Expected condition to be true");
    }

    private void dispose() {
        StringBuilder r0 = a.a("dispose");
        r0.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("WebRtcAudioManager", r0.toString());
        if (this.initialized == true) goto L5;
        return;
    L5:
        VolumeLogger.access$100(this.volumeLogger);
    }

    private int getLowLatencyInputFramesPerBuffer() {
        assertTrue(isLowLatencyInputSupported());
        return getLowLatencyOutputFramesPerBuffer();
    }

    private int getLowLatencyOutputFramesPerBuffer() {
        assertTrue(isLowLatencyOutputSupported());
        String r0 = this.audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (r0 != null) goto L6;
        return 256;
    L6:
        return Integer.parseInt(r0);
    }

    public static int getMinInputFrameSize(int r2, int r3) {
        int r0 = r3 * 2;
        if (r3 != 1) goto L5;
        int r4 = 16;
    L7:
        return AudioRecord.getMinBufferSize(r2, r4, 2) / r0;
    L5:
        r4 = 12;
        goto L7
    }

    public static int getMinOutputFrameSize(int r2, int r3) {
        int r0 = r3 * 2;
        if (r3 != 1) goto L5;
        int r4 = 4;
    L7:
        return AudioTrack.getMinBufferSize(r2, r4, 2) / r0;
    L5:
        r4 = 12;
        goto L7
    }

    private int getNativeOutputSampleRate() {
        if (WebRtcAudioUtils.runningOnEmulator() == false) goto L7;
        Logging.d("WebRtcAudioManager", "Running emulator, overriding sample rate to 8 kHz.");
        return JosStatusCodes.RTN_CODE_COMMON_ERROR;
    L7:
        if (WebRtcAudioUtils.isDefaultSampleRateOverridden() == false) goto L10;
        StringBuilder r0 = a.a("Default sample rate is overriden to ");
        r0.append(WebRtcAudioUtils.getDefaultSampleRateHz());
        r0.append(" Hz");
        Logging.d("WebRtcAudioManager", r0.toString());
        return WebRtcAudioUtils.getDefaultSampleRateHz();
    L10:
        int r1 = getSampleRateForApiLevel();
        Logging.d("WebRtcAudioManager", "Sample rate is set to " + r1 + " Hz");
        return r1;
    }

    private int getSampleRateForApiLevel() {
        String r0 = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (r0 != null) goto L6;
        return WebRtcAudioUtils.getDefaultSampleRateHz();
    L6:
        return Integer.parseInt(r0);
    }

    public static synchronized boolean getStereoInput() {
        monitor-enter(WebRtcAudioManager.class);
        boolean r1 = useStereoInput;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioManager.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized boolean getStereoOutput() {
        monitor-enter(WebRtcAudioManager.class);
        boolean r1 = useStereoOutput;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioManager.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private boolean hasEarpiece() {
        return ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.telephony");
    }

    private boolean init() {
        StringBuilder r0 = a.a("init");
        r0.append(WebRtcAudioUtils.getThreadInfo());
        Logging.d("WebRtcAudioManager", r0.toString());
        if (this.initialized == false) goto L5;
        return true;
    L5:
        StringBuilder r1 = a.a("audio mode is: ");
        r1.append(WebRtcAudioUtils.modeToString(this.audioManager.getMode()));
        Logging.d("WebRtcAudioManager", r1.toString());
        this.initialized = true;
        this.volumeLogger.start();
        return true;
    }

    private boolean isAAudioSupported() {
        Logging.w("WebRtcAudioManager", "AAudio support is currently disabled on all devices!");
        return false;
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return WebRtcAudioEffects.canUseAcousticEchoCanceler();
    }

    private boolean isCommunicationModeEnabled() {
        if (this.audioManager.getMode() != 3) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean isDeviceBlacklistedForOpenSLESUsage() {
        if (blacklistDeviceForOpenSLESUsageIsOverridden == false) goto L5;
        boolean r0 = blacklistDeviceForOpenSLESUsage;
    L6:
        if (r0 == false) goto L8;
        Logging.d("WebRtcAudioManager", Build.MODEL + " is blacklisted for OpenSL ES usage!");
    L8:
        return r0;
    L5:
        r0 = WebRtcAudioUtils.deviceIsBlacklistedForOpenSLESUsage();
        goto L6
    }

    private boolean isLowLatencyOutputSupported() {
        return ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    public static boolean isNoiseSuppressorSupported() {
        return WebRtcAudioEffects.canUseNoiseSuppressor();
    }

    private boolean isProAudioSupported() {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
    L7:
        return false;
    L5:
        if (ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.audio.pro") == false) goto L7;
        return true;
    }

    private native void nativeCacheAudioParameters(int r1, int r2, int r3, boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, int r11, int r12, long r13);

    public static synchronized void setBlacklistDeviceForOpenSLESUsage(boolean r2) {
        monitor-enter(WebRtcAudioManager.class);
        blacklistDeviceForOpenSLESUsageIsOverridden = true;     // Catch: Throwable -> L8
        blacklistDeviceForOpenSLESUsage = r2;     // Catch: Throwable -> L8
        monitor-exit(WebRtcAudioManager.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void setStereoInput(boolean r3) {
        monitor-enter(WebRtcAudioManager.class);
        Logging.w("WebRtcAudioManager", "Overriding default input behavior: setStereoInput(" + r3 + ')');     // Catch: Throwable -> L7
        useStereoInput = r3;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioManager.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void setStereoOutput(boolean r3) {
        monitor-enter(WebRtcAudioManager.class);
        Logging.w("WebRtcAudioManager", "Overriding default output behavior: setStereoOutput(" + r3 + ')');     // Catch: Throwable -> L7
        useStereoOutput = r3;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioManager.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void storeAudioParameters() {
        int r1 = 2;
        if (getStereoOutput() == false) goto L5;
        int r0 = 2;
    L6:
        this.outputChannels = r0;
        if (getStereoInput() == true) goto L10;
        r1 = 1;
    L10:
        this.inputChannels = r1;
        this.sampleRate = getNativeOutputSampleRate();
        this.hardwareAEC = isAcousticEchoCancelerSupported();
        this.hardwareAGC = false;
        this.hardwareNS = isNoiseSuppressorSupported();
        this.lowLatencyOutput = isLowLatencyOutputSupported();
        this.lowLatencyInput = isLowLatencyInputSupported();
        this.proAudio = isProAudioSupported();
        this.aAudio = isAAudioSupported();
        if (this.lowLatencyOutput == false) goto L13;
        int r2 = getLowLatencyOutputFramesPerBuffer();
    L14:
        this.outputBufferSize = r2;
        if (this.lowLatencyInput == false) goto L17;
        int r3 = getLowLatencyInputFramesPerBuffer();
    L18:
        this.inputBufferSize = r3;
        return;
    L17:
        r3 = getMinInputFrameSize(this.sampleRate, this.inputChannels);
        goto L18
    L13:
        r2 = getMinOutputFrameSize(this.sampleRate, this.outputChannels);
        goto L14
    L5:
        r0 = 1;
        goto L6
    }

    public boolean isLowLatencyInputSupported() {
        return isLowLatencyOutputSupported();
    }
}
