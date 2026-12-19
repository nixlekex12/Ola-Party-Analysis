package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayg extends zzavn {
    public Long zza;
    public Long zzb;
    public Long zzc;
    public Long zzd;
    public Long zze;
    public Long zzf;
    public Long zzg;
    public Long zzh;
    public Long zzi;
    public Long zzj;
    public Long zzk;

    public zzayg() {
    }

    public zzayg(String r2) {
        HashMap r3 = zzavn.zza(r2);
        if (r3 == null) goto L6;
        this.zza = (Long) r3.get(0);
        this.zzb = (Long) r3.get(1);
        this.zzc = (Long) r3.get(2);
        this.zzd = (Long) r3.get(3);
        this.zze = (Long) r3.get(4);
        this.zzf = (Long) r3.get(5);
        this.zzg = (Long) r3.get(6);
        this.zzh = (Long) r3.get(7);
        this.zzi = (Long) r3.get(8);
        this.zzj = (Long) r3.get(9);
        this.zzk = (Long) r3.get(10);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzavn
    protected final HashMap zzb() {
        HashMap r0 = new HashMap();
        r0.put(0, this.zza);
        r0.put(1, this.zzb);
        r0.put(2, this.zzc);
        r0.put(3, this.zzd);
        r0.put(4, this.zze);
        r0.put(5, this.zzf);
        r0.put(6, this.zzg);
        r0.put(7, this.zzh);
        r0.put(8, this.zzi);
        r0.put(9, this.zzj);
        r0.put(10, this.zzk);
        return r0;
    }
}
