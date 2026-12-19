package org.twebrtc.voiceengine;

import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.android.tools.r8.a;
import com.applovin.impl.hx;
import com.applovin.impl.sdk.i1;
import com.applovin.impl.sdk.j1;
import java.util.Arrays;
import java.util.List;
import org.twebrtc.ContextUtils;
import org.twebrtc.Logging;
import org.twebrtc.audio.a0;
import org.twebrtc.audio.b0;
import org.twebrtc.audio.c0;
import org.twebrtc.audio.e;
import org.twebrtc.audio.m;

/* JADX INFO: loaded from: classes12.dex */
public final class WebRtcAudioUtils {
    public static final String[] BLACKLISTED_AEC_MODELS = null;
    public static final String[] BLACKLISTED_NS_MODELS = null;
    public static final String[] BLACKLISTED_OPEN_SL_ES_MODELS = null;
    public static int defaultSampleRateHz = 16000;
    public static boolean isDefaultSampleRateOverridden;
    public static boolean useWebRtcBasedAcousticEchoCanceler;
    public static boolean useWebRtcBasedNoiseSuppressor;

    static {
        BLACKLISTED_OPEN_SL_ES_MODELS = new String[0];
        BLACKLISTED_AEC_MODELS = new String[0];
        BLACKLISTED_NS_MODELS = new String[0];
    }

    public WebRtcAudioUtils() {
    }

    public static boolean deviceIsBlacklistedForOpenSLESUsage() {
        return Arrays.asList(BLACKLISTED_OPEN_SL_ES_MODELS).contains(Build.MODEL);
    }

    public static String deviceTypeToString(int r0) {
        switch(r0) {
            case 1: goto L47;
            case 2: goto L45;
            case 3: goto L43;
            case 4: goto L41;
            case 5: goto L39;
            case 6: goto L37;
            case 7: goto L35;
            case 8: goto L33;
            case 9: goto L31;
            case 10: goto L29;
            case 11: goto L27;
            case 12: goto L25;
            case 13: goto L23;
            case 14: goto L21;
            case 15: goto L19;
            case 16: goto L17;
            case 17: goto L15;
            case 18: goto L13;
            case 19: goto L11;
            case 20: goto L9;
            case 21: goto L7;
            case 22: goto L5;
            default: goto L3;
        };
    L3:
        return "TYPE_UNKNOWN";
    L5:
        return "TYPE_USB_HEADSET";
    L7:
        return "TYPE_BUS";
    L9:
        return "TYPE_IP";
    L11:
        return "TYPE_AUX_LINE";
    L13:
        return "TYPE_TELEPHONY";
    L15:
        return "TYPE_TV_TUNER";
    L17:
        return "TYPE_FM_TUNER";
    L19:
        return "TYPE_BUILTIN_MIC";
    L21:
        return "TYPE_FM";
    L23:
        return "TYPE_DOCK";
    L25:
        return "TYPE_USB_ACCESSORY";
    L27:
        return "TYPE_USB_DEVICE";
    L29:
        return "TYPE_HDMI_ARC";
    L31:
        return "TYPE_HDMI";
    L33:
        return "TYPE_BLUETOOTH_A2DP";
    L35:
        return "TYPE_BLUETOOTH_SCO";
    L37:
        return "TYPE_LINE_DIGITAL";
    L39:
        return "TYPE_LINE_ANALOG";
    L41:
        return "TYPE_WIRED_HEADPHONES";
    L43:
        return "TYPE_WIRED_HEADSET";
    L45:
        return "TYPE_BUILTIN_SPEAKER";
    L47:
        return "TYPE_BUILTIN_EARPIECE";
    }

    public static List<String> getBlackListedModelsForAecUsage() {
        return Arrays.asList(BLACKLISTED_AEC_MODELS);
    }

    public static List<String> getBlackListedModelsForNsUsage() {
        return Arrays.asList(BLACKLISTED_NS_MODELS);
    }

