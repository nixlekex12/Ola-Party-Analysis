package com.google.android.gms.internal.auth;

import android.util.Log;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzcw extends zzdc {
    zzcw(zzcz r7, String r8, Boolean r9, boolean r10) {
        super(r7, r8, r9, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.zzdc
    @Nullable
    final /* bridge */ /* synthetic */ Object zza(Object r4) {
        if (zzcb.zzc.matcher(r4).matches() == false) goto L6;
        return Boolean.TRUE;
    L6:
        if (zzcb.zzd.matcher(r4).matches() == true) goto L11;
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.zzc() + ": " + ((String) r4));
        return null;
    L11:
        return Boolean.FALSE;
    }
}
