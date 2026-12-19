package com.google.android.gms.internal.auth;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzcx extends zzdc {
    zzcx(zzcz r7, String r8, Double r9, boolean r10) {
        super(r7, r8, r9, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    @Nullable
    final /* bridge */ /* synthetic */ Object zza(Object r4) {
        return Double.valueOf(Double.parseDouble((String) r4));
    L4:
        Log.e("PhenotypeFlag", "Invalid double value for " + super.zzc() + ": " + ((String) r4));
        return null;
    }
}
