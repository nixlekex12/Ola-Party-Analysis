package com.google.android.gms.internal.auth;

import android.util.Base64;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
final class zzcy extends zzdc {
    final /* synthetic */ zzhu zza;

    zzcy(zzcz r7, String r8, Object r9, boolean r10, zzhu r11, byte[] r12) {
        this.zza = r11;
        super(r7, "getTokenRefactor__blocked_packages", r9, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    final Object zza(Object r4) {
        return zzhr.zzk(Base64.decode((String) r4, 3));
    L4:
        Log.e("PhenotypeFlag", "Invalid byte[] value for " + super.zzc() + ": " + ((String) r4));
        return null;
    }
}
