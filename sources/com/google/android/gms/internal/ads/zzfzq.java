package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzfzq extends zzfzl implements SortedSet {
    final /* synthetic */ zzfzv zzc;

    zzfzq(zzfzv r1, SortedMap r2) {
        this.zzc = r1;
        super(r1, r2);
    }

    @Override // java.util.SortedSet
    @CheckForNull
    public final Comparator comparator() {
        return zza().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return zza().firstKey();
    }

    public SortedSet headSet(Object r3) {
        SortedMap r4 = zza().headMap(r3);
        return new zzfzq(this.zzc, r4);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return zza().lastKey();
    }

    public SortedSet subSet(Object r3, Object r4) {
        SortedMap r5 = zza().subMap(r3, r4);
        return new zzfzq(this.zzc, r5);
    }

    public SortedSet tailSet(Object r3) {
        SortedMap r4 = zza().tailMap(r3);
        return new zzfzq(this.zzc, r4);
    }

    SortedMap zza() {
        return (SortedMap) this.zzd;
    }
}
