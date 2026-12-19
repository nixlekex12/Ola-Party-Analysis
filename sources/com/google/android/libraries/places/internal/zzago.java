package com.google.android.libraries.places.internal;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzago extends zzaes implements RandomAccess, zzagp {

    @Deprecated
    public static final zzagp zza = null;
    private static final zzago zzb = null;
    private final List zzc;

    static {
        zzago r0 = new zzago(false);
        zzb = r0;
        zza = r0;
    }

    public zzago() {
        this(10);
    }

    public zzago(int r2) {
        ArrayList r0 = new ArrayList(r2);
        super(true);
        this.zzc = r0;
    }

    private zzago(ArrayList r2) {
        super(true);
        this.zzc = r2;
    }

    private zzago(boolean r1) {
        super(false);
        this.zzc = Collections.emptyList();
    }

    private static String zzi(Object r1) {
        if ((r1 instanceof String) == false) goto L7;
        return (String) r1;
    L7:
        if ((r1 instanceof zzafe) == false) goto L11;
        return ((zzafe) r1).zzl(zzagi.zzb);
    L11:
        return zzagi.zzd((byte[]) r1);
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int r2, Object r3) {
        zza();
        this.zzc.add(r2, (String) r3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final boolean addAll(int r2, Collection r3) {
        zza();
        if ((r3 instanceof zzagp) == false) goto L5;
        r3 = ((zzagp) r3).zzh();
    L5:
        boolean r4 = this.zzc.addAll(r2, r3);
        ((AbstractList) this).modCount++;
        return r4;
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection r2) {
        return addAll(size(), r2);
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r1) {
        return zzg(r1);
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int r2) {
        zza();
        Object r3 = this.zzc.remove(r2);
        ((AbstractList) this).modCount++;
        return zzi(r3);
    }

    @Override // com.google.android.libraries.places.internal.zzaes, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r2, Object r3) {
        zza();
        List r0 = this.zzc;
        return zzi(r0.set(r2, (String) r3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.libraries.places.internal.zzagp
    public final zzagp zzd() {
        if (zzc() == true) goto L5;
        return this;
    L5:
        return new zzaio(this);
    }

    @Override // com.google.android.libraries.places.internal.zzagp
    public final Object zze(int r2) {
        return this.zzc.get(r2);
    }

    @Override // com.google.android.libraries.places.internal.zzagh
    public final /* bridge */ /* synthetic */ zzagh zzf(int r2) {
        if (r2 < size()) goto L7;
        ArrayList r0 = new ArrayList(r2);
        r0.addAll(this.zzc);
        return new zzago(r0);
    L7:
        throw new IllegalArgumentException();
    }

    public final String zzg(int r3) {
        Object r0 = this.zzc.get(r3);
        if ((r0 instanceof String) == false) goto L7;
        return (String) r0;
    L7:
        if ((r0 instanceof zzafe) == false) goto L12;
        zzafe r1 = (zzafe) r0;
        String r2 = r1.zzl(zzagi.zzb);
        if (r1.zzi() == false) goto L11;
        this.zzc.set(r3, r2);
    L11:
        return r2;
    L12:
        byte[] r4 = (byte[]) r0;
        String r5 = zzagi.zzd(r4);
        if (zzaix.zzd(r4) == false) goto L15;
        this.zzc.set(r3, r5);
    L15:
        return r5;
    }

    @Override // com.google.android.libraries.places.internal.zzagp
    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }
}
