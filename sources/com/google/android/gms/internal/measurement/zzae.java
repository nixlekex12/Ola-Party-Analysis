package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae implements Iterable, zzap, zzal {
    final SortedMap zza;
    final Map zzb;

    public zzae() {
        this.zza = new TreeMap();
        this.zzb = new TreeMap();
    }

    public zzae(List r3) {
        this();
        if (r3 == null) goto L8;
        int r0 = 0;
    L6:
        if (r0 >= r3.size()) goto L10;
        zzq(r0, (zzap) r3.get(r0));
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    public final boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof zzae) == true) goto L8;
        return false;
    L8:
        zzae r7 = (zzae) r6;
        if (zzc() == r7.zzc()) goto L12;
        return false;
    L12:
        if (this.zza.isEmpty() == true) goto L14;
        int r1 = ((Integer) this.zza.firstKey()).intValue();
    L17:
        if (r1 > ((Integer) this.zza.lastKey()).intValue()) goto L22;
        if (zze(r1).equals(r7.zze(r1)) == false) goto L20;
        r1 = r1 + 1;
        goto L17
    L20:
        return false;
    L22:
        return true;
    L14:
        return r7.zza.isEmpty();
    }

    public final int hashCode() {
        return this.zza.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new zzad(this);
    }

    public final String toString() {
        return zzj(",");
    }

    public final int zzb() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzbQ(String r2, zzg r3, List r4) {
        if ("concat".equals(r2) == true) goto L46;
        if ("every".equals(r2) == true) goto L46;
        if ("filter".equals(r2) == true) goto L46;
        if ("forEach".equals(r2) == true) goto L46;
        if ("indexOf".equals(r2) == true) goto L46;
        if ("join".equals(r2) == true) goto L46;
        if ("lastIndexOf".equals(r2) == true) goto L46;
        if ("map".equals(r2) == true) goto L46;
        if ("pop".equals(r2) == true) goto L46;
        if ("push".equals(r2) == true) goto L46;
        if ("reduce".equals(r2) == true) goto L46;
        if ("reduceRight".equals(r2) == true) goto L46;
        if ("reverse".equals(r2) == true) goto L46;
        if ("shift".equals(r2) == true) goto L46;
        if ("slice".equals(r2) == true) goto L46;
        if ("some".equals(r2) == true) goto L46;
        if ("sort".equals(r2) == true) goto L46;
        if ("splice".equals(r2) == true) goto L46;
        if ("toString".equals(r2) == true) goto L46;
        if ("unshift".equals(r2) == true) goto L46;
        return zzaj.zza(this, new zzat(r2), r3, r4);
    L46:
        return zzbb.zza(r2, this, r3, r4);
    }

    public final int zzc() {
        if (this.zza.isEmpty() == false) goto L7;
        return 0;
    L7:
        return ((Integer) this.zza.lastKey()).intValue() + 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final zzap zzd() {
        zzae r0 = new zzae();
        Iterator r1 = this.zza.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Map.Entry r2 = (Map.Entry) r1.next();
        if ((r2.getValue() instanceof zzal) == false) goto L8;
        SortedMap r3 = r0.zza;
        Integer r4 = (Integer) r2.getKey();
        zzap r5 = (zzap) r2.getValue();
    L9:
        r3.put(r4, r5);
        goto L4
    L8:
        r3 = r0.zza;
        r4 = (Integer) r2.getKey();
        r5 = ((zzap) r2.getValue()).zzd();
        goto L9
    L10:
        return r0;
    }

    public final zzap zze(int r2) {
        if (r2 >= zzc()) goto L12;
        if (zzs(r2) == false) goto L10;
        zzap r3 = (zzap) this.zza.get(Integer.valueOf(r2));
        if (r3 == null) goto L10;
        return r3;
    L10:
        return zzap.zzf;
    L12:
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final zzap zzf(String r3) {
        if ("length".equals(r3) == false) goto L7;
        return new zzah(Double.valueOf(zzc()));
    L7:
        if (zzt(r3) == false) goto L12;
        zzap r4 = (zzap) this.zzb.get(r3);
        if (r4 == null) goto L12;
        return r4;
    L12:
        return zzap.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Boolean zzg() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Double zzh() {
        if (this.zza.size() != 1) goto L7;
        return zze(0).zzh();
    L7:
        if (this.zza.size() > 0) goto L11;
        return Double.valueOf(0.0d);
    L11:
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final String zzi() {
        return zzj(",");
    }

    public final String zzj(String r6) {
        if (r6 != null) goto L4;
        r6 = "";
    L4:
        StringBuilder r0 = new StringBuilder();
        if (this.zza.isEmpty() == true) goto L17;
        int r2 = 0;
    L8:
        if (r2 >= zzc()) goto L15;
        zzap r3 = zze(r2);
        r0.append(r6);
        if ((r3 instanceof zzau) == true) goto L14;
        if ((r3 instanceof zzan) == true) goto L14;
        r0.append(r3.zzi());
    L14:
        r2 = r2 + 1;
        goto L8
    L15:
        r0.delete(0, r6.length());
    L17:
        return r0.toString();
    }

    public final Iterator zzk() {
        return this.zza.keySet().iterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzap
    public final Iterator zzl() {
        return new zzac(this, this.zza.keySet().iterator(), this.zzb.keySet().iterator());
    }

    public final List zzm() {
        ArrayList r0 = new ArrayList(zzc());
        int r1 = 0;
    L4:
        if (r1 >= zzc()) goto L6;
        r0.add(zze(r1));
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public final void zzn() {
        this.zza.clear();
    }

    public final void zzo(int r5, zzap r6) {
        if (r5 < 0) goto L16;
        if (r5 < zzc()) goto L7;
        zzq(r5, r6);
        return;
    L7:
        int r0 = ((Integer) this.zza.lastKey()).intValue();
    L8:
        if (r0 < r5) goto L13;
        SortedMap r1 = this.zza;
        Integer r2 = Integer.valueOf(r0);
        zzap r3 = (zzap) r1.get(r2);
        if (r3 == null) goto L12;
        zzq(r0 + 1, r3);
        this.zza.remove(r2);
    L12:
        r0 = r0 - 1;
        goto L8
    L13:
        zzq(r5, r6);
        return;
    L16:
        throw new IllegalArgumentException("Invalid value index: " + r5);
    }

    public final void zzp(int r5) {
        int r0 = ((Integer) this.zza.lastKey()).intValue();
        if (r5 > r0) goto L18;
        if (r5 < 0) goto L26;
        this.zza.remove(Integer.valueOf(r5));
        if (r5 != r0) goto L13;
        SortedMap r1 = this.zza;
        int r6 = r5 - 1;
        Integer r2 = Integer.valueOf(r6);
        if (r1.containsKey(r2) == true) goto L24;
        if (r6 < 0) goto L25;
        this.zza.put(r2, zzap.zzf);
        return;
    L25:
        return;
    L24:
        return;
    L13:
        r5 = r5 + 1;
        if (r5 > ((Integer) this.zza.lastKey()).intValue()) goto L27;
        SortedMap r3 = this.zza;
        Integer r4 = Integer.valueOf(r5);
        zzap r7 = (zzap) r3.get(r4);
        if (r7 == null) goto L13;
        this.zza.put(Integer.valueOf(r5 - 1), r7);
        this.zza.remove(r4);
        goto L13
    L27:
        return;
    L26:
        return;
    }

    @RequiresNonNull
    public final void zzq(int r3, zzap r4) {
        if (r3 > 32468) goto L13;
        if (r3 < 0) goto L11;
        if (r4 != null) goto L8;
        this.zza.remove(Integer.valueOf(r3));
        return;
    L8:
        this.zza.put(Integer.valueOf(r3), r4);
        return;
    L11:
        throw new IndexOutOfBoundsException("Out of bounds index: " + r3);
    L13:
        throw new IllegalStateException("Array too large");
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final void zzr(String r2, zzap r3) {
        if (r3 != null) goto L5;
        this.zzb.remove(r2);
        return;
    L5:
        this.zzb.put(r2, r3);
    }

    public final boolean zzs(int r4) {
        if (r4 < 0) goto L8;
        if (r4 > ((Integer) this.zza.lastKey()).intValue()) goto L8;
        return this.zza.containsKey(Integer.valueOf(r4));
    L8:
        throw new IndexOutOfBoundsException("Out of bounds index: " + r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzal
    public final boolean zzt(String r2) {
        if ("length".equals(r2) == false) goto L5;
        return true;
    L5:
        if (this.zzb.containsKey(r2) == true) goto L11;
        return false;
    L11:
        return true;
    }
}
