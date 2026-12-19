package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import androidx.collection.a;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public final class zabq implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zau {
    final /* synthetic */ GoogleApiManager zaa;
    private final Queue zab;

    @NotOnlyInitialized
    private final Api.Client zac;
    private final ApiKey zad;
    private final zaad zae;
    private final Set zaf;
    private final Map zag;
    private final int zah;

    @Nullable
    private final zact zai;
    private boolean zaj;
    private final List zak;

    @Nullable
    private ConnectionResult zal;
    private int zam;

    @WorkerThread
    public zabq(GoogleApiManager r4, GoogleApi r5) {
        this.zaa = r4;
        this.zab = new LinkedList();
        this.zaf = new HashSet();
        this.zag = new HashMap();
        this.zak = new ArrayList();
        this.zal = null;
        this.zam = 0;
        Api.Client r1 = r5.zab(GoogleApiManager.zad(r4).getLooper(), this);
        this.zac = r1;
        this.zad = r5.getApiKey();
        this.zae = new zaad();
        this.zah = r5.zaa();
        if (r1.requiresSignIn() == false) goto L6;
        this.zai = r5.zac(GoogleApiManager.zac(r4), GoogleApiManager.zad(r4));
        return;
    L6:
        this.zai = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @WorkerThread
    private final Feature zaB(@Nullable Feature[] r11) {
        if (r11 != null) goto L5;
    L23:
        return null;
    L5:
        if (r11.length == 0) goto L23;
        Feature[] r1 = this.zac.getAvailableFeatures();
        int r2 = 0;
        if (r1 != null) goto L10;
        r1 = new Feature[0];
    L10:
        a r3 = new a(r1.length);
        int r4 = 0;
    L12:
        if (r4 >= r1.length) goto L14;
        Feature r5 = r1[r4];
        r3.put(r5.getName(), Long.valueOf(r5.getVersion()));
        r4 = r4 + 1;
        goto L12
    L14:
        int r6 = r11.length;
    L15:
        if (r2 >= r6) goto L23;
        Feature r7 = r11[r2];
        Long r8 = (Long) r3.get(r7.getName());
        if (r8 == null) goto L22;
        if (r8.longValue() < r7.getVersion()) goto L22;
        r2 = r2 + 1;
    L22:
        return r7;
    }

    @WorkerThread
    private final void zaC(ConnectionResult r5) {
        Iterator r0 = this.zaf.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        zal r1 = (zal) r0.next();
        if (Objects.equal(r5, ConnectionResult.RESULT_SUCCESS) == false) goto L8;
        String r2 = this.zac.getEndpointPackageName();
    L9:
        r1.zac(this.zad, r5, r2);
        goto L4
    L8:
        r2 = null;
        goto L9
    L10:
        this.zaf.clear();
    }

    @WorkerThread
    private final void zaD(Status r3) {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        zaE(r3, null, false);
    }

    @WorkerThread
    private final void zaE(@Nullable Status r5, @Nullable Exception r6, boolean r7) {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        boolean r0 = false;
        if (r5 == null) goto L5;
        boolean r2 = false;
    L6:
        if (r6 != null) goto L9;
        r0 = true;
    L9:
        if (r2 == r0) goto L23;
        Iterator r1 = this.zab.iterator();
    L12:
        if (r1.hasNext() == false) goto L21;
        zai r3 = (zai) r1.next();
        if (r7 == false) goto L17;
        if (r3.zac != 2) goto L12;
    L17:
        if (r5 == null) goto L19;
        r3.zad(r5);
    L20:
        r1.remove();
        goto L12
    L19:
        r3.zae(r6);
        goto L20
    L21:
        return;
    L23:
        throw new IllegalArgumentException("Status XOR exception should be null");
    L5:
        r2 = true;
        goto L6
    }

    @WorkerThread
    private final void zaF() {
        ArrayList r0 = new ArrayList(this.zab);
        int r1 = r0.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L11;
        zai r3 = (zai) r0.get(r2);
        if (this.zac.isConnected() == false) goto L16;
        if (zaL(r3) == false) goto L10;
        this.zab.remove(r3);
    L10:
        r2 = r2 + 1;
        goto L3
    L16:
        return;
    }

    @WorkerThread
    private final void zaG() {
        zan();
        zaC(ConnectionResult.RESULT_SUCCESS);
        zaK();
        Iterator r0 = this.zag.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        zaci r1 = (zaci) r0.next();
        if (zaB(r1.zaa.getRequiredFeatures()) != null) goto L7;
        r1.zaa.registerListener(this.zac, new TaskCompletionSource());     // Catch: RemoteException -> L13 DeadObjectException -> L10
    L10:
        onConnectionSuspended(3);
        this.zac.disconnect("DeadObjectException thrown while calling register listener method.");
    L7:
        r0.remove();
    L11:
        zaF();
        zaI();
    }

    @WorkerThread
    private final void zaH(int r4) {
        zan();
        this.zaj = true;
        this.zae.zae(r4, this.zac.getLastDisconnectMessage());
        GoogleApiManager r5 = this.zaa;
        GoogleApiManager.zad(r5).sendMessageDelayed(Message.obtain(GoogleApiManager.zad(r5), 9, this.zad), 5000);
        GoogleApiManager r6 = this.zaa;
        GoogleApiManager.zad(r6).sendMessageDelayed(Message.obtain(GoogleApiManager.zad(r6), 11, this.zad), 120000);
        GoogleApiManager.zal(this.zaa).zac();
        Iterator r7 = this.zag.values().iterator();
    L4:
        if (r7.hasNext() == false) goto L6;
        ((zaci) r7.next()).zac.run();
        goto L4
    }

    private final void zaI() {
        GoogleApiManager.zad(this.zaa).removeMessages(12, this.zad);
        GoogleApiManager r0 = this.zaa;
        GoogleApiManager.zad(r0).sendMessageDelayed(GoogleApiManager.zad(r0).obtainMessage(12, this.zad), GoogleApiManager.zab(this.zaa));
    }

    @WorkerThread
    private final void zaJ(zai r3) {
        r3.zag(this.zae, zaz());
        r3.zaf(this);     // Catch: DeadObjectException -> L5
        return;
    L5:
        onConnectionSuspended(1);
        this.zac.disconnect("DeadObjectException thrown while running ApiCallRunner.");
    }

    @WorkerThread
    private final void zaK() {
        if (this.zaj == false) goto L6;
        GoogleApiManager.zad(this.zaa).removeMessages(11, this.zad);
        GoogleApiManager.zad(this.zaa).removeMessages(9, this.zad);
        this.zaj = false;
        return;
    }

    @WorkerThread
    private final boolean zaL(zai r8) {
        if ((r8 instanceof zac) == true) goto L6;
        zaJ(r8);
        return true;
    L6:
        zac r0 = (zac) r8;
        Feature r2 = zaB(r0.zab(this));
        if (r2 != null) goto L10;
        zaJ(r8);
        return true;
    L10:
        Log.w("GoogleApiManager", this.zac.getClass().getName() + " could not execute call because it requires feature (" + r2.getName() + ", " + r2.getVersion() + ").");
        if (GoogleApiManager.zaC(this.zaa) == true) goto L13;
    L22:
        r0.zae(new UnsupportedApiCallException(r2));
        return true;
    L13:
        if (r0.zaa(this) == false) goto L22;
        zabs r9 = new zabs(this.zad, r2, null);
        int r1 = this.zak.indexOf(r9);
        if (r1 < 0) goto L17;
        zabs r10 = (zabs) this.zak.get(r1);
        GoogleApiManager.zad(this.zaa).removeMessages(15, r10);
        GoogleApiManager r3 = this.zaa;
        GoogleApiManager.zad(r3).sendMessageDelayed(Message.obtain(GoogleApiManager.zad(r3), 15, r10), 5000);
        return false;
    L17:
        this.zak.add(r9);
        GoogleApiManager r4 = this.zaa;
        GoogleApiManager.zad(r4).sendMessageDelayed(Message.obtain(GoogleApiManager.zad(r4), 15, r9), 5000);
        GoogleApiManager r5 = this.zaa;
        GoogleApiManager.zad(r5).sendMessageDelayed(Message.obtain(GoogleApiManager.zad(r5), 16, r9), 120000);
        ConnectionResult r11 = new ConnectionResult(2, null);
        if (zaM(r11) == true) goto L25;
        this.zaa.zaE(r11, this.zah);
        return false;
    L25:
        return false;
    }

    @WorkerThread
    private final boolean zaM(@NonNull ConnectionResult r4) {
        Object r0 = GoogleApiManager.zaq();
        monitor-enter(r0);
        GoogleApiManager r1 = this.zaa;     // Catch: Throwable -> L15
        if (GoogleApiManager.zah(r1) != null) goto L7;
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L7:
        if (GoogleApiManager.zas(r1).contains(this.zad) == false) goto L12;
        GoogleApiManager.zah(this.zaa).zah(r4, this.zah);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return true;
    L15:
        th = move-exception;
        throw th;
    }

    @WorkerThread
    private final boolean zaN(boolean r3) {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        if (this.zac.isConnected() == true) goto L5;
    L13:
        return false;
    L5:
        if (this.zag.size() != 0) goto L13;
        if (this.zae.zag() == false) goto L11;
        if (r3 == false) goto L10;
        zaI();
    L10:
        return false;
    L11:
        this.zac.disconnect("Timing out service connection.");
        return true;
    }

    static /* bridge */ /* synthetic */ Api.Client zae(zabq r0) {
        return r0.zac;
    }

    static /* bridge */ /* synthetic */ ApiKey zag(zabq r0) {
        return r0.zad;
    }

    static /* bridge */ /* synthetic */ void zai(zabq r0, Status r1) {
        r0.zaD(r1);
    }

    static /* bridge */ /* synthetic */ void zaj(zabq r0) {
        r0.zaG();
    }

    static /* bridge */ /* synthetic */ void zak(zabq r0, int r1) {
        r0.zaH(r1);
    }

    static /* bridge */ /* synthetic */ void zal(zabq r1, zabs r2) {
        if (r1.zak.contains(r2) == true) goto L6;
        return;
    L6:
        if (r1.zaj == false) goto L8;
        return;
    L8:
        if (r1.zac.isConnected() == true) goto L11;
        r1.zao();
        return;
    L11:
        r1.zaF();
    }

    static /* bridge */ /* synthetic */ void zam(zabq r5, zabs r6) {
        if (r5.zak.remove(r6) == false) goto L17;
        GoogleApiManager.zad(r5.zaa).removeMessages(15, r6);
        GoogleApiManager.zad(r5.zaa).removeMessages(16, r6);
        Feature r7 = zabs.zaa(r6);
        ArrayList r0 = new ArrayList(r5.zab.size());
        Iterator r1 = r5.zab.iterator();
    L6:
        if (r1.hasNext() == false) goto L14;
        zai r2 = (zai) r1.next();
        if ((r2 instanceof zac) == false) goto L6;
        Feature[] r3 = ((zac) r2).zab(r5);
        if (r3 == null) goto L6;
        if (ArrayUtils.contains(r3, r7) == false) goto L6;
        r0.add(r2);
        goto L6
    L14:
        int r4 = r0.size();
        int r8 = 0;
    L15:
        if (r8 >= r4) goto L28;
        zai r9 = (zai) r0.get(r8);
        r5.zab.remove(r9);
        r9.zae(new UnsupportedApiCallException(r7));
        r8 = r8 + 1;
        goto L15
    L28:
        return;
    }

    static /* bridge */ /* synthetic */ boolean zax(zabq r0, boolean r1) {
        return r0.zaN(false);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(@Nullable Bundle r2) {
        if (Looper.myLooper() != GoogleApiManager.zad(this.zaa).getLooper()) goto L6;
        zaG();
        return;
    L6:
        GoogleApiManager.zad(this.zaa).post(new zabm(this));
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult r2) {
        zar(r2, null);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int r3) {
        if (Looper.myLooper() != GoogleApiManager.zad(this.zaa).getLooper()) goto L6;
        zaH(r3);
        return;
    L6:
        GoogleApiManager.zad(this.zaa).post(new zabn(this, r3));
    }

    @ResultIgnorabilityUnspecified
    @WorkerThread
    public final boolean zaA() {
        return zaN(true);
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void zaa(ConnectionResult r1, Api r2, boolean r3) {
        throw null;
    }

    public final int zab() {
        return this.zah;
    }

    @WorkerThread
    final int zac() {
        return this.zam;
    }

    @Nullable
    @WorkerThread
    public final ConnectionResult zad() {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        return this.zal;
    }

    public final Api.Client zaf() {
        return this.zac;
    }

    public final Map zah() {
        return this.zag;
    }

    @WorkerThread
    public final void zan() {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        this.zal = null;
    }

    @WorkerThread
    public final void zao() {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        if (this.zac.isConnected() == false) goto L5;
        return;
    L5:
        if (this.zac.isConnecting() == false) goto L24;
        return;
    L24:
        GoogleApiManager r1 = this.zaa;     // Catch: IllegalStateException -> L21
        int r2 = GoogleApiManager.zal(r1).zab(GoogleApiManager.zac(r1), this.zac);     // Catch: IllegalStateException -> L21
        if (r2 == 0) goto L12;
        ConnectionResult r3 = new ConnectionResult(r2, null);     // Catch: IllegalStateException -> L21
        Log.w("GoogleApiManager", "The service for " + this.zac.getClass().getName() + " is not available: " + r3.toString());     // Catch: IllegalStateException -> L21
        zar(r3, null);     // Catch: IllegalStateException -> L21
        return;
    L12:
        GoogleApiManager r4 = this.zaa;
        Api.Client r5 = this.zac;
        zabu r6 = new zabu(r4, r5, this.zad);
        if (r5.requiresSignIn() == false) goto L26;
        ((zact) Preconditions.checkNotNull(this.zai)).zae(r6);
    L26:
        this.zac.connect(r6);     // Catch: SecurityException -> L17
        return;
    L17:
        e = e;
        ConnectionResult r7 = new ConnectionResult(10);
    L19:
        zar(r7, e);
        return;
    L21:
        e = e;
        r7 = new ConnectionResult(10);
        goto L19
    }

    @WorkerThread
    public final void zap(zai r2) {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        if (this.zac.isConnected() == true) goto L5;
        this.zab.add(r2);
        ConnectionResult r3 = this.zal;
        if (r3 != null) goto L13;
    L16:
        zao();
        return;
    L13:
        if (r3.hasResolution() == false) goto L16;
        zar(this.zal, null);
        return;
    L5:
        if (zaL(r2) == false) goto L8;
        zaI();
        return;
    L8:
        this.zab.add(r2);
    }

    @WorkerThread
    final void zaq() {
        this.zam++;
    }

    @WorkerThread
    public final void zar(@NonNull ConnectionResult r6, @Nullable Exception r7) {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        zact r0 = this.zai;
        if (r0 == null) goto L5;
        r0.zaf();
    L5:
        zan();
        GoogleApiManager.zal(this.zaa).zac();
        zaC(r6);
        if ((this.zac instanceof com.google.android.gms.common.internal.service.zap) == false) goto L11;
        if (r6.getErrorCode() == 24) goto L11;
        GoogleApiManager.zat(this.zaa, true);
        GoogleApiManager r1 = this.zaa;
        GoogleApiManager.zad(r1).sendMessageDelayed(GoogleApiManager.zad(r1).obtainMessage(19), 300000);
    L11:
        if (r6.getErrorCode() != 4) goto L15;
        zaD(GoogleApiManager.zaf());
        return;
    L15:
        if (this.zab.isEmpty() == false) goto L19;
        this.zal = r6;
        return;
    L19:
        if (r7 == null) goto L23;
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        zaE(null, r7, false);
        return;
    L23:
        if (GoogleApiManager.zaC(this.zaa) == false) goto L41;
        zaE(GoogleApiManager.zag(this.zad, r6), null, true);
        if (this.zab.isEmpty() == false) goto L28;
        return;
    L28:
        if (zaM(r6) == false) goto L31;
        return;
    L31:
        if (this.zaa.zaE(r6, this.zah) == false) goto L33;
        return;
    L33:
        if (r6.getErrorCode() != 18) goto L36;
        this.zaj = true;
    L36:
        if (this.zaj == false) goto L39;
        GoogleApiManager r8 = this.zaa;
        GoogleApiManager.zad(r8).sendMessageDelayed(Message.obtain(GoogleApiManager.zad(r8), 9, this.zad), 5000);
        return;
    L39:
        zaD(GoogleApiManager.zag(this.zad, r6));
        return;
    L41:
        zaD(GoogleApiManager.zag(this.zad, r6));
    }

    @WorkerThread
    public final void zas(@NonNull ConnectionResult r6) {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        Api.Client r0 = this.zac;
        r0.disconnect("onSignInFailed for " + r0.getClass().getName() + " with " + String.valueOf(r6));
        zar(r6, null);
    }

    @WorkerThread
    public final void zat(zal r2) {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        this.zaf.add(r2);
    }

    @WorkerThread
    public final void zau() {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        if (this.zaj == false) goto L6;
        zao();
        return;
    }

    @WorkerThread
    public final void zav() {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        zaD(GoogleApiManager.zaa);
        this.zae.zaf();
        int r1 = 0;
        ListenerHolder.ListenerKey[] r0 = (ListenerHolder.ListenerKey[]) this.zag.keySet().toArray(new ListenerHolder.ListenerKey[0]);
        int r2 = r0.length;
    L3:
        if (r1 >= r2) goto L5;
        zap(new zah(r0[r1], new TaskCompletionSource()));
        r1 = r1 + 1;
        goto L3
    L5:
        zaC(new ConnectionResult(4));
        if (this.zac.isConnected() == false) goto L10;
        this.zac.onUserSignOut(new zabp(this));
        return;
    }

    @WorkerThread
    public final void zaw() {
        Preconditions.checkHandlerThread(GoogleApiManager.zad(this.zaa));
        if (this.zaj == false) goto L10;
        zaK();
        GoogleApiManager r0 = this.zaa;
        if (GoogleApiManager.zae(r0).isGooglePlayServicesAvailable(GoogleApiManager.zac(r0)) != 18) goto L7;
        Status r1 = new Status(21, "Connection timed out waiting for Google Play services update to complete.");
    L8:
        zaD(r1);
        this.zac.disconnect("Timing out connection while resuming.");
        return;
    L7:
        r1 = new Status(22, "API failed to connect while resuming due to an unknown error.");
        goto L8
    }

    final boolean zay() {
        return this.zac.isConnected();
    }

    public final boolean zaz() {
        return this.zac.requiresSignIn();
    }
}
