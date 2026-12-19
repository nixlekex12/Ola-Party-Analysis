package com.google.android.gms.common.api.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zabu implements BaseGmsClient.ConnectionProgressReportCallbacks, zacs {
    final /* synthetic */ GoogleApiManager zaa;
    private final Api.Client zab;
    private final ApiKey zac;

    @Nullable
    private IAccountAccessor zad;

    @Nullable
    private Set zae;
    private boolean zaf;

    public zabu(GoogleApiManager r1, Api.Client r2, ApiKey r3) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
    }

    static /* bridge */ /* synthetic */ Api.Client zaa(zabu r0) {
        return r0.zab;
    }

    static /* bridge */ /* synthetic */ ApiKey zab(zabu r0) {
        return r0.zac;
    }

    static /* bridge */ /* synthetic */ void zac(zabu r0, boolean r1) {
        r0.zaf = true;
    }

    static /* bridge */ /* synthetic */ void zad(zabu r0) {
        r0.zag();
    }

    @WorkerThread
    private final void zag() {
        if (this.zaf == false) goto L8;
        IAccountAccessor r0 = this.zad;
        if (r0 == null) goto L9;
        this.zab.getRemoteService(r0, this.zae);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void onReportServiceBinding(@NonNull ConnectionResult r3) {
        GoogleApiManager.zad(this.zaa).post(new zabt(this, r3));
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    @WorkerThread
    public final void zae(ConnectionResult r3) {
        zabq r0 = (zabq) GoogleApiManager.zar(this.zaa).get(this.zac);
        if (r0 == null) goto L6;
        r0.zas(r3);
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zacs
    @WorkerThread
    public final void zaf(@Nullable IAccountAccessor r2, @Nullable Set r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L7;
        this.zad = r2;
        this.zae = r3;
        zag();
        return;
    L7:
        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
        zae(new ConnectionResult(4));
    }
}
