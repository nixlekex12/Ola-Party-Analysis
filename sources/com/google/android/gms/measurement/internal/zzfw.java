package com.google.android.gms.measurement.internal;

import androidx.collection.f;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzfw extends f {
    final /* synthetic */ zzfz zza;

    zzfw(zzfz r1, int r2) {
        this.zza = r1;
        super(20);
    }

    @Override // androidx.collection.f
    protected final /* bridge */ /* synthetic */ Object create(Object r2) {
        String r3 = (String) r2;
        Preconditions.checkNotEmpty(r3);
        return zzfz.zzd(this.zza, r3);
    }
}
