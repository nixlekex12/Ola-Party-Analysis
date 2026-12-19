package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.webkit.WebSettings;
import com.google.android.gms.common.GooglePlayServicesUtilLight;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.SharedPreferencesUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class zzck {
    private static zzck zzb;
    String zza;

    static {
    }

    private zzck() {
    }

    public static zzck zza() {
        if (zzb != null) goto L6;
        zzb = new zzck();
    L6:
        return zzb;
    }

    public final void zzb(Context r7) {
        zze.zza("Updating user agent.");
        String r0 = WebSettings.getDefaultUserAgent(r7);
        if (r0.equals(this.zza) == true) goto L13;
        Context r1 = GooglePlayServicesUtilLight.getRemoteContext(r7);
        if (ClientLibraryUtils.isPackageSide() == true) goto L8;
        if (r1 != null) goto L12;
        r1 = null;
    L12:
        this.zza = r0;
    L8:
        String r2 = WebSettings.getDefaultUserAgent(r7);
        SharedPreferences.Editor r3 = r7.getSharedPreferences("admob_user_agent", 0).edit().putString("user_agent", r2);
        if (r1 != null) goto L11;
        r3.apply();
        goto L12
    L11:
        SharedPreferencesUtils.publishWorldReadableSharedPreferences(r7, r3, "admob_user_agent");
    L13:
        zze.zza("User agent is updated.");
    }
}
