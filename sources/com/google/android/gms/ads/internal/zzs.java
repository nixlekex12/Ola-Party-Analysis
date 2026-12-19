package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.zzad;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.ads.zzbfx;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
final class zzs {
    private final Context zza;
    private final String zzb;
    private final Map zzc;
    private String zzd;
    private String zze;
    private final String zzf;

    public zzs(Context r3, String r4) {
        this.zza = r3.getApplicationContext();
        this.zzb = r4;
        this.zzc = new TreeMap();
        String r5 = r3.getPackageName();
        String r6 = r5 + "-" + Wrappers.packageManager(r3).getPackageInfo(r3.getPackageName(), 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L5
    L7:
        this.zzf = r6;
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Unable to get package version name for reporting", e);
        r6 = String.valueOf(r5).concat("-missing");
        goto L7
    }

    public final String zza() {
        return this.zzf;
    }

    public final String zzb() {
        return this.zze;
    }

    public final String zzc() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zzd;
    }

    public final Map zze() {
        return this.zzc;
    }

    public final void zzf(com.google.android.gms.ads.internal.client.zzl r6, VersionInfoParcel r7) {
        this.zzd = r6.zzj.zza;
        Bundle r8 = r6.zzm;
        if (r8 == null) goto L5;
        Bundle r9 = r8.getBundle(AdMobAdapter.class.getName());
    L6:
        if (r9 == null) goto L33;
        String r0 = (String) zzbfx.zzc.zze();
        Iterator<String> r1 = r9.keySet().iterator();
    L10:
        if (r1.hasNext() == false) goto L17;
        String r2 = r1.next();
        if (r0.equals(r2) == true) goto L13;
        if (r2.startsWith("csa_") == false) goto L10;
        this.zzc.put(r2.substring(4), r9.getString(r2));
        goto L10
    L13:
        this.zze = r9.getString(r2);
        goto L10
    L17:
        this.zzc.put("SDKVersion", r7.afmaVersion);
        if (((Boolean) zzbfx.zza.zze()).booleanValue() == false) goto L23;
        Bundle r10 = zzad.zzb(this.zza, (String) zzbfx.zzb.zze());
        Iterator<String> r11 = r10.keySet().iterator();
    L21:
        if (r11.hasNext() == false) goto L34;
        String r3 = r11.next();
        this.zzc.put(r3, r10.get(r3).toString());
        goto L21
    L34:
        return;
    L23:
        return;
    L33:
        return;
    L5:
        r9 = null;
        goto L6
    }
}
