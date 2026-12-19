package com.google.android.gms.internal.consent_sdk;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zzct {
    public static boolean zza(boolean r2) {
        if (Build.VERSION.SDK_INT < 31) goto L16;
        String r3 = Build.FINGERPRINT;
        if (r3.contains("generic") == false) goto L7;
        return true;
    L7:
        if (r3.contains("emulator") == false) goto L9;
        return true;
    L9:
        if (Build.HARDWARE.contains("ranchu") == true) goto L18;
        return false;
    L18:
        return true;
    L16:
        return Build.DEVICE.startsWith("generic");
    }
}
