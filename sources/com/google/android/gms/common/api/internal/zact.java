package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zact extends com.google.android.gms.signin.internal.zac implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
    private static final Api.AbstractClientBuilder zaa = null;
    private final Context zab;
    private final Handler zac;
    private final Api.AbstractClientBuilder zad;
    private final Set zae;
    private final ClientSettings zaf;
    private com.google.android.gms.signin.zae zag;
    private zacs zah;

    static {
        zaa = com.google.android.gms.signin.zad.zac;
    }

    @WorkerThread
    public zact(Context r2, Handler r3, @NonNull ClientSettings r4) {
        Api.AbstractClientBuilder r0 = zaa;
        this.zab = r2;
        this.zac = r3;
        this.zaf = (ClientSettings) Preconditions.checkNotNull(r4, "ClientSettings must not be null");
        this.zae = r4.getRequiredScopes();
        this.zad = r0;
    }

    static /* bridge */ /* synthetic */ zacs zac(zact r0) {
        return r0.zah;
    }

    static /* bridge */ /* synthetic */ void zad(zact r3, com.google.android.gms.signin.internal.zak r4) {
        ConnectionResult r0 = r4.zaa();
        if (r0.isSuccess() == false) goto L7;
        com.google.android.gms.common.internal.zav r5 = (com.google.android.gms.common.internal.zav) Preconditions.checkNotNull(r4.zab());
        r0 = r5.zaa();
        if (r0.isSuccess() == true) goto L10;
        String r6 = String.valueOf(r0);
        Exception r1 = new Exception();
        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(r6), r1);
        goto L7
    L10:
        r3.zah.zaf(r5.zab(), r3.zae);
    L8:
        r3.zag.disconnect();
        return;
    L7:
        r3.zah.zae(r0);
        goto L8
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    @WorkerThread
    public final void onConnected(@Nullable Bundle r1) {
        this.zag.zad(this);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult r2) {
        this.zah.zae(r2);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    @WorkerThread
    public final void onConnectionSuspended(int r1) {
        this.zag.disconnect();
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(com.google.android.gms.signin.internal.zak r3) {
        this.zac.post(new zacr(this, r3));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    @WorkerThread
    public final void zae(zacs r10) {
        com.google.android.gms.signin.zae r0 = this.zag;
        if (r0 == null) goto L5;
        r0.disconnect();
    L5:
        this.zaf.zae(Integer.valueOf(System.identityHashCode(this)));
        Api.AbstractClientBuilder r2 = this.zad;
        Context r3 = this.zab;
        Looper r4 = this.zac.getLooper();
        ClientSettings r5 = this.zaf;
        this.zag = r2.buildClient(r3, r4, r5, r5.zaa(), this, this);
        this.zah = r10;
        Set r11 = this.zae;
        if (r11 != null) goto L8;
    L12:
        this.zac.post(new zacq(this));
        return;
    L8:
        if (r11.isEmpty() == true) goto L12;
        this.zag.zab();
    }

    public final void zaf() {
        com.google.android.gms.signin.zae r0 = this.zag;
        if (r0 == null) goto L6;
        r0.disconnect();
        return;
    }
}
