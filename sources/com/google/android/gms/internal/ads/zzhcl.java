package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhcl extends zzgzl implements RandomAccess, zzhcm {

    @Deprecated
    public static final zzhcm zza = null;
    private static final zzhcl zzb = null;
    private final List zzc;

    static {
        zzhcl r0 = new zzhcl(false);
        zzb = r0;
        zza = r0;
    }

    public zzhcl() {
        this(10);
    }

    public zzhcl(int r2) {
        ArrayList r0 = new ArrayList(r2);
        super(true);
        this.zzc = r0;
    }

    private zzhcl(ArrayList r2) {
        super(true);
        this.zzc = r2;
    }

    private zzhcl(boolean r1) {
        super(false);
        this.zzc = Collections.emptyList();
    }

    private static String zzj(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        if ((r1 instanceof zzhac) == false) goto L11;
        return ((zzhac) r1).zzx(zzhcb.zzb);
    L11:
        return zzhcb.zzd((byte[]) r1);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r2, Object r3) {
        zzdJ();
        this.zzc.add(r2, (String) r3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final boolean addAll(int r2, Collection r3) {
        zzdJ();
        if ((r3 instanceof zzhcm) == false) goto L5;
        r3 = ((zzhcm) r3).zzh();
    L5:
        boolean r4 = this.zzc.addAll(r2, r3);
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r2) {
        return addAll(size(), r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zzdJ();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r1) {
        return zzg(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r2) {
        zzdJ();
        Object r3 = this.zzc.remove(r2);
        ((AbstractList) this).modCount++;
        return zzj(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzgzl, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r2, Object r3) {
        zzdJ();
        List r0 = this.zzc;
        return zzj(r0.set(r2, (String) r3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final zzhcm zzd() {
        if (zzc() == true) goto L5;
        return this;
    L5:
        return new zzhev(this);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final Object zze(int r2) {
        return this.zzc.get(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzhca
    public final /* bridge */ /* synthetic */ zzhca zzf(int r2) {
        if (r2 < size()) goto L7;
        ArrayList r0 = new ArrayList(r2);
        r0.addAll(this.zzc);
        return new zzhcl(r0);
    L7:
        throw new IllegalArgumentException();
    }

    public final String zzg(int r3) {
        Object r0 = this.zzc.get(r3);
        if ((r0 instanceof String) == false) goto L7;
        return (String) r0;
    L7:
        if ((r0 instanceof zzhac) == false) goto L12;
        zzhac r1 = (zzhac) r0;
        String r2 = r1.zzx(zzhcb.zzb);
        if (r1.zzp() == false) goto L11;
        this.zzc.set(r3, r2);
    L11:
        return r2;
    L12:
        byte[] r4 = (byte[]) r0;
        String r5 = zzhcb.zzd(r4);
        if (zzhff.zzi(r4) == false) goto L15;
        this.zzc.set(r3, r5);
    L15:
        return r5;
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzhcm
    public final void zzi(zzhac r2) {
        zzdJ();
        this.zzc.add(r2);
        ((AbstractList) this).modCount++;
    }
}
