package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkq extends zzim implements RandomAccess, zzkr {
    public static final zzkr zza = null;
    private static final zzkq zzb = null;
    private final List zzc;

    static {
        zzkq r0 = new zzkq(10);
        zzb = r0;
        r0.zzb();
        zza = r0;
    }

    public zzkq() {
        this(10);
    }

    public zzkq(int r2) {
        this.zzc = new ArrayList(r2);
    }

    private zzkq(ArrayList r1) {
        this.zzc = r1;
    }

    private static String zzj(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        if ((r1 instanceof zzjb) == false) goto L11;
        return ((zzjb) r1).zzn(zzkk.zzb);
    L11:
        return zzkk.zzh((byte[]) r1);
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r2, Object r3) {
        zzbS();
        this.zzc.add(r2, (String) r3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final boolean addAll(int r2, Collection r3) {
        zzbS();
        if ((r3 instanceof zzkr) == false) goto L5;
        r3 = ((zzkr) r3).zzh();
    L5:
        boolean r4 = this.zzc.addAll(r2, r3);
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r2) {
        return addAll(size(), r2);
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zzbS();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r1) {
        return zzg(r1);
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r2) {
        zzbS();
        Object r3 = this.zzc.remove(r2);
        ((AbstractList) this).modCount++;
        return zzj(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzim, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r2, Object r3) {
        zzbS();
        List r0 = this.zzc;
        return zzj(r0.set(r2, (String) r3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.measurement.zzkj
    public final /* bridge */ /* synthetic */ zzkj zzd(int r2) {
        if (r2 < size()) goto L7;
        ArrayList r0 = new ArrayList(r2);
        r0.addAll(this.zzc);
        return new zzkq(r0);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final zzkr zze() {
        if (zzc() == true) goto L5;
        return this;
    L5:
        return new zzmq(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final Object zzf(int r2) {
        return this.zzc.get(r2);
    }

    public final String zzg(int r3) {
        Object r0 = this.zzc.get(r3);
        if ((r0 instanceof String) == false) goto L7;
        return (String) r0;
    L7:
        if ((r0 instanceof zzjb) == false) goto L12;
        zzjb r1 = (zzjb) r0;
        String r2 = r1.zzn(zzkk.zzb);
        if (r1.zzi() == false) goto L11;
        this.zzc.set(r3, r2);
    L11:
        return r2;
    L12:
        byte[] r4 = (byte[]) r0;
        String r5 = zzkk.zzh(r4);
        if (zzkk.zzi(r4) == false) goto L15;
        this.zzc.set(r3, r5);
    L15:
        return r5;
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final void zzi(zzjb r2) {
        zzbS();
        this.zzc.add(r2);
        ((AbstractList) this).modCount++;
    }
}
