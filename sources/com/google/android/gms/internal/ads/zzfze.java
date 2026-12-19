package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class zzfze extends zzfzv implements zzgbn {
    protected zzfze(Map r1) {
        super(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzfzv
    /* bridge */ /* synthetic */ Collection zza() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzfzv
    final Collection zzb(Collection r1) {
        return Collections.unmodifiableList(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzfzv
    final Collection zzc(Object r2, Collection r3) {
        return zzh(r2, (List) r3, null);
    }
}
