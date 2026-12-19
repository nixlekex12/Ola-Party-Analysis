package com.iab.omid.library.applovin.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import com.iab.omid.library.applovin.adsession.DeviceCategory;
import com.iab.omid.library.applovin.adsession.OutputDeviceStatus;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static OutputDeviceStatus a;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r2, Intent r3) {
            if (r3.getAction() != "android.media.action.HDMI_AUDIO_PLUG") goto L11;
            int r4 = r3.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", -1);
            if (r4 != 0) goto L9;
            OutputDeviceStatus r5 = OutputDeviceStatus.NOT_DETECTED;
        L7:
            e.a(r5);
            return;
        L9:
            if (r4 != 1) goto L13;
            r5 = OutputDeviceStatus.UNKNOWN;
            goto L7
        L13:
            return;
        }
    }

    static {
        a = OutputDeviceStatus.UNKNOWN;
    }

    public static OutputDeviceStatus a() {
        if (com.iab.omid.library.applovin.utils.a.a() == DeviceCategory.CTV) goto L7;
        return OutputDeviceStatus.UNKNOWN;
    L7:
        return a;
    }

    static /* synthetic */ OutputDeviceStatus a(OutputDeviceStatus r0) {
        a = r0;
        return r0;
    }

    public static void a(@NonNull Context r2) {
        IntentFilter r0 = new IntentFilter("android.media.action.HDMI_AUDIO_PLUG");
        r2.registerReceiver(new a(), r0);
    }
}
