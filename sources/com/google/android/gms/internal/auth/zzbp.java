package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.api.proxy.ProxyResponse;

/* JADX INFO: loaded from: classes3.dex */
final class zzbp extends zzbd {
    final /* synthetic */ zzbq zza;

    zzbp(zzbq r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.auth.zzbd, com.google.android.gms.internal.auth.zzbg
    public final void zzb(ProxyResponse r3) {
        this.zza.setResult(new zzbu(r3));
    }
}