    public static synchronized int getDefaultSampleRateHz() {
        monitor-enter(WebRtcAudioUtils.class);
        int r1 = defaultSampleRateHz;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioUtils.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static String getThreadInfo() {
        StringBuilder r0 = a.a("@[name=");
        r0.append(Thread.currentThread().getName());
        r0.append(", id=");
        r0.append(Thread.currentThread().getId());
        r0.append("]");
        return r0.toString();
    }

    public static boolean hasMicrophone() {
        return ContextUtils.getApplicationContext().getPackageManager().hasSystemFeature("android.hardware.microphone");
    }

    public static boolean isAcousticEchoCancelerSupported() {
        return WebRtcAudioEffects.canUseAcousticEchoCanceler();
    }

    public static boolean isAutomaticGainControlSupported() {
        return false;
    }

    public static synchronized boolean isDefaultSampleRateOverridden() {
        monitor-enter(WebRtcAudioUtils.class);
        boolean r1 = isDefaultSampleRateOverridden;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioUtils.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static boolean isNoiseSuppressorSupported() {
        return WebRtcAudioEffects.canUseNoiseSuppressor();
    }

    public static void logAudioDeviceInfo(String r6, AudioManager r7) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return;
    L5:
        AudioDeviceInfo[] r8 = i1.a(r7, 3);
        if (r8.length != 0) goto L8;
        return;
    L8:
        Logging.d(r6, "Audio Devices: ");
        int r0 = r8.length;
        int r1 = 0;
    L9:
        if (r1 >= r0) goto L24;
        AudioDeviceInfo r2 = r8[r1];
        StringBuilder r3 = new StringBuilder();
        r3.append("  ");
        r3.append(deviceTypeToString(j1.a(r2)));
        if (e.a(r2) == false) goto L13;
        String r4 = "(in): ";
    L14:
        r3.append(r4);
        if (a0.a(r2).length <= 0) goto L18;
        r3.append("channels=");
        r3.append(Arrays.toString(a0.a(r2)));
        r3.append(", ");
    L18:
        if (b0.a(r2).length <= 0) goto L21;
        r3.append("encodings=");
        r3.append(Arrays.toString(b0.a(r2)));
        r3.append(", ");
    L21:
        if (c0.a(r2).length <= 0) goto L23;
        r3.append("sample rates=");
        r3.append(Arrays.toString(c0.a(r2)));
        r3.append(", ");
    L23:
        r3.append("id=");
        r3.append(m.a(r2));
        Logging.d(r6, r3.toString());
        r1 = r1 + 1;
        goto L9
    L13:
        r4 = "(out): ";
        goto L14
    }

    public static void logAudioState(String r2) {
        logDeviceInfo(r2);
        AudioManager r0 = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");
        logAudioStateBasic(r2, r0);
        logAudioStateVolume(r2, r0);
        logAudioDeviceInfo(r2, r0);
    }

    public static void logAudioStateBasic(String r2, AudioManager r3) {
        StringBuilder r0 = a.a("Audio State: audio mode: ");
        r0.append(modeToString(r3.getMode()));
        r0.append(", has mic: ");
        r0.append(hasMicrophone());
        r0.append(", mic muted: ");
        r0.append(r3.isMicrophoneMute());
        r0.append(", music active: ");
        r0.append(r3.isMusicActive());
        r0.append(", speakerphone: ");
        r0.append(r3.isSpeakerphoneOn());
        r0.append(", BT SCO: ");
        r0.append(r3.isBluetoothScoOn());
        Logging.d(r2, r0.toString());
    }

    public static void logAudioStateVolume(String r7, AudioManager r8) {
        int[] r1 = {0, 3, 2, 4, 5, 1};
        Logging.d(r7, "Audio State: ");
        boolean r2 = r8.isVolumeFixed();
        Logging.d(r7, "  fixed volume=" + r2);
        if (r2 == true) goto L7;
        int r3 = 0;
    L5:
        if (r3 >= 6) goto L9;
        int r4 = r1[r3];
        StringBuilder r5 = new StringBuilder();
        StringBuilder r6 = a.a("  ");
        r6.append(streamTypeToString(r4));
        r6.append(": ");
        r5.append(r6.toString());
        r5.append("volume=");
        r5.append(r8.getStreamVolume(r4));
        r5.append(", max=");
        r5.append(r8.getStreamMaxVolume(r4));
        logIsStreamMute(r7, r8, r4, r5);
        Logging.d(r7, r5.toString());
        r3 = r3 + 1;
        goto L5
    L9:
        return;
    }

    public static void logDeviceInfo(String r2) {
        StringBuilder r0 = a.a("Android SDK: ");
        r0.append(Build.VERSION.SDK_INT);
        r0.append(", Release: ");
        r0.append(Build.VERSION.RELEASE);
        r0.append(", Brand: ");
        r0.append(Build.BRAND);
        r0.append(", Device: ");
        r0.append(Build.DEVICE);
        r0.append(", Id: ");
        r0.append(Build.ID);
        r0.append(", Hardware: ");
        r0.append(Build.HARDWARE);
        r0.append(", Manufacturer: ");
        r0.append(Build.MANUFACTURER);
        r0.append(", Model: ");
        r0.append(Build.MODEL);
        r0.append(", Product: ");
        r0.append(Build.PRODUCT);
        Logging.d(r2, r0.toString());
    }

    public static void logIsStreamMute(String r1, AudioManager r2, int r3, StringBuilder r4) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        r4.append(", muted=");
        r4.append(hx.a(r2, r3));
        return;
    }

