package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfzg extends zzgbv {
    final /* synthetic */ zzfzi zza;

    zzfzg(zzfzi r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgbv, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object r2) {
        return zzgab.zza(this.zza.zza.entrySet(), r2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzfzh(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgbv, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@CheckForNull Object r2) {
        if (contains(r2) == true) goto L6;
        return false;
    L6:
        Map.Entry r3 = (Map.Entry) r2;
        Objects.requireNonNull(r3);
        zzfzi r0 = this.zza;
        Object r4 = r3.getKey();
        zzfzv.zzo(r0.zzb, r4);
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgbv
    final Map zza() {
        return this.zza;
    }
}
