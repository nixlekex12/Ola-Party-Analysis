package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

/* JADX INFO: loaded from: classes2.dex */
final class zaj implements GoogleApiClient.OnConnectionFailedListener {
    public final int zaa;
    public final GoogleApiClient zab;

    @Nullable
    public final GoogleApiClient.OnConnectionFailedListener zac;
    final /* synthetic */ zak zad;

    public zaj(zak r1, int r2, @Nullable GoogleApiClient r3, GoogleApiClient.OnConnectionFailedListener r4) {
        this.zad = r1;
        this.zaa = r2;
        this.zab = r3;
        this.zac = r4;
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(@NonNull ConnectionResult r3) {
        String.valueOf(r3);
        this.zad.zah(r3, this.zaa);
    }
}
