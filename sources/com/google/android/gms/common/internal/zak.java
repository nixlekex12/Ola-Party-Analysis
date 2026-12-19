package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public final class zak implements Handler.Callback {

    @VisibleForTesting
    final ArrayList zaa;

    @NotOnlyInitialized
    private final zaj zab;
    private final ArrayList zac;
    private final ArrayList zad;
    private volatile boolean zae;
    private final AtomicInteger zaf;
    private boolean zag;
    private final Handler zah;
    private final Object zai;

    public zak(Looper r3, zaj r4) {
        this.zac = new ArrayList();
        this.zaa = new ArrayList();
        this.zad = new ArrayList();
        this.zae = false;
        this.zaf = new AtomicInteger(0);
        this.zag = false;
        this.zai = new Object();
        this.zab = r4;
        this.zah = new com.google.android.gms.internal.base.zau(r3, this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r4) {
        int r0 = r4.what;
        if (r0 != 1) goto L18;
        GoogleApiClient.ConnectionCallbacks r5 = (GoogleApiClient.ConnectionCallbacks) r4.obj;
        Object r2 = this.zai;
        monitor-enter(r2);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (this.zae == true) goto L9;
    L13:
        monitor-exit(r2);     // Catch: Throwable -> L15
        return true;
    L9:
        if (this.zab.isConnected() == false) goto L13;
        if (this.zac.contains(r5) == false) goto L13;
        r5.onConnected(null);     // Catch: Throwable -> L15
        goto L13
    L18:
        Log.wtf("GmsClientEvents", "Don't know how to handle message: " + r0, new Exception());
        return false;
    }

    public final void zaa() {
        this.zae = false;
        this.zaf.incrementAndGet();
    }

    public final void zab() {
        this.zae = true;
    }

    @VisibleForTesting
    public final void zac(ConnectionResult r6) {
        Preconditions.checkHandlerThread(this.zah, "onConnectionFailure must only be called on the Handler thread");
        this.zah.removeMessages(1);
        Object r0 = this.zai;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.zad);     // Catch: Throwable -> L19
        int r2 = this.zaf.get();     // Catch: Throwable -> L19
        Iterator r3 = r1.iterator();     // Catch: Throwable -> L19
    L6:
        if (r3.hasNext() == false) goto L17;
        GoogleApiClient.OnConnectionFailedListener r4 = (GoogleApiClient.OnConnectionFailedListener) r3.next();     // Catch: Throwable -> L19
        if (this.zae == false) goto L15;
        if (this.zaf.get() != r2) goto L15;
        if (this.zad.contains(r4) == false) goto L6;
        r4.onConnectionFailed(r6);     // Catch: Throwable -> L19
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L17:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    public final void zad(@Nullable Bundle r6) {
        Preconditions.checkHandlerThread(this.zah, "onConnectionSuccess must only be called on the Handler thread");
        Object r0 = this.zai;
        monitor-enter(r0);
        Preconditions.checkState(!this.zag);     // Catch: Throwable -> L20
        this.zah.removeMessages(1);     // Catch: Throwable -> L20
        this.zag = true;     // Catch: Throwable -> L20
        Preconditions.checkState(this.zaa.isEmpty());     // Catch: Throwable -> L20
        ArrayList r1 = new ArrayList(this.zac);     // Catch: Throwable -> L20
        int r2 = this.zaf.get();     // Catch: Throwable -> L20
        Iterator r3 = r1.iterator();     // Catch: Throwable -> L20
    L6:
        if (r3.hasNext() == false) goto L17;
        GoogleApiClient.ConnectionCallbacks r4 = (GoogleApiClient.ConnectionCallbacks) r3.next();     // Catch: Throwable -> L20
        if (this.zae == false) goto L17;
        if (this.zab.isConnected() == false) goto L17;
        if (this.zaf.get() != r2) goto L17;
        if (this.zaa.contains(r4) == true) goto L6;
        r4.onConnected(r6);     // Catch: Throwable -> L20
    L17:
        this.zaa.clear();     // Catch: Throwable -> L20
        this.zag = false;     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }

    @VisibleForTesting
    public final void zae(int r6) {
        Preconditions.checkHandlerThread(this.zah, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.zah.removeMessages(1);
        Object r0 = this.zai;
        monitor-enter(r0);
        this.zag = true;     // Catch: Throwable -> L18
        ArrayList r1 = new ArrayList(this.zac);     // Catch: Throwable -> L18
        int r2 = this.zaf.get();     // Catch: Throwable -> L18
        Iterator r3 = r1.iterator();     // Catch: Throwable -> L18
    L6:
        if (r3.hasNext() == false) goto L15;
        GoogleApiClient.ConnectionCallbacks r4 = (GoogleApiClient.ConnectionCallbacks) r3.next();     // Catch: Throwable -> L18
        if (this.zae == false) goto L15;
        if (this.zaf.get() != r2) goto L15;
        if (this.zac.contains(r4) == false) goto L6;
        r4.onConnectionSuspended(r6);     // Catch: Throwable -> L18
    L15:
        this.zaa.clear();     // Catch: Throwable -> L18
        this.zag = false;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public final void zaf(GoogleApiClient.ConnectionCallbacks r6) {
        Preconditions.checkNotNull(r6);
        Object r0 = this.zai;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.zac.contains(r6) == false) goto L7;
        Log.w("GmsClientEvents", "registerConnectionCallbacks(): listener " + String.valueOf(r6) + " is already registered");     // Catch: Throwable -> L13
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L13
        if (this.zab.isConnected() == false) goto L18;
        Handler r1 = this.zah;
        r1.sendMessage(r1.obtainMessage(1, r6));
        return;
    L18:
        return;
    L7:
        this.zac.add(r6);     // Catch: Throwable -> L13
        goto L8
    }

    public final void zag(GoogleApiClient.OnConnectionFailedListener r5) {
        Preconditions.checkNotNull(r5);
        Object r0 = this.zai;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zad.contains(r5) == false) goto L7;
        Log.w("GmsClientEvents", "registerConnectionFailedListener(): listener " + String.valueOf(r5) + " is already registered");     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        this.zad.add(r5);     // Catch: Throwable -> L10
        goto L8
    }

    public final void zah(GoogleApiClient.ConnectionCallbacks r5) {
        Preconditions.checkNotNull(r5);
        Object r0 = this.zai;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.zac.remove(r5) == true) goto L8;
        Log.w("GmsClientEvents", "unregisterConnectionCallbacks(): listener " + String.valueOf(r5) + " not found");     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L8:
        if (this.zag == false) goto L10;
        this.zaa.add(r5);     // Catch: Throwable -> L12
        goto L10
    }

    public final void zai(GoogleApiClient.OnConnectionFailedListener r5) {
        Preconditions.checkNotNull(r5);
        Object r0 = this.zai;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zad.remove(r5) == true) goto L7;
        Log.w("GmsClientEvents", "unregisterConnectionFailedListener(): listener " + String.valueOf(r5) + " not found");     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public final boolean zaj(GoogleApiClient.ConnectionCallbacks r3) {
        Preconditions.checkNotNull(r3);
        Object r0 = this.zai;
        monitor-enter(r0);
        boolean r4 = this.zac.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public final boolean zak(GoogleApiClient.OnConnectionFailedListener r3) {
        Preconditions.checkNotNull(r3);
        Object r0 = this.zai;
        monitor-enter(r0);
        boolean r4 = this.zad.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }
}
