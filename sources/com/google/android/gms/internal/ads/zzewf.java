package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.InstallSourceInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.wrappers.Wrappers;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewf implements zzexw, zzexv {
    private final ApplicationInfo zza;

    @Nullable
    private final PackageInfo zzb;
    private final Context zzc;
    private final zzdux zzd;

    zzewf(ApplicationInfo r1, @Nullable PackageInfo r2, Context r3, zzdux r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 29;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        return zzgft.zzh(this);
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r7) {
        Bundle r8 = (Bundle) r7;
        String r0 = this.zza.packageName;
        PackageInfo r1 = this.zzb;
        String r2 = null;
        if (r1 != null) goto L5;
        Integer r3 = null;
    L6:
        r8.putString("pn", r0);
        if (r3 == null) goto L11;
        r8.putInt("vc", r3.intValue());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcg)).booleanValue() == false) goto L11;
        this.zzd.zzc("vc", r3.toString());
    L11:
        PackageInfo r4 = this.zzb;
        if (r4 == null) goto L15;
        r2 = r4.versionName;
    L15:
        if (r2 == null) goto L43;
        r8.putString("vnm", r2);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzcg)).booleanValue() == false) goto L43;
        this.zzd.zzc("vn", r2);
    L43:
        Context r5 = this.zzc;     // Catch: PackageManager.NameNotFoundException -> L21
        String r6 = this.zza.packageName;     // Catch: PackageManager.NameNotFoundException -> L21
        zzfuv r9 = com.google.android.gms.ads.internal.util.zzt.zza;     // Catch: PackageManager.NameNotFoundException -> L21
        r8.putString("dl", String.valueOf(Wrappers.packageManager(r5).getApplicationLabel(r6)));     // Catch: PackageManager.NameNotFoundException -> L21
    L23:
        if (Build.VERSION.SDK_INT >= 30) goto L25;
        return;
    L25:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzmI)).booleanValue() == false) goto L46;
        InstallSourceInfo r10 = com.appsflyer.internal.k.a(this.zzc.getPackageManager(), r0);     // Catch: PackageManager.NameNotFoundException -> L39
        if (r10 == null) goto L47;
        String r11 = com.appsflyer.internal.m.a(r10);     // Catch: PackageManager.NameNotFoundException -> L39
        if (TextUtils.isEmpty(r11) == true) goto L32;
        r8.putString("ins_pn", r11);     // Catch: PackageManager.NameNotFoundException -> L39
    L33:
        String r12 = com.appsflyer.internal.l.a(r10);     // Catch: PackageManager.NameNotFoundException -> L39
        if (TextUtils.isEmpty(r12) == true) goto L37;
        r8.putString("ini_pn", r12);     // Catch: PackageManager.NameNotFoundException -> L39
        return;
    L37:
        com.google.android.gms.ads.internal.util.zze.zza("No initiating package name found");     // Catch: PackageManager.NameNotFoundException -> L39
        return;
    L32:
        com.google.android.gms.ads.internal.util.zze.zza("No installing package name found");     // Catch: PackageManager.NameNotFoundException -> L39
        goto L33
    L47:
        return;
    L39:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "PackageInfoSignalsource.compose");
        return;
    L46:
        return;
    L5:
        r3 = Integer.valueOf(r1.versionCode);
        goto L6
    }
}
