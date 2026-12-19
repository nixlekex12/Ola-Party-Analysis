package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfd extends zzdq implements RandomAccess, zzfe {
    public static final zzfe zza = null;
    private static final zzfd zzb = null;
    private final List zzc;

    static {
        zzfd r0 = new zzfd(10);
        zzb = r0;
        r0.zzb();
        zza = r0;
    }

    public zzfd() {
        this(10);
    }

    public zzfd(int r2) {
        this.zzc = new ArrayList(r2);
    }

    private zzfd(ArrayList r1) {
        this.zzc = r1;
    }

    private static String zzh(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        if ((r1 instanceof zzee) == false) goto L11;
        return ((zzee) r1).zzm(zzez.zzb);
    L11:
        return zzez.zzh((byte[]) r1);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r2, Object r3) {
        zza();
        this.zzc.add(r2, (String) r3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final boolean addAll(int r2, Collection r3) {
        zza();
        if ((r3 instanceof zzfe) == false) goto L5;
        r3 = ((zzfe) r3).zzg();
    L5:
        boolean r4 = this.zzc.addAll(r2, r3);
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r2) {
        return addAll(size(), r2);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r1) {
        return zzf(r1);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r2) {
        zza();
        Object r3 = this.zzc.remove(r2);
        ((AbstractList) this).modCount++;
        return zzh(r3);
    }

    @Override // com.google.android.gms.internal.auth.zzdq, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r2, Object r3) {
        zza();
        List r0 = this.zzc;
        return zzh(r0.set(r2, (String) r3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.auth.zzey
    public final /* bridge */ /* synthetic */ zzey zzd(int r2) {
        if (r2 < size()) goto L7;
        ArrayList r0 = new ArrayList(r2);
        r0.addAll(this.zzc);
        return new zzfd(r0);
    L7:
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.auth.zzfe
    public final zzfe zze() {
        if (zzc() == true) goto L5;
        return this;
    L5:
        return new zzhd(this);
    }

    public final String zzf(int r3) {
        Object r0 = this.zzc.get(r3);
        if ((r0 instanceof String) == false) goto L7;
        return (String) r0;
    L7:
        if ((r0 instanceof zzee) == false) goto L12;
        zzee r1 = (zzee) r0;
        String r2 = r1.zzm(zzez.zzb);
        if (r1.zzh() == false) goto L11;
        this.zzc.set(r3, r2);
    L11:
        return r2;
    L12:
        byte[] r4 = (byte[]) r0;
        String r5 = zzez.zzh(r4);
        if (zzez.zzi(r4) == false) goto L15;
        this.zzc.set(r3, r5);
    L15:
        return r5;
    }

    @Override // com.google.android.gms.internal.auth.zzfe
    public final List zzg() {
        return Collections.unmodifiableList(this.zzc);
    }
}
