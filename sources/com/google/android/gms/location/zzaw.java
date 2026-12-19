package com.google.android.gms.location;

import com.google.android.gms.common.api.internal.RemoteCall;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzaw implements RemoteCall {
    private boolean zza;

    protected zzaw() {
        this.zza = true;
    }

    final void zza(boolean r1) {
        this.zza = false;
    }

    protected final boolean zzb() {
        return this.zza;
    }
}
