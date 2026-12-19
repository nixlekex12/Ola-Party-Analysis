package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfzm extends zzfzp implements NavigableMap {
    final /* synthetic */ zzfzv zzc;

    zzfzm(zzfzv r1, NavigableMap r2) {
        this.zzc = r1;
        super(r1, r2);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry ceilingEntry(Object r2) {
        Map.Entry r3 = ((NavigableMap) ((SortedMap) this.zza)).ceilingEntry(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return zza(r3);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Object ceilingKey(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zza)).ceilingKey(r2);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet descendingKeySet() {
        return (NavigableSet) super.zzh();
    }

    @Override // java.util.NavigableMap
    public final NavigableMap descendingMap() {
        NavigableMap r0 = ((NavigableMap) ((SortedMap) this.zza)).descendingMap();
        return new zzfzm(this.zzc, r0);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry firstEntry() {
        Map.Entry r0 = ((NavigableMap) ((SortedMap) this.zza)).firstEntry();
        if (r0 != null) goto L7;
        return null;
    L7:
        return zza(r0);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry floorEntry(Object r2) {
        Map.Entry r3 = ((NavigableMap) ((SortedMap) this.zza)).floorEntry(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return zza(r3);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Object floorKey(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zza)).floorKey(r2);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap headMap(Object r3, boolean r4) {
        NavigableMap r5 = ((NavigableMap) ((SortedMap) this.zza)).headMap(r3, r4);
        return new zzfzm(this.zzc, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzfzp, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap headMap(Object r2) {
        return headMap(r2, false);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry higherEntry(Object r2) {
        Map.Entry r3 = ((NavigableMap) ((SortedMap) this.zza)).higherEntry(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return zza(r3);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Object higherKey(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zza)).higherKey(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzfzp, com.google.android.gms.internal.ads.zzfzi, com.google.android.gms.internal.ads.zzgby, java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Set keySet() {
        return (NavigableSet) super.zzh();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry lastEntry() {
        Map.Entry r0 = ((NavigableMap) ((SortedMap) this.zza)).lastEntry();
        if (r0 != null) goto L7;
        return null;
    L7:
        return zza(r0);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry lowerEntry(Object r2) {
        Map.Entry r3 = ((NavigableMap) ((SortedMap) this.zza)).lowerEntry(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return zza(r3);
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Object lowerKey(Object r2) {
        return ((NavigableMap) ((SortedMap) this.zza)).lowerKey(r2);
    }

    @Override // java.util.NavigableMap
    public final NavigableSet navigableKeySet() {
        return (NavigableSet) super.zzh();
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry pollFirstEntry() {
        return zzc(entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    @CheckForNull
    public final Map.Entry pollLastEntry() {
        return zzc(descendingMap().entrySet().iterator());
    }

    @Override // java.util.NavigableMap
    public final NavigableMap subMap(Object r3, boolean r4, Object r5, boolean r6) {
        NavigableMap r7 = ((NavigableMap) ((SortedMap) this.zza)).subMap(r3, r4, r5, r6);
        return new zzfzm(this.zzc, r7);
    }

    @Override // com.google.android.gms.internal.ads.zzfzp, java.util.SortedMap, java.util.NavigableMap
    public final /* bridge */ /* synthetic */ SortedMap subMap(Object r3, Object r4) {
        return subMap(r3, true, r4, false);
    }

    @Override // java.util.NavigableMap
    public final NavigableMap tailMap(Object r3, boolean r4) {
        NavigableMap r5 = ((NavigableMap) ((SortedMap) this.zza)).tailMap(r3, r4);
        return new zzfzm(this.zzc, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzfzp, java.util.SortedMap, java.util.NavigableMap
    public final /* synthetic */ SortedMap tailMap(Object r2) {
        return tailMap(r2, true);
    }

    @CheckForNull
    final Map.Entry zzc(Iterator r4) {
        if (r4.hasNext() == true) goto L6;
        return null;
    L6:
        Map.Entry r0 = (Map.Entry) r4.next();
        Collection r1 = this.zzc.zza();
        r1.addAll((Collection) r0.getValue());
        r4.remove();
        return new zzgay(r0.getKey(), this.zzc.zzb(r1));
    }

    final NavigableSet zzd() {
        NavigableMap r0 = (NavigableMap) ((SortedMap) this.zza);
        return new zzfzn(this.zzc, r0);
    }

    @Override // com.google.android.gms.internal.ads.zzfzp, com.google.android.gms.internal.ads.zzgby
    final /* bridge */ /* synthetic */ Set zze() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    final /* synthetic */ SortedMap zzf() {
        return (NavigableMap) ((SortedMap) this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    final /* bridge */ /* synthetic */ SortedSet zzg() {
        return zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzfzp
    public final /* synthetic */ SortedSet zzh() {
        return (NavigableSet) super.zzh();
    }
}
