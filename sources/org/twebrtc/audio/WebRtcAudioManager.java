package org.twebrtc.audio;

import android.content.Context;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import org.twebrtc.CalledByNative;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes12.dex */
public class WebRtcAudioManager {
    public WebRtcAudioManager() {
    }

    @CalledByNative
    public static AudioManager getAudioManager(Context r1) {
        return (AudioManager) r1.getSystemService("audio");
    }

    @CalledByNative
    public static int getInputBufferSize(Context r0, AudioManager r1, int r2, int r3) {
        if (isLowLatencyInputSupported(r0) == false) goto L6;
        return getLowLatencyFramesPerBuffer(r1);
    L6:
        return getMinInputFrameSize(r2, r3);
    }

    public static int getLowLatencyFramesPerBuffer(AudioManager r1) {
        String r2 = r1.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
        if (r2 != null) goto L6;
        return 256;
    L6:
        return Integer.parseInt(r2);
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

    @CalledByNative
    public static int getOutputBufferSize(Context r0, AudioManager r1, int r2, int r3) {
        if (isLowLatencyOutputSupported(r0) == false) goto L6;
        return getLowLatencyFramesPerBuffer(r1);
    L6:
        return getMinOutputFrameSize(r2, r3);
    }

    @CalledByNative
    public static int getSampleRate(AudioManager r3) {
        if (WebRtcAudioUtils.runningOnEmulator() == false) goto L6;
        Logging.d("WebRtcAudioManagerExternal", "Running emulator, overriding sample rate to 8 kHz.");
        return JosStatusCodes.RTN_CODE_COMMON_ERROR;
    L6:
        int r4 = getSampleRateForApiLevel(r3);
        Logging.d("WebRtcAudioManagerExternal", "Sample rate is set to " + r4 + " Hz");
        return r4;
    }

    public static int getSampleRateForApiLevel(AudioManager r1) {
        String r2 = r1.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (r2 != null) goto L6;
        return 16000;
    L6:
        return Integer.parseInt(r2);
    }

    public static boolean isLowLatencyInputSupported(Context r0) {
        return isLowLatencyOutputSupported(r0);
    }

    public static boolean isLowLatencyOutputSupported(Context r1) {
        return r1.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }
}
