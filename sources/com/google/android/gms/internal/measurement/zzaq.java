package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaq implements zzap {
    private final String zza;
    private final ArrayList zzb;

    public zzaq(String r1, List r2) {
        this.zza = r1;
        ArrayList r3 = new ArrayList();
        this.zzb = r3;
        r3.addAll(r2);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzaq) == true) goto L8;
        return false;
    L8:
        zzaq r5 = (zzaq) r4;
        String r0 = this.zza;
        if (r0 == null) goto L14;
        if (r0.equals(r5.zza) == true) goto L17;
    L15:
        return false;
    L17:
        return this.zzb.equals(r5.zzb);
    L14:
        if (r5.zza == null) goto L17;
        goto L15
    }

    public final int hashCode() {
        String r0 = this.zza;
        if (r0 == null) goto L5;
        int r1 = r0.hashCode();
    L7:
        return (r1 * 31) + this.zzb.hashCode();
    L5:
        r1 = 0;
        goto L7
    }

    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzbQ(String r1, zzg r2, List r3) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    public final ArrayList zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return null;
    }
}
