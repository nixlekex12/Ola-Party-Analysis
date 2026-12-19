package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbes {
    private final String zza;
    private final Map zzb;
    private final Context zzc;
    private final String zzd;

    public zzbes(Context r7, String r8) {
        this.zzc = r7;
        this.zzd = r8;
        this.zza = (String) zzbge.zzb.zze();
        LinkedHashMap r9 = new LinkedHashMap();
        this.zzb = r9;
        r9.put("s", "gmob_sdk");
        r9.put("v", "3");
        r9.put("os", Build.VERSION.RELEASE);
        r9.put("api_v", Build.VERSION.SDK);
        com.google.android.gms.ads.internal.zzu.zzp();
        r9.put("device", com.google.android.gms.ads.internal.util.zzt.zzr());
        if (r7.getApplicationContext() == null) goto L5;
        String r0 = r7.getApplicationContext().getPackageName();
    L6:
        r9.put("app", r0);
        com.google.android.gms.ads.internal.zzu.zzp();
        String r1 = "0";
        if (true == com.google.android.gms.ads.internal.util.zzt.zzE(r7)) goto L9;
        Object r2 = "0";
    L10:
        r9.put("is_lite_sdk", r2);
        Future r3 = com.google.android.gms.ads.internal.zzu.zzm().zzb(r7);
        r9.put("network_coarse", Integer.toString(((zzbxz) r3.get()).zzk));     // Catch: Exception -> L13
        r9.put("network_fine", Integer.toString(((zzbxz) r3.get()).zzl));     // Catch: Exception -> L13
    L15:
        zzbeg r10 = zzbep.zzlp;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r10)).booleanValue() == false) goto L22;
        Map r11 = this.zzb;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (true != com.google.android.gms.ads.internal.util.zzt.zzB(r7)) goto L21;
        r1 = "1";
    L21:
        r11.put("is_bstar", r1);
    L22:
        zzbeg r12 = zzbep.zzju;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r12)).booleanValue() == false) goto L32;
        zzbeg r13 = zzbep.zzck;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r13)).booleanValue() == true) goto L27;
        return;
    L27:
        if (zzfyv.zzd(com.google.android.gms.ads.internal.zzu.zzo().zzn()) == true) goto L34;
        this.zzb.put("plugin", com.google.android.gms.ads.internal.zzu.zzo().zzn());
        return;
    L34:
        return;
    L32:
        return;
    L13:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "CsiConfiguration.CsiConfiguration");
        goto L15
    L9:
        r2 = "1";
        goto L10
    L5:
        r0 = r7.getPackageName();
        goto L6
    }

    final Context zza() {
        return this.zzc;
    }

    final String zzb() {
        return this.zzd;
    }

    final String zzc() {
        return this.zza;
    }

    final Map zzd() {
        return this.zzb;
    }
}
