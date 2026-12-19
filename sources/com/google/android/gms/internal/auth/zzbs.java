package com.google.android.gms.internal.auth;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes3.dex */
final class zzbs extends zzbj {
    zzbs(zzbt r1, GoogleApiClient r2) {
        super(r2);
    }

    @Override // com.google.android.gms.internal.auth.zzbj
    protected final void zza(Context r1, zzbh r2) throws RemoteException {
        r2.zzd(new zzbr(this));
    }
}
