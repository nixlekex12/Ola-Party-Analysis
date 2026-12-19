package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzai implements zzap, zzal {
    protected final String zzd;
    protected final Map zze;

    public zzai(String r2) {
        this.zze = new HashMap();
        this.zzd = r2;
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzai) == true) goto L8;
        return false;
    L8:
        zzai r4 = (zzai) r3;
        String r0 = this.zzd;
        if (r0 != null) goto L11;
        return false;
    L11:
        return r0.equals(r4.zzd);
    }

    public final int hashCode() {
        String r0 = this.zzd;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.hashCode();
    }

    public abstract zzap zza(zzg r1, List r2);

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzbQ(String r2, zzg r3, List r4) {
        if ("toString".equals(r2) == false) goto L7;
        return new zzat(this.zzd);
    L7:
        return zzaj.zza(this, new zzat(r2), r3, r4);
    }

    public final String zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public zzap zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzap zzf(String r2) {
        if (this.zze.containsKey(r2) == false) goto L7;
        return (zzap) this.zze.get(r2);
    L7:
        return zzap.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return zzaj.zzb(this.zze);
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final void zzr(String r2, zzap r3) {
        if (r3 != null) goto L5;
        this.zze.remove(r2);
        return;
    L5:
        this.zze.put(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final boolean zzt(String r2) {
        return this.zze.containsKey(r2);
    }
}
