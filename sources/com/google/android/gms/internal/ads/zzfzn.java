package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfzn extends zzfzq implements NavigableSet {
    final /* synthetic */ zzfzv zzb;

    zzfzn(zzfzv r1, NavigableMap r2) {
        this.zzb = r1;
        super(r1, r2);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public final Object ceiling(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zzd)).ceilingKey(r2);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        NavigableMap r1 = ((NavigableMap) ((SortedMap) this.zzd)).descendingMap();
        return new zzfzn(this.zzb, r1);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public final Object floor(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zzd)).floorKey(r2);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object r3, boolean r4) {
        NavigableMap r5 = ((NavigableMap) ((SortedMap) this.zzd)).headMap(r3, r4);
        return new zzfzn(this.zzb, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzfzq, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet headSet(Object r2) {
        return headSet(r2, false);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public final Object higher(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zzd)).higherKey(r2);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public final Object lower(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zzd)).lowerKey(r2);
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public final Object pollFirst() {
        return zzgbm.zza(iterator());
    }

    @Override // java.util.NavigableSet
    @CheckForNull
    public final Object pollLast() {
        return zzgbm.zza(descendingIterator());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object r3, boolean r4, Object r5, boolean r6) {
        NavigableMap r7 = ((NavigableMap) ((SortedMap) this.zzd)).subMap(r3, r4, r5, r6);
        return new zzfzn(this.zzb, r7);
    }

    @Override // com.google.android.gms.internal.ads.zzfzq, java.util.SortedSet, java.util.NavigableSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object r3, Object r4) {
        return subSet(r3, true, r4, false);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object r3, boolean r4) {
        NavigableMap r5 = ((NavigableMap) ((SortedMap) this.zzd)).tailMap(r3, r4);
        return new zzfzn(this.zzb, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzfzq, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet tailSet(Object r2) {
        return tailSet(r2, true);
    }

    @Override // com.google.android.gms.internal.ads.zzfzq
    final /* synthetic */ SortedMap zza() {
        return (NavigableMap) ((SortedMap) this.zzd);
    }
}
