package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.auth.api.proxy.ProxyRequest;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbq extends zzbi {
    final /* synthetic */ ProxyRequest zza;

    zzbq(zzbt r1, GoogleApiClient r2, ProxyRequest r3) {
        this.zza = r3;
        super(r2);
    }

    @Override // com.google.android.gms.internal.auth.zzbi
    protected final void zza(Context r2, zzbh r3) throws RemoteException {
        r3.zze(new zzbp(this), this.zza);
    }
}
