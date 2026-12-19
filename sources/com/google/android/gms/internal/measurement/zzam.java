package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class zzam implements zzap, zzal {
    final Map zza;

    public zzam() {
        this.zza = new HashMap();
    }

    public final boolean equals(Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzam) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzam) r2).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder("{");
        if (this.zza.isEmpty() == true) goto L9;
        Iterator r1 = this.zza.keySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        String r2 = (String) r1.next();
        r0.append(String.format("%s: %s,", new Object[]{r2, this.zza.get(r2)}));
        goto L6
    L8:
        r0.deleteCharAt(r0.lastIndexOf(","));
    L9:
        r0.append("}");
        return r0.toString();
    }

    public final List zzb() {
        return new ArrayList(this.zza.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public zzap zzbQ(String r2, zzg r3, List r4) {
        if ("toString".equals(r2) == false) goto L7;
        return new zzat(toString());
    L7:
        return zzaj.zza(this, new zzat(r2), r3, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        zzam r0 = new zzam();
        Iterator r1 = this.zza.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Map.Entry r2 = (Map.Entry) r1.next();
        if ((r2.getValue() instanceof zzal) == false) goto L8;
        Map r3 = r0.zza;
        String r4 = (String) r2.getKey();
        zzap r5 = (zzap) r2.getValue();
    L9:
        r3.put(r4, r5);
        goto L4
    L8:
        r3 = r0.zza;
        r4 = (String) r2.getKey();
        r5 = ((zzap) r2.getValue()).zzd();
        goto L9
    L10:
        return r0;
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzap zzf(String r2) {
        if (this.zza.containsKey(r2) == false) goto L7;
        return (zzap) this.zza.get(r2);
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
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return zzaj.zzb(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final void zzr(String r2, zzap r3) {
        if (r3 != null) goto L5;
        this.zza.remove(r2);
        return;
    L5:
        this.zza.put(r2, r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final boolean zzt(String r2) {
        return this.zza.containsKey(r2);
    }
}
