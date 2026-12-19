package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
final class zaat implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    final /* synthetic */ zaaw zaa;

    /* synthetic */ zaat(zaaw r1, zaas r2) {
        this.zaa = r1;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(@Nullable Bundle r3) {
        ClientSettings r4 = (ClientSettings) Preconditions.checkNotNull(zaaw.zal(this.zaa));
        ((com.google.android.gms.signin.zae) Preconditions.checkNotNull(zaaw.zan(this.zaa))).zad(new zaar(this.zaa));
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r2) {
        zaaw.zap(this.zaa).lock();
    L9:
        th = move-exception;
        zaaw.zap(this.zaa).unlock();
        throw th;
    L4:
        if (zaaw.zay(this.zaa, r2) == false) goto L6;
        zaaw.zaq(this.zaa);     // Catch: Throwable -> L9
        zaaw.zau(this.zaa);     // Catch: Throwable -> L9
    L7:
        zaaw.zap(this.zaa).unlock();
        return;
    L6:
        zaaw.zas(this.zaa, r2);     // Catch: Throwable -> L9
        goto L7
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int r1) {
    }
}
