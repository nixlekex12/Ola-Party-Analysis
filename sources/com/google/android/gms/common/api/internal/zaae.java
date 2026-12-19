package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.collection.b;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes2.dex */
public final class zaae extends zap {
    private final b zad;
    private final GoogleApiManager zae;

    @VisibleForTesting
    zaae(LifecycleFragment r1, GoogleApiManager r2, GoogleApiAvailability r3) {
        super(r1, r3);
        this.zad = new b();
        this.zae = r2;
        this.mLifecycleFragment.addCallback("ConnectionlessLifecycleHelper", this);
    }

    @MainThread
    public static void zad(Activity r2, GoogleApiManager r3, ApiKey r4) {
        LifecycleFragment r5 = LifecycleCallback.getFragment(r2);
        zaae r0 = (zaae) r5.getCallbackOrNull("ConnectionlessLifecycleHelper", zaae.class);
        if (r0 != null) goto L5;
        r0 = new zaae(r5, r3, GoogleApiAvailability.getInstance());
    L5:
        Preconditions.checkNotNull(r4, "ApiKey cannot be null");
        r0.zad.add(r4);
        r3.zaA(r0);
    }

    private final void zae() {
        if (this.zad.isEmpty() == true) goto L6;
        this.zae.zaA(this);
        return;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onResume() {
        super.onResume();
        zae();
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        zae();
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        super.onStop();
        this.zae.zaB(this);
    }

    final b zaa() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zab(ConnectionResult r2, int r3) {
        this.zae.zax(r2, r3);
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zac() {
        this.zae.zay();
    }
}
