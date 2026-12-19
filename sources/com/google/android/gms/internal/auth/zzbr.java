package com.google.android.gms.internal.auth;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
final class zzbr extends zzbd {
    final /* synthetic */ zzbs zza;

    zzbr(zzbs r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzc(String r3) {
        if (r3 == null) goto L5;
        this.zza.setResult(new zzbv(r3));
        return;
    L5:
        this.zza.setResult(new zzbv(new Status(3006)));
    }
}
