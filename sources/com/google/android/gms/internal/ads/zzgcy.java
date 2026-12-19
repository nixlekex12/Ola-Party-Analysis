package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcy extends zzgdd {
    final /* synthetic */ Set zza;
    final /* synthetic */ Set zzb;

    zzgcy(Set r1, Set r2) {
        this.zza = r1;
        this.zzb = r2;
        super(null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object r2) {
        if (this.zza.contains(r2) == true) goto L5;
        return false;
    L5:
        if (this.zzb.contains(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection r2) {
        if (this.zza.containsAll(r2) == true) goto L5;
        return false;
    L5:
        if (this.zzb.containsAll(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.zzb, this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgdd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new zzgcx(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        Iterator r0 = this.zza.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r2 = r0.next();
        if (this.zzb.contains(r2) == false) goto L4;
        r1 = r1 + 1;
        goto L4
    L8:
        return r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgdd
    public final zzgdi zza() {
        return new zzgcx(this);
    }
}
