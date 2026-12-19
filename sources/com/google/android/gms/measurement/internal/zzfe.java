package com.google.android.gms.measurement.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfe extends zzkw {
    public zzfe(zzli r1) {
        super(r1);
    }

    public final boolean zza() {
        zzW();
        ConnectivityManager r0 = (ConnectivityManager) this.zzs.zzav().getSystemService("connectivity");
        NetworkInfo r1 = null;
        if (r0 != null) goto L14;
    L7:
        if (r1 != null) goto L9;
        return false;
    L9:
        if (r1.isConnected() == false) goto L16;
        return true;
    L16:
        return false;
    L14:
        r1 = r0.getActiveNetworkInfo();     // Catch: SecurityException -> L6
        goto L7
    }

    @Override // com.google.android.gms.measurement.internal.zzkw
    protected final boolean zzb() {
        return false;
    }
}
