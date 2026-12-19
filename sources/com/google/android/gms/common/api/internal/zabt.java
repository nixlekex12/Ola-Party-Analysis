package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* JADX INFO: loaded from: classes2.dex */
final class zabt implements Runnable {
    final /* synthetic */ ConnectionResult zaa;
    final /* synthetic */ zabu zab;

    zabt(zabu r1, ConnectionResult r2) {
        this.zab = r1;
        this.zaa = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabu r0 = this.zab;
        zabq r1 = (zabq) GoogleApiManager.zar(r0.zaa).get(zabu.zab(r0));
        if (r1 != null) goto L6;
        return;
    L6:
        if (this.zaa.isSuccess() == false) goto L16;
        zabu.zac(this.zab, true);
        if (zabu.zaa(this.zab).requiresSignIn() == false) goto L18;
        zabu.zad(this.zab);
        return;
    L18:
        zabu r2 = this.zab;     // Catch: SecurityException -> L13
        zabu.zaa(r2).getRemoteService(null, zabu.zaa(r2).getScopesForConnectionlessNonSignIn());     // Catch: SecurityException -> L13
        return;
    L13:
        e = move-exception;
        Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
        zabu.zaa(this.zab).disconnect("Failed to get service from broker.");
        r1.zar(new ConnectionResult(10), null);
        return;
    L16:
        r1.zar(this.zaa, null);
    }
}
