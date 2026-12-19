package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzfzp extends zzfzi implements SortedMap {

    @CheckForNull
    SortedSet zzd;
    final /* synthetic */ zzfzv zze;

    zzfzp(zzfzv r1, SortedMap r2) {
        this.zze = r1;
        super(r1, r2);
    }

    @Override // java.util.SortedMap
    @CheckForNull
    public final Comparator comparator() {
        return zzf().comparator();
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return zzf().firstKey();
    }

    public SortedMap headMap(Object r3) {
        SortedMap r4 = zzf().headMap(r3);
        return new zzfzp(this.zze, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzfzi, com.google.android.gms.internal.ads.zzgby, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return zzh();
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return zzf().lastKey();
    }

    public SortedMap subMap(Object r3, Object r4) {
        SortedMap r5 = zzf().subMap(r3, r4);
        return new zzfzp(this.zze, r5);
    }

    public SortedMap tailMap(Object r3) {
        SortedMap r4 = zzf().tailMap(r3);
        return new zzfzp(this.zze, r4);
    }

    @Override // com.google.android.gms.internal.ads.zzgby
    /* bridge */ /* synthetic */ Set zze() {
        return zzg();
    }

    SortedMap zzf() {
        return (SortedMap) this.zza;
    }

    SortedSet zzg() {
        return new zzfzq(this.zze, zzf());
    }

    public SortedSet zzh() {
        SortedSet r0 = this.zzd;
        if (r0 != null) goto L6;
        SortedSet r1 = zzg();
        this.zzd = r1;
        return r1;
    L6:
        return r0;
    }
}
