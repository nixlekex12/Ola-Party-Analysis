package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerz implements zzexw {
    private static final Object zzb = null;
    final Context zza;
    private final String zzc;
    private final String zzd;
    private final long zze;
    private final zzcwj zzf;
    private final zzfiw zzg;
    private final zzfho zzh;
    private final com.google.android.gms.ads.internal.util.zzg zzi;
    private final zzdux zzj;
    private final zzcww zzk;

    static {
        zzb = new Object();
    }

    public zzerz(Context r1, String r2, String r3, zzcwj r4, zzfiw r5, zzfho r6, zzdux r7, zzcww r8, long r9) {
        this.zza = r1;
        this.zzc = r2;
        this.zzd = r3;
        this.zzf = r4;
        this.zzg = r5;
        this.zzh = r6;
        this.zzi = com.google.android.gms.ads.internal.zzu.zzo().zzi();
        this.zzj = r7;
        this.zzk = r8;
        this.zze = r9;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 12;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        final Bundle r0 = new Bundle();
        this.zzj.zzb().put("seq_num", this.zzc);
        zzbeg r1 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L9;
        this.zzj.zzc("tsacc", String.valueOf(com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - this.zze));
        zzdux r2 = this.zzj;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (true == com.google.android.gms.ads.internal.util.zzt.zzG(this.zza)) goto L7;
        String r3 = "1";
    L8:
        r2.zzc("foreground", r3);
        goto L9
    L7:
        r3 = "0";
    L9:
        zzbeg r4 = zzbep.zzfI;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r4)).booleanValue() == false) goto L13;
        this.zzf.zzk(this.zzh.zzd);
        r0.putAll(this.zzg.zzb());
    L13:
        return zzgft.zzh(new zzery(this, r0));
    }

    final /* synthetic */ void zzc(Bundle r4, Bundle r5) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfI)).booleanValue() == false) goto L7;
        String r0 = "quality_signals";
    L5:
        r5.putBundle(r0, r4);
    L17:
        r5.putString("seq_num", this.zzc);
        if (this.zzi.zzS() == true) goto L20;
        r5.putString("session_id", this.zzd);
    L20:
        r5.putBoolean("client_purpose_one", !this.zzi.zzS());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfJ)).booleanValue() == false) goto L27;
        com.google.android.gms.ads.internal.zzu.zzp();     // Catch: RemoteException -> L24
        r5.putString("_app_id", com.google.android.gms.ads.internal.util.zzt.zzp(this.zza));     // Catch: RemoteException -> L24
    L24:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "AppStatsSignal_AppId");
    L27:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfK)).booleanValue() == false) goto L32;
        if (this.zzh.zzf == null) goto L32;
        Bundle r6 = new Bundle();
        r6.putLong("dload", this.zzk.zzb(this.zzh.zzf));
        r6.putInt("pcc", this.zzk.zza(this.zzh.zzf));
        r5.putBundle("ad_unit_quality_signals", r6);
    L32:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjK)).booleanValue() == true) goto L34;
        return;
    L34:
        if (com.google.android.gms.ads.internal.zzu.zzo().zza() <= 0) goto L42;
        r5.putInt("nrwv", com.google.android.gms.ads.internal.zzu.zzo().zza());
        return;
    L42:
        return;
    L7:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfH)).booleanValue() == false) goto L16;
        Object r7 = zzb;
        monitor-enter(r7);
        this.zzf.zzk(this.zzh.zzd);     // Catch: Throwable -> L13
        r5.putBundle("quality_signals", this.zzg.zzb());     // Catch: Throwable -> L13
        monitor-exit(r7);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    L16:
        this.zzf.zzk(this.zzh.zzd);
        r0 = "quality_signals";
        r4 = this.zzg.zzb();
        goto L5
    }
}
