package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
final class zabb implements ResultCallback {
    final /* synthetic */ StatusPendingResult zaa;
    final /* synthetic */ boolean zab;
    final /* synthetic */ GoogleApiClient zac;
    final /* synthetic */ zabe zad;

    zabb(zabe r1, StatusPendingResult r2, boolean r3, GoogleApiClient r4) {
        this.zad = r1;
        this.zaa = r2;
        this.zab = r3;
        this.zac = r4;
    }

    @Override // com.google.android.gms.common.api.ResultCallback
    public final /* bridge */ /* synthetic */ void onResult(@NonNull Result r2) {
        Status r3 = (Status) r2;
        Storage.getInstance(zabe.zae(this.zad)).zac();
        if (r3.isSuccess() == true) goto L5;
    L7:
        this.zaa.setResult(r3);
        if (this.zab == false) goto L11;
        this.zac.disconnect();
        return;
    L11:
        return;
    L5:
        if (this.zad.isConnected() == false) goto L7;
        zabe r0 = this.zad;
        r0.disconnect();
        r0.connect();
        goto L7
    }
}
