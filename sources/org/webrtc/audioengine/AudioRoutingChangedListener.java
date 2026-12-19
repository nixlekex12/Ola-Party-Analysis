package org.webrtc.audioengine;

import android.annotation.TargetApi;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import com.applovin.impl.sdk.j1;
import com.google.android.gms.internal.ads.w1;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes12.dex */
@TargetApi(24)
public class AudioRoutingChangedListener implements AudioRouting.OnRoutingChangedListener {
    public AudioRoutingChangedListener() {
    }

    private String getDeviceTypeStr(int r1) {
        switch(r1) {
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            case 4: goto L22;
            case 5: goto L21;
            case 6: goto L20;
            case 7: goto L19;
            case 8: goto L18;
            case 9: goto L17;
            case 10: goto L16;
            case 11: goto L15;
            case 12: goto L14;
            case 13: goto L13;
            case 14: goto L12;
            case 15: goto L11;
            case 16: goto L10;
            case 17: goto L9;
            case 18: goto L8;
            case 19: goto L7;
            case 20: goto L6;
            case 21: goto L5;
            case 22: goto L4;
            default: goto L3;
        };
    L3:
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L4:
        return "USB_HEADSET";
    L5:
        return "BUS";
    L6:
        return "IP";
    L7:
        return "AUX_LINE";
    L8:
        return "TELEPHONY";
    L9:
        return "TV_TUNER";
    L10:
        return "FM_TUNER";
    L11:
        return "BUILTIN_MIC";
    L12:
        return "FM";
    L13:
        return "DOCK";
    L14:
        return "USB_ACCESSORY";
    L15:
        return "USB_DEVICE";
    L16:
        return "HDMI_ARC";
    L17:
        return "HDMI";
    L18:
        return "BLUETOOTH_A2DP";
    L19:
        return "BLUETOOTH_SCO";
    L20:
        return "LINE_DIGITAL";
    L21:
        return "LINE_ANALOG";
    L22:
        return "WIRED_HEADPHONES";
    L23:
        return "WIRED_HEADSET";
    L24:
        return "BUILTIN_SPEAKER";
    L25:
        return "BUILTIN_EARPIECE";
    }

    public void onRoutingChanged(AudioRouting r3) {
        if (r3 == null) goto L7;
        AudioDeviceInfo r4 = w1.a(r3);
        if (r4 == null) goto L8;
        AudioManagerAndroid.doLog("[AudioRoutingChangedListener] on routing changed, routed device type: " + j1.a(r4) + "(" + getDeviceTypeStr(j1.a(r4)) + ")");
        return;
    L8:
        return;
    }
}
