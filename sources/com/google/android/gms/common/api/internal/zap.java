package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.facebook.internal.u;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zap extends LifecycleCallback implements DialogInterface.OnCancelListener {
    protected volatile boolean zaa;
    protected final AtomicReference zab;
    protected final GoogleApiAvailability zac;
    private final Handler zad;

    @VisibleForTesting
    zap(LifecycleFragment r2, GoogleApiAvailability r3) {
        super(r2);
        this.zab = new AtomicReference(null);
        this.zad = new com.google.android.gms.internal.base.zau(Looper.getMainLooper());
        this.zac = r3;
    }

    private final void zaa(ConnectionResult r3, int r4) {
        this.zab.set(null);
        zab(r3, r4);
    }

    private final void zad() {
        this.zab.set(null);
        zac();
    }

    private static final int zae(@Nullable zam r0) {
        if (r0 != null) goto L6;
        return -1;
    L6:
        return r0.zaa();
    }

    static /* bridge */ /* synthetic */ void zaf(zap r0, ConnectionResult r1, int r2) {
        r0.zaa(r1, r2);
    }

    static /* bridge */ /* synthetic */ void zag(zap r0) {
        r0.zad();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onActivityResult(int r3, int r4, Intent r5) {
        zam r0 = (zam) this.zab.get();
        if (r3 == 1) goto L18;
        if (r3 != 2) goto L29;
        int r6 = this.zac.isGooglePlayServicesAvailable(getActivity());
        if (r6 != 0) goto L11;
        zad();
        return;
    L11:
        if (r0 != null) goto L14;
        return;
    L14:
        if (r0.zab().getErrorCode() != 18) goto L29;
        if (r6 != 18) goto L29;
        return;
    L29:
        if (r0 == null) goto L32;
        zaa(r0.zab(), r0.zaa());
        return;
    L32:
        return;
    L18:
        if (r4 != (-1)) goto L21;
        zad();
        return;
    L21:
        if (r4 != 0) goto L29;
        if (r0 != null) goto L24;
        return;
    L24:
        int r7 = 13;
        if (r5 == null) goto L27;
        r7 = r5.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
    L27:
        zaa(new ConnectionResult(r7, null, r0.zab().toString()), zae(r0));
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface r3) {
        zaa(new ConnectionResult(13, null), zae((zam) this.zab.get()));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onCreate(@Nullable Bundle r5) {
        super.onCreate(r5);
        if (r5 == null) goto L10;
        AtomicReference r0 = this.zab;
        if (r5.getBoolean("resolving_error", false) == false) goto L7;
        zam r2 = new zam(new ConnectionResult(r5.getInt("failed_status"), (PendingIntent) r5.getParcelable("failed_resolution")), r5.getInt("failed_client_id", -1));
    L8:
        r0.set(r2);
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onSaveInstanceState(Bundle r4) {
        super.onSaveInstanceState(r4);
        zam r0 = (zam) this.zab.get();
        if (r0 != null) goto L5;
        return;
    L5:
        r4.putBoolean("resolving_error", true);
        r4.putInt("failed_client_id", r0.zaa());
        r4.putInt("failed_status", r0.zab().getErrorCode());
        r4.putParcelable("failed_resolution", r0.zab().getResolution());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.zaa = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.zaa = false;
    }

    protected abstract void zab(ConnectionResult r1, int r2);

    protected abstract void zac();

    public final void zah(ConnectionResult r2, int r3) {
        zam r0 = new zam(r2, r3);
        AtomicReference r4 = this.zab;
    L4:
        if (u.a(r4, null, r0) == true) goto L5;
        if (r4.get() == null) goto L4;
        return;
    L5:
        this.zad.post(new zao(this, r0));
    }
}
