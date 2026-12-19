package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzfzl extends zzgbw {
    final /* synthetic */ zzfzv zza;

    zzfzl(zzfzv r1, Map r2) {
        this.zza = r1;
        super(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgbw, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        zzgbm.zzb(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection r2) {
        return this.zzd.keySet().containsAll(r2);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object r2) {
        if (this != r2) goto L4;
        return true;
    L4:
        if (this.zzd.keySet().equals(r2) == true) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.zzd.keySet().hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzgbw, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzfzk(this, this.zzd.entrySet().iterator());
    }

    @Override // com.google.android.gms.internal.ads.zzgbw, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object r3) {
        Collection r4 = (Collection) this.zzd.remove(r3);
        if (r4 == null) goto L8;
        int r0 = r4.size();
        r4.clear();
        zzfzv r5 = this.zza;
        zzfzv.zzn(r5, zzfzv.zzd(r5) - r0);
        if (r0 <= 0) goto L10;
        return true;
    L10:
        return false;
    L8:
        return false;
    }
}
