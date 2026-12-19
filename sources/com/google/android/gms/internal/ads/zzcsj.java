package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcsj implements zzhkp {
    private final zzhlg zza;
    private final zzhlg zzb;
    private final zzhlg zzc;
    private final zzhlg zzd;
    private final zzhlg zze;
    private final zzhlg zzf;
    private final zzhlg zzg;
    private final zzhlg zzh;
    private final zzhlg zzi;
    private final zzhlg zzj;

    public zzcsj(zzhlg r1, zzhlg r2, zzhlg r3, zzhlg r4, zzhlg r5, zzhlg r6, zzhlg r7, zzhlg r8, zzhlg r9, zzhlg r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
    }

    public static zzcsi zzc(zzcuo r12, Context r13, zzfgu r14, View r15, zzchd r16, zzcun r17, zzdme r18, zzdhk r19, zzhkj r20, Executor r21) {
        return new zzcsi(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21);
    }

    public final zzcsi zza() {
        return new zzcsi(((zzcwz) this.zza).zza(), (Context) this.zzb.zzb(), ((zzcsp) this.zzc).zza(), ((zzcso) this.zzd).zza(), ((zzctb) this.zze).zza(), ((zzcsq) this.zzf).zza(), ((zzdkb) this.zzg).zza(), (zzdhk) this.zzh.zzb(), zzhko.zza(zzhla.zza(this.zzi)), (Executor) this.zzj.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        return zza();
    }
}
