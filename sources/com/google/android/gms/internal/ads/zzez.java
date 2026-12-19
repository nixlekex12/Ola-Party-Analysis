package com.google.android.gms.internal.ads;

import android.content.Context;
import android.opengl.EGL14;

/* JADX INFO: loaded from: classes3.dex */
public final class zzez {
    public static void zza(boolean r0, String r1) throws zzey {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new zzey(r1);
    }

    public static boolean zzb(Context r4) {
        int r0 = zzgd.zza;
        if (r0 >= 24) goto L6;
        return false;
    L6:
        if (r0 < 26) goto L8;
    L11:
        if (r0 >= 26) goto L18;
        if (r4.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance") == true) goto L18;
        return false;
    L18:
        return zzd("EGL_EXT_protected_content");
    L8:
        if ("samsung".equals(zzgd.zzc) == false) goto L10;
        return false;
    L10:
        if ("XT1650".equals(zzgd.zzd) == false) goto L11;
        return false;
    }

    public static boolean zzc() {
        return zzd("EGL_KHR_surfaceless_context");
    }

    private static boolean zzd(String r3) {
        String r1 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
        if (r1 != null) goto L5;
    L8:
        return false;
    L5:
        if (r1.contains(r3) == false) goto L8;
        return true;
    }
}
