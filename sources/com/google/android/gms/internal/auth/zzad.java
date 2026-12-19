package com.google.android.gms.internal.auth;

import android.accounts.Account;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zzad extends zzah {
    final /* synthetic */ zzae zza;

    zzad(zzae r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.auth.zzah, com.google.android.gms.auth.account.zzb
    public final void zzb(@Nullable Account r4) {
        zzae r0 = this.zza;
        if (r4 == null) goto L5;
        Status r2 = Status.RESULT_SUCCESS;
    L6:
        r0.setResult(new zzai(r2, r4));
        return;
    L5:
        r2 = zzal.zza();
        goto L6
    }
}