    public static String modeToString(int r1) {
        if (r1 != 0) goto L4;
        return "MODE_NORMAL";
    L4:
        if (r1 != 1) goto L6;
        return "MODE_RINGTONE";
    L6:
        if (r1 != 2) goto L8;
        return "MODE_IN_CALL";
    L8:
        if (r1 == 3) goto L11;
        return "MODE_INVALID";
    L11:
        return "MODE_IN_COMMUNICATION";
    }

    public static boolean runningOnEmulator() {
        if (Build.HARDWARE.equals("goldfish") == true) goto L5;
    L7:
        return false;
    L5:
        if (Build.BRAND.startsWith("generic_") == false) goto L7;
        return true;
    }

    public static synchronized void setDefaultSampleRateHz(int r2) {
        monitor-enter(WebRtcAudioUtils.class);
        isDefaultSampleRateOverridden = true;     // Catch: Throwable -> L8
        defaultSampleRateHz = r2;     // Catch: Throwable -> L8
        monitor-exit(WebRtcAudioUtils.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static synchronized void setWebRtcBasedAcousticEchoCanceler(boolean r1) {
        monitor-enter(WebRtcAudioUtils.class);
        useWebRtcBasedAcousticEchoCanceler = r1;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioUtils.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void setWebRtcBasedAutomaticGainControl(boolean r2) {
        monitor-enter(WebRtcAudioUtils.class);
        Logging.w("WebRtcAudioUtils", "setWebRtcBasedAutomaticGainControl() is deprecated");     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioUtils.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void setWebRtcBasedNoiseSuppressor(boolean r1) {
        monitor-enter(WebRtcAudioUtils.class);
        useWebRtcBasedNoiseSuppressor = r1;     // Catch: Throwable -> L7
        monitor-exit(WebRtcAudioUtils.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static String streamTypeToString(int r1) {
        if (r1 != 0) goto L4;
        return "STREAM_VOICE_CALL";
    L4:
        if (r1 != 1) goto L6;
        return "STREAM_SYSTEM";
    L6:
        if (r1 != 2) goto L8;
        return "STREAM_RING";
    L8:
        if (r1 != 3) goto L10;
        return "STREAM_MUSIC";
    L10:
        if (r1 != 4) goto L12;
        return "STREAM_ALARM";
    L12:
        if (r1 == 5) goto L15;
        return "STREAM_INVALID";
    L15:
        return "STREAM_NOTIFICATION";
    }

    public static synchronized boolean useWebRtcBasedAcousticEchoCanceler() {
        monitor-enter(WebRtcAudioUtils.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (useWebRtcBasedAcousticEchoCanceler == false) goto L7;
        Logging.w("WebRtcAudioUtils", "Overriding default behavior; now using WebRTC AEC!");     // Catch: Throwable -> L10
    L7:
        boolean r1 = useWebRtcBasedAcousticEchoCanceler;     // Catch: Throwable -> L10
        monitor-exit(WebRtcAudioUtils.class);
        return r1;
    }

    public static synchronized boolean useWebRtcBasedAutomaticGainControl() {
        monitor-enter(WebRtcAudioUtils.class);
        monitor-exit(WebRtcAudioUtils.class);
        return true;
    }

    public static synchronized boolean useWebRtcBasedNoiseSuppressor() {
        monitor-enter(WebRtcAudioUtils.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (useWebRtcBasedNoiseSuppressor == false) goto L7;
        Logging.w("WebRtcAudioUtils", "Overriding default behavior; now using WebRTC NS!");     // Catch: Throwable -> L10
    L7:
        boolean r1 = useWebRtcBasedNoiseSuppressor;     // Catch: Throwable -> L10
        monitor-exit(WebRtcAudioUtils.class);
        return r1;
    }
}
