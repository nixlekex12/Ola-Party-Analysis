package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzju extends zzjn implements Set {

    @CheckForNull
    private transient zzjq zza;

    zzju() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object r5) {
        if (r5 != this) goto L5;
        return true;
    L5:
        if (r5 != this) goto L8;
        return true;
    L8:
        if ((r5 instanceof Set) == false) goto L16;
        Set r6 = (Set) r5;
        if (size() != r6.size()) goto L16;
        if (containsAll(r6) == false) goto L16;
        return true;
    L16:
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzkk.zza(this);
    }

    @Override // com.google.android.libraries.places.internal.zzjn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return zze();
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    public zzjq zzd() {
        zzjq r0 = this.zza;
        if (r0 != null) goto L6;
        zzjq r1 = zzh();
        this.zza = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.android.libraries.places.internal.zzjn
    public abstract zzkn zze();

    zzjq zzh() {
        Object[] r0 = toArray();
        int r1 = zzjq.zzd;
        return zzjq.zzi(r0, r0.length);
    }
}
