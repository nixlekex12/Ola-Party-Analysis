package com.google.android.gms.internal.measurement;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzhr extends zzhy {
    zzhr(zzhv r7, String r8, Long r9, boolean r10) {
        super(r7, r8, r9, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzhy
    @Nullable
    final /* bridge */ /* synthetic */ Object zza(Object r4) {
        return Long.valueOf(Long.parseLong((String) r4));
    L4:
        Log.e("PhenotypeFlag", "Invalid long value for " + super.zzc() + ": " + ((String) r4));
        return null;
    }
}
