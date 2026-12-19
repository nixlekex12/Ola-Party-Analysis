package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zzaf extends zzah {
    final /* synthetic */ zzag zza;

    zzaf(zzag r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.auth.zzah, com.google.android.gms.auth.account.zzb
    public final void zzc(boolean r3) {
        zzag r0 = this.zza;
        if (r3 == false) goto L5;
        Status r4 = Status.RESULT_SUCCESS;
    L6:
        r0.setResult(new zzak(r4));
        return;
    L5:
        r4 = zzal.zza();
        goto L6
    }
}
