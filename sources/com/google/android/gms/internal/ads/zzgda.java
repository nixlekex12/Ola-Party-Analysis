package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgda extends zzgcz implements SortedSet {
    zzgda(SortedSet r1, zzfyh r2) {
        super(r1, r2);
    }

    @Override // java.util.SortedSet
    @CheckForNull
    public final Comparator comparator() {
        return ((SortedSet) this.zza).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator r0 = this.zza.iterator();
        r0.getClass();
        zzfyh r1 = this.zzb;
        r1.getClass();
    L4:
        if (r0.hasNext() == false) goto L9;
        Object r2 = r0.next();
        if (r1.zza(r2) == false) goto L4;
        return r2;
    L9:
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object r3) {
        return new zzgda(((SortedSet) this.zza).headSet(r3), this.zzb);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet r0 = (SortedSet) this.zza;
    L3:
        zzfyh r1 = this.zzb;
        Object r2 = r0.last();
        if (r1.zza(r2) == true) goto L5;
        r0 = r0.headSet(r2);
        goto L3
    L5:
        return r2;
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object r3, Object r4) {
        return new zzgda(((SortedSet) this.zza).subSet(r3, r4), this.zzb);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object r3) {
        return new zzgda(((SortedSet) this.zza).tailSet(r3), this.zzb);
    }
}
