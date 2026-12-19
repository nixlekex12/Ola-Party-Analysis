package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzfzv extends zzfzy implements Serializable {
    private final transient Map zza;
    private transient int zzb;

    protected zzfzv(Map r2) {
        zzfyg.zze(r2.isEmpty());
        this.zza = r2;
    }

    static /* bridge */ /* synthetic */ int zzd(zzfzv r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ Map zzi(zzfzv r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ void zzn(zzfzv r0, int r1) {
        r0.zzb = r1;
    }

    static /* bridge */ /* synthetic */ void zzo(zzfzv r1, Object r2) {
        Object r3 = r1.zza.remove(r2);     // Catch: Throwable -> L5
    L6:
        Collection r4 = (Collection) r3;
        if (r4 == null) goto L12;
        int r0 = r4.size();
        r4.clear();
        r1.zzb -= r0;
        return;
    L12:
        return;
    L5:
        r3 = null;
        goto L6
    }

    abstract Collection zza();

    Collection zzb(Collection r1) {
        throw null;
    }

    Collection zzc(Object r1, Collection r2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    public final int zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfzy
    final Collection zzf() {
        return new zzfzx(this);
    }

    @Override // com.google.android.gms.internal.ads.zzfzy
    final Iterator zzg() {
        return new zzfzf(this);
    }

    final List zzh(Object r2, List r3, @CheckForNull zzfzs r4) {
        if ((r3 instanceof RandomAccess) == false) goto L6;
        return new zzfzo(this, r2, r3, r4);
    L6:
        return new zzfzu(this, r2, r3, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzfzy
    Map zzj() {
        throw null;
    }

    final Map zzk() {
        Map r0 = this.zza;
        if ((r0 instanceof NavigableMap) == false) goto L7;
        return new zzfzm(this, (NavigableMap) r0);
    L7:
        if ((r0 instanceof SortedMap) == false) goto L11;
        return new zzfzp(this, (SortedMap) r0);
    L11:
        return new zzfzi(this, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzfzy
    Set zzl() {
        throw null;
    }

    final Set zzm() {
        Map r0 = this.zza;
        if ((r0 instanceof NavigableMap) == false) goto L7;
        return new zzfzn(this, (NavigableMap) r0);
    L7:
        if ((r0 instanceof SortedMap) == false) goto L11;
        return new zzfzq(this, (SortedMap) r0);
    L11:
        return new zzfzl(this, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzgca
    public final void zzp() {
        Iterator r0 = this.zza.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Collection) r0.next()).clear();
        goto L4
    L6:
        this.zza.clear();
        this.zzb = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfzy, com.google.android.gms.internal.ads.zzgca
    public final boolean zzq(Object r3, Object r4) {
        Collection r0 = (Collection) this.zza.get(r3);
        if (r0 != null) goto L11;
        Collection r1 = zza();
        if (r1.add(r4) == false) goto L9;
        this.zzb++;
        this.zza.put(r3, r1);
        return true;
    L9:
        throw new AssertionError("New Collection violated the Collection spec");
    L11:
        if (r0.add(r4) == false) goto L14;
        this.zzb++;
        return true;
    L14:
        return false;
    }
}
