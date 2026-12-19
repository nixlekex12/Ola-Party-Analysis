package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes2.dex */
public final class zak extends zap {
    private final SparseArray zad;

    private zak(LifecycleFragment r2) {
        super(r2, GoogleApiAvailability.getInstance());
        this.zad = new SparseArray();
        this.mLifecycleFragment.addCallback("AutoManageHelper", this);
    }

    public static zak zaa(LifecycleActivity r2) {
        LifecycleFragment r3 = LifecycleCallback.getFragment(r2);
        zak r0 = (zak) r3.getCallbackOrNull("AutoManageHelper", zak.class);
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new zak(r3);
    }

    @Nullable
    private final zaj zai(int r2) {
        if (this.zad.size() > r2) goto L6;
        return null;
    L6:
        SparseArray r0 = this.zad;
        return (zaj) r0.get(r0.keyAt(r2));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void dump(String r5, FileDescriptor r6, PrintWriter r7, String[] r8) {
        int r0 = 0;
    L4:
        if (r0 >= this.zad.size()) goto L9;
        zaj r1 = zai(r0);
        if (r1 == null) goto L8;
        r7.append(r5).append("GoogleApiClient #").print(r1.zaa);
        r7.println(":");
        String r2 = String.valueOf(r5);
        r1.zab.dump(r2.concat("  "), r6, r7, r8);
    L8:
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStart() {
        super.onStart();
        String.valueOf(this.zad);
        if (this.zab.get() != null) goto L11;
        int r0 = 0;
    L6:
        if (r0 >= this.zad.size()) goto L15;
        zaj r1 = zai(r0);
        if (r1 == null) goto L10;
        r1.zab.connect();
    L10:
        r0 = r0 + 1;
        goto L6
    L15:
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zap, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void onStop() {
        super.onStop();
        int r0 = 0;
    L4:
        if (r0 >= this.zad.size()) goto L9;
        zaj r1 = zai(r0);
        if (r1 == null) goto L8;
        r1.zab.disconnect();
    L8:
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zab(ConnectionResult r3, int r4) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (r4 >= 0) goto L6;
        Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
        return;
    L6:
        zaj r0 = (zaj) this.zad.get(r4);
        if (r0 == null) goto L12;
        zae(r4);
        GoogleApiClient.OnConnectionFailedListener r5 = r0.zac;
        if (r5 == null) goto L13;
        r5.onConnectionFailed(r3);
        return;
    L13:
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zap
    protected final void zac() {
        int r0 = 0;
    L4:
        if (r0 >= this.zad.size()) goto L9;
        zaj r1 = zai(r0);
        if (r1 == null) goto L8;
        r1.zab.connect();
    L8:
        r0 = r0 + 1;
        goto L4
    }

    public final void zad(int r4, GoogleApiClient r5, @Nullable GoogleApiClient.OnConnectionFailedListener r6) {
        Preconditions.checkNotNull(r5, "GoogleApiClient instance cannot be null");
        String r1 = "Already managing a GoogleApiClient with id " + r4;
        if (this.zad.indexOfKey(r4) >= 0) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, r1);
        zam r2 = (zam) this.zab.get();
        String.valueOf(r2);
        zaj r3 = new zaj(this, r4, r5, r6);
        r5.registerConnectionFailedListener(r3);
        this.zad.put(r4, r3);
        if (this.zaa == false) goto L11;
        if (r2 != null) goto L12;
        "connecting ".concat(r5.toString());
        r5.connect();
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void zae(int r3) {
        zaj r0 = (zaj) this.zad.get(r3);
        this.zad.remove(r3);
        if (r0 == null) goto L6;
        r0.zab.unregisterConnectionFailedListener(r0);
        r0.zab.disconnect();
        return;
    }
}
