package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.IOException;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewl implements zzexw {
    private final Context zza;
    private final zzgge zzb;
    private final zzfho zzc;
    private final VersionInfoParcel zzd;

    zzewl(Context r1, zzgge r2, zzfho r3, VersionInfoParcel r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 53;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        Callable r0 = new zzewk(this);
        return this.zzb.zzb(r0);
    }

    final /* synthetic */ zzewm zzc() throws Exception {
        Context r0 = this.zza;     // Catch: IOException -> L32
        boolean r7 = this.zzc.zzb();     // Catch: IOException -> L32
        zzfvd r1 = new zzfvd();     // Catch: IOException -> L32
        zzfvd r2 = new zzfvd();     // Catch: IOException -> L32
        boolean r3 = true;
        if (r7 == false) goto L7;
        zzbeg r4 = zzbep.zzcW;     // Catch: IOException -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == true) goto L7;
        return new zzewm(true);
    L7:
        if (r7 == true) goto L10;
        zzbeg r5 = zzbep.zzcS;     // Catch: IOException -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L10;
    L13:
        zzfvg r6 = zzfvg.zzj(r0);     // Catch: IOException -> L32
        zzbeg r8 = zzbep.zzdg;     // Catch: IOException -> L32
        r1 = r6.zzh(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r8)).longValue(), com.google.android.gms.ads.internal.zzu.zzo().zzi().zzS());     // Catch: IOException -> L32
    L14:
        zzbeg r9 = zzbep.zzdd;     // Catch: IOException -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue() == false) goto L19;
        int r10 = this.zzd.clientJarVersion;     // Catch: IOException -> L32
        zzbeg r11 = zzbep.zzdc;     // Catch: IOException -> L32
        if (r10 >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r11)).intValue()) goto L19;
        zzfvh.zzi(r0).zzj();     // Catch: IOException -> L32
    L19:
        if (r7 == true) goto L22;
        zzbeg r12 = zzbep.zzcT;     // Catch: IOException -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r12)).booleanValue() == false) goto L22;
    L25:
        zzfvh r13 = zzfvh.zzi(r0);     // Catch: IOException -> L32
        int r14 = this.zzd.clientJarVersion;     // Catch: IOException -> L32
        zzbeg r15 = zzbep.zzdc;     // Catch: IOException -> L32
        if (r14 < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r15)).intValue()) goto L28;
        zzbeg r16 = zzbep.zzdh;     // Catch: IOException -> L32
        r2 = r13.zzh(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r16)).longValue(), com.google.android.gms.ads.internal.zzu.zzo().zzi().zzS());     // Catch: IOException -> L32
        r3 = r13.zzo();     // Catch: IOException -> L32
    L28:
        boolean r17 = r13.zzp();     // Catch: IOException -> L32
        zzfvd r18 = r2;
        boolean r19 = r3;
    L31:
        return new zzewm(r1, r18, r19, r17, r7);
    L22:
        if (r7 == false) goto L29;
        zzbeg r20 = zzbep.zzcV;     // Catch: IOException -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r20)).booleanValue() == true) goto L25;
    L29:
        r18 = r2;
        r19 = true;
        r17 = true;
    L10:
        if (r7 == false) goto L14;
        zzbeg r21 = zzbep.zzcU;     // Catch: IOException -> L32
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r21)).booleanValue() == false) goto L14;
    L32:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "PerAppIdSignal");
        return new zzewm(this.zzc.zzb());
    }
}
