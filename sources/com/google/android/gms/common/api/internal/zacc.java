package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class zacc extends zap {
    private TaskCompletionSource zad;

    private zacc(LifecycleFragment r2) {
        super(r2, GoogleApiAvailability.getInstance());
        this.zad = new TaskCompletionSource();
        this.mLifecycleFragment.addCallback("GmsAvailabilityHelper", this);
    }

    public static zacc zaa(@NonNull Activity r2) {
        LifecycleFragment r3 = LifecycleCallback.getFragment(r2);
        zacc r0 = (zacc) r3.getCallbackOrNull("GmsAvailabilityHelper", zacc.class);
        if (r0 == null) goto L9;
        if (r0.zad.getTask().isComplete() == false) goto L7;
        r0.zad = new TaskCompletionSource();
    L7:
        return r0;
    L9:
        return new zacc(r3);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onDestroy() {
        super.onDestroy();
        this.zad.trySetException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zab(ConnectionResult r5, int r6) {
        String r7 = r5.getErrorMessage();
        if (r7 != null) goto L5;
        r7 = "Error connecting to Google Play services";
    L5:
        this.zad.setException(new ApiException(new Status(r5, r7, r5.getErrorCode())));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zac() {
        Activity r0 = this.mLifecycleFragment.getLifecycleActivity();
        if (r0 != null) goto L6;
        this.zad.trySetException(new ApiException(new Status(8)));
        return;
    L6:
        int r1 = this.zac.isGooglePlayServicesAvailable(r0);
        if (r1 != 0) goto L11;
        this.zad.trySetResult(null);
        return;
    L11:
        if (this.zad.getTask().isComplete() == true) goto L14;
        zah(new ConnectionResult(r1, null), 0);
        return;
    }

    public final Task zad() {
        return this.zad.getTask();
    }
}
