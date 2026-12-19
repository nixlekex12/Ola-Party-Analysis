package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjq {
    final Context zza;
    zzer zzb;
    zzfyw zzc;
    zzfyw zzd;
    zzfyw zze;
    zzfyw zzf;
    zzfyw zzg;
    zzfxu zzh;
    Looper zzi;
    zzk zzj;
    int zzk;
    boolean zzl;
    zzmr zzm;
    long zzn;
    long zzo;
    boolean zzp;
    boolean zzq;
    String zzr;
    zzja zzs;

    public zzjq(final Context r18, zzcgn r19) {
        zzjj r2 = new zzjj(r19);
        zzjk r3 = new zzjk(r18);
        zzfyw r4 = new zzjl(r18);
        zzfyw r5 = new zzjm();
        zzjn r6 = new zzjn(r18);
        zzfxu r7 = new zzjo();
        r18.getClass();
        this.zza = r18;
        this.zzc = r2;
        this.zzd = r3;
        this.zze = r4;
        this.zzf = r5;
        this.zzg = r6;
        this.zzh = r7;
        this.zzi = zzgd.zzy();
        this.zzj = zzk.zza;
        this.zzk = 1;
        this.zzl = true;
        this.zzm = zzmr.zze;
        this.zzs = new zzja(0.97f, 1.03f, 1000, 1.0E-7f, zzgd.zzr(20), zzgd.zzr(500), 0.999f, null);
        this.zzb = zzer.zza;
        this.zzn = 500;
        this.zzo = 2000;
        this.zzp = true;
        this.zzr = "";
    }

    static /* synthetic */ zzvn zza(Context r2) {
        return new zzvb(r2, new zzadn());
    }
}
