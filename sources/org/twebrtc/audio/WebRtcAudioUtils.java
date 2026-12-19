package org.twebrtc.audio;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.applovin.impl.hx;
import com.applovin.impl.sdk.i1;
import com.applovin.impl.sdk.j1;
import java.util.Arrays;
import org.twebrtc.Logging;

/* JADX INFO: loaded from: classes12.dex */
public final class WebRtcAudioUtils {
    public WebRtcAudioUtils() {
    }

    @TargetApi(24)
    public static String audioEncodingToString(int r2) {
        if (r2 != 0) goto L4;
        return "INVALID";
    L4:
        switch(r2) {
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L13;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L7;
            default: goto L6;
        };
    L7:
        return "MP3";
    L9:
        return "DTS_HD";
    L11:
        return "DTS";
    L13:
        return "AC3";
    L14:
        return "PCM_FLOAT";
    L16:
        return "PCM_8BIT";
    L18:
        return "PCM_16BIT";
    L6:
        return "Invalid encoding: " + r2;
    }

    @TargetApi(24)
    public static String audioSourceToString(int r0) {
        switch(r0) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L19;
            case 3: goto L17;
            case 4: goto L15;
            case 5: goto L13;
            case 6: goto L11;
            case 7: goto L9;
            case 8: goto L3;
            case 9: goto L7;
            case 10: goto L5;
            default: goto L3;
        };
    L3:
        return "INVALID";
    L5:
        return "VOICE_PERFORMANCE";
    L7:
        return "UNPROCESSED";
    L9:
        return "VOICE_COMMUNICATION";
    L11:
        return "VOICE_RECOGNITION";
    L13:
        return "CAMCORDER";
    L15:
        return "VOICE_CALL";
    L17:
        return "VOICE_DOWNLINK";
    L19:
        return "VOICE_UPLINK";
    L21:
        return "MIC";
    L23:
        return "DEFAULT";
    }

    public static String channelMaskToString(int r1) {
        if (r1 != 12) goto L5;
        return "IN_STEREO";
    L5:
        if (r1 == 16) goto L8;
        return "INVALID";
    L8:
        return "IN_MONO";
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

    public static String getThreadInfo() {
        StringBuilder r0 = com.android.tools.r8.a.a("@[name=");
        r0.append(Thread.currentThread().getName());
        r0.append(", id=");
        r0.append(Thread.currentThread().getId());
        r0.append("]");
        return r0.toString();
    }

    public static boolean hasMicrophone(Context r1) {
        return r1.getPackageManager().hasSystemFeature("android.hardware.microphone");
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

    public static void logAudioState(String r0, Context r1, AudioManager r2) {
        logDeviceInfo(r0);
        logAudioStateBasic(r0, r1, r2);
        logAudioStateVolume(r0, r2);
        logAudioDeviceInfo(r0, r2);
    }

    public static void logAudioStateBasic(String r2, Context r3, AudioManager r4) {
        StringBuilder r0 = com.android.tools.r8.a.a("Audio State: audio mode: ");
        r0.append(modeToString(r4.getMode()));
        r0.append(", has mic: ");
        r0.append(hasMicrophone(r3));
        r0.append(", mic muted: ");
        r0.append(r4.isMicrophoneMute());
        r0.append(", music active: ");
        r0.append(r4.isMusicActive());
        r0.append(", speakerphone: ");
        r0.append(r4.isSpeakerphoneOn());
        r0.append(", BT SCO: ");
        r0.append(r4.isBluetoothScoOn());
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
        StringBuilder r6 = com.android.tools.r8.a.a("  ");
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
        StringBuilder r0 = com.android.tools.r8.a.a("Android SDK: ");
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
}
