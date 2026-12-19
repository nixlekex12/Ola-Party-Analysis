package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.service.Common;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes2.dex */
public final class zabe extends GoogleApiClient implements zabz {

    @VisibleForTesting
    final Queue zaa;

    @Nullable
    @VisibleForTesting
    zabx zab;
    final Map zac;
    Set zad;
    final ClientSettings zae;
    final Map zaf;
    final Api.AbstractClientBuilder zag;

    @Nullable
    Set zah;
    final zadc zai;
    private final Lock zaj;
    private final com.google.android.gms.common.internal.zak zak;

    @Nullable
    private zaca zal;
    private final int zam;
    private final Context zan;
    private final Looper zao;
    private volatile boolean zap;
    private long zaq;
    private long zar;
    private final zabc zas;
    private final GoogleApiAvailability zat;
    private final ListenerHolders zau;
    private final ArrayList zav;
    private Integer zaw;
    private final com.google.android.gms.common.internal.zaj zax;

    public zabe(Context r3, Lock r4, Looper r5, ClientSettings r6, GoogleApiAvailability r7, Api.AbstractClientBuilder r8, Map r9, List r10, List r11, Map r12, int r13, int r14, ArrayList r15) {
        this.zaa = new LinkedList();
        if (true == ClientLibraryUtils.isPackageSide()) goto L5;
        long r0 = 120000;
    L6:
        this.zaq = r0;
        this.zar = 5000;
        this.zad = new HashSet();
        this.zau = new ListenerHolders();
        this.zaw = null;
        this.zah = null;
        zaay r1 = new zaay(this);
        this.zax = r1;
        this.zan = r3;
        this.zaj = r4;
        this.zak = new com.google.android.gms.common.internal.zak(r5, r1);
        this.zao = r5;
        this.zas = new zabc(this, r5);
        this.zat = r7;
        this.zam = r13;
        if (r13 < 0) goto L9;
        this.zaw = Integer.valueOf(r14);
    L9:
        this.zaf = r9;
        this.zac = r12;
        this.zav = r15;
        this.zai = new zadc();
        Iterator r16 = r10.iterator();
    L11:
        if (r16.hasNext() == false) goto L13;
        GoogleApiClient.ConnectionCallbacks r17 = (GoogleApiClient.ConnectionCallbacks) r16.next();
        this.zak.zaf(r17);
        goto L11
    L13:
        Iterator r18 = r11.iterator();
    L15:
        if (r18.hasNext() == false) goto L17;
        GoogleApiClient.OnConnectionFailedListener r19 = (GoogleApiClient.OnConnectionFailedListener) r18.next();
        this.zak.zag(r19);
        goto L15
    L17:
        this.zae = r6;
        this.zag = r8;
        return;
    L5:
        r0 = 10000;
        goto L6
    }

    public static int zad(Iterable r4, boolean r5) {
        Iterator r6 = r4.iterator();
        boolean r0 = false;
        boolean r1 = false;
    L4:
        if (r6.hasNext() == false) goto L6;
        Api.Client r2 = (Api.Client) r6.next();
        r0 = r0 | r2.requiresSignIn();
        r1 = r1 | r2.providesSignIn();
        goto L4
    L6:
        if (r0 == false) goto L13;
        if (r1 == false) goto L11;
        if (r5 == false) goto L16;
        return 2;
    L16:
        return 1;
    L11:
        return 1;
    L13:
        return 3;
    }

    static /* bridge */ /* synthetic */ Context zae(zabe r0) {
        return r0.zan;
    }

    static String zag(int r1) {
        if (r1 != 1) goto L5;
        return "SIGN_IN_MODE_REQUIRED";
    L5:
        if (r1 != 2) goto L7;
        return "SIGN_IN_MODE_OPTIONAL";
    L7:
        if (r1 == 3) goto L10;
        return GrsBaseInfo.CountryCodeSource.UNKNOWN;
    L10:
        return "SIGN_IN_MODE_NONE";
    }

    static /* bridge */ /* synthetic */ void zah(zabe r0, GoogleApiClient r1, StatusPendingResult r2, boolean r3) {
        r0.zam(r1, r2, true);
    }

    static /* bridge */ /* synthetic */ void zai(zabe r1) {
        r1.zaj.lock();
    L8:
        th = move-exception;
        r1.zaj.unlock();
        throw th;
    L4:
        if (r1.zap == false) goto L6;
        r1.zan();     // Catch: Throwable -> L8
    L6:
        r1.zaj.unlock();
    }

    static /* bridge */ /* synthetic */ void zaj(zabe r1) {
        r1.zaj.lock();
    L8:
        th = move-exception;
        r1.zaj.unlock();
        throw th;
    L4:
        if (r1.zak() == false) goto L6;
        r1.zan();     // Catch: Throwable -> L8
    L6:
        r1.zaj.unlock();
    }

    private final void zal(int r13) {
        Integer r0 = this.zaw;
        if (r0 != null) goto L6;
        this.zaw = Integer.valueOf(r13);
    L8:
        if (this.zal == null) goto L10;
        return;
    L10:
        Iterator r14 = this.zac.values().iterator();
        boolean r1 = false;
        boolean r2 = false;
    L12:
        if (r14.hasNext() == false) goto L14;
        Api.Client r3 = (Api.Client) r14.next();
        r1 = r1 | r3.requiresSignIn();
        r2 = r2 | r3.providesSignIn();
        goto L12
    L14:
        int r15 = this.zaw.intValue();
        if (r15 != 1) goto L17;
        if (r1 == false) goto L29;
        if (r2 == true) goto L27;
    L25:
        zaca r16 = new zabi(this.zan, this, this.zaj, this.zao, this.zat, this.zac, this.zae, this.zaf, this.zag, this.zav, this);
    L21:
        this.zal = r16;
        return;
    L27:
        throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
    L29:
        throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
    L17:
        if (r15 != 2) goto L25;
        if (r1 == false) goto L25;
        r16 = zaaa.zag(this.zan, this, this.zaj, this.zao, this.zat, this.zac, this.zae, this.zaf, this.zag, this.zav);
        goto L21
    L6:
        if (r0.intValue() == r13) goto L8;
        throw new IllegalStateException("Cannot use sign-in mode: " + zag(r13) + ". Mode was already set to " + zag(this.zaw.intValue()));
    }

    private final void zam(GoogleApiClient r3, StatusPendingResult r4, boolean r5) {
        Common.zaa.zaa(r3).setResultCallback(new zabb(this, r4, r5, r3));
    }

    @GuardedBy
    private final void zan() {
        this.zak.zab();
        ((zaca) Preconditions.checkNotNull(this.zal)).zaq();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    @ResultIgnorabilityUnspecified
    public final ConnectionResult blockingConnect() {
        boolean r2 = true;
        if (Looper.myLooper() == Looper.getMainLooper()) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, "blockingConnect must not be called on the UI thread");
        this.zaj.lock();
    L24:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    L8:
        if (this.zam >= 0) goto L10;
        Integer r1 = this.zaw;     // Catch: Throwable -> L24
        if (r1 != null) goto L18;
        this.zaw = Integer.valueOf(zad(this.zac.values(), false));     // Catch: Throwable -> L24
    L19:
        zal(((Integer) Preconditions.checkNotNull(this.zaw)).intValue());     // Catch: Throwable -> L24
        this.zak.zab();     // Catch: Throwable -> L24
        ConnectionResult r3 = ((zaca) Preconditions.checkNotNull(this.zal)).zab();     // Catch: Throwable -> L24
        this.zaj.unlock();
        return r3;
    L18:
        if (r1.intValue() != 2) goto L19;
        throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");     // Catch: Throwable -> L24
    L10:
        if (this.zaw != null) goto L13;
        r2 = false;
    L13:
        Preconditions.checkState(r2, "Sign-in mode should have been set explicitly by auto-manage.");     // Catch: Throwable -> L24
        goto L19
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final ConnectionResult blockingConnect(long r4, @NonNull TimeUnit r6) {
        if (Looper.myLooper() == Looper.getMainLooper()) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, "blockingConnect must not be called on the UI thread");
        Preconditions.checkNotNull(r6, "TimeUnit must not be null");
        this.zaj.lock();
        Integer r1 = this.zaw;     // Catch: Throwable -> L17
        if (r1 != null) goto L11;
        this.zaw = Integer.valueOf(zad(this.zac.values(), false));     // Catch: Throwable -> L17
    L12:
        zal(((Integer) Preconditions.checkNotNull(this.zaw)).intValue());     // Catch: Throwable -> L17
        this.zak.zab();     // Catch: Throwable -> L17
        ConnectionResult r5 = ((zaca) Preconditions.checkNotNull(this.zal)).zac(r4, r6);     // Catch: Throwable -> L17
        this.zaj.unlock();
        return r5;
    L11:
        if (r1.intValue() != 2) goto L12;
        throw new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final PendingResult<Status> clearDefaultAccountAndReconnect() {
        Preconditions.checkState(isConnected(), "GoogleApiClient is not connected yet.");
        Integer r0 = this.zaw;
        boolean r2 = true;
        if (r0 != null) goto L5;
    L8:
        Preconditions.checkState(r2, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
        StatusPendingResult r1 = new StatusPendingResult(this);
        if (this.zac.containsKey(Common.CLIENT_KEY) == false) goto L11;
        zam(this, r1, false);
    L12:
        return r1;
    L11:
        AtomicReference r3 = new AtomicReference();
        zaaz r4 = new zaaz(this, r3, r1);
        zaba r5 = new zaba(this, r1);
        GoogleApiClient.Builder r6 = new GoogleApiClient.Builder(this.zan);
        r6.addApi(Common.API);
        r6.addConnectionCallbacks(r4);
        r6.addOnConnectionFailedListener(r5);
        r6.setHandler(this.zas);
        GoogleApiClient r7 = r6.build();
        r3.set(r7);
        r7.connect();
        goto L12
    L5:
        if (r0.intValue() != 2) goto L8;
        r2 = false;
        goto L8
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect() {
        this.zaj.lock();
        int r1 = 2;
        boolean r2 = false;
        if (this.zam >= 0) goto L6;
        Integer r0 = this.zaw;     // Catch: Throwable -> L33
        if (r0 != null) goto L14;
        this.zaw = Integer.valueOf(zad(this.zac.values(), false));     // Catch: Throwable -> L33
    L15:
        int r3 = ((Integer) Preconditions.checkNotNull(this.zaw)).intValue();     // Catch: Throwable -> L33
        this.zaj.lock();     // Catch: Throwable -> L33
        if (r3 == 3) goto L22;
        if (r3 == 1) goto L22;
        if (r3 == 2) goto L23;
        r1 = r3;
    L37:
        Preconditions.checkArgument(r2, "Illegal sign-in mode: " + r1);     // Catch: Throwable -> L28
        zal(r1);     // Catch: Throwable -> L28
        zan();     // Catch: Throwable -> L28
        this.zaj.unlock();     // Catch: Throwable -> L33
        this.zaj.unlock();
        return;
    L28:
        th = move-exception;
        this.zaj.unlock();     // Catch: Throwable -> L33
        throw th;     // Catch: Throwable -> L33
    L23:
        r2 = true;
    L22:
        r1 = r3;
        goto L23
    L14:
        if (r0.intValue() != 2) goto L15;
        throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");     // Catch: Throwable -> L33
    L6:
        if (this.zaw == null) goto L8;
        boolean r4 = true;
    L9:
        Preconditions.checkState(r4, "Sign-in mode should have been set explicitly by auto-manage.");     // Catch: Throwable -> L33
        goto L15
    L8:
        r4 = false;
    L33:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void connect(int r4) {
        this.zaj.lock();
        boolean r1 = true;
        if (r4 == 3) goto L14;
        if (r4 == 1) goto L14;
        if (r4 != 2) goto L7;
        r4 = 2;
        goto L14
    L7:
        r1 = false;
    L14:
        Preconditions.checkArgument(r1, "Illegal sign-in mode: " + r4);     // Catch: Throwable -> L11
        zal(r4);     // Catch: Throwable -> L11
        zan();     // Catch: Throwable -> L11
        this.zaj.unlock();
        return;
    L11:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void disconnect() {
        this.zaj.lock();
        this.zai.zab();     // Catch: Throwable -> L16
        zaca r0 = this.zal;     // Catch: Throwable -> L16
        if (r0 == null) goto L6;
        r0.zar();     // Catch: Throwable -> L16
    L6:
        this.zau.zab();     // Catch: Throwable -> L16
        Iterator r1 = this.zaa.iterator();     // Catch: Throwable -> L16
    L8:
        if (r1.hasNext() == false) goto L10;
        BaseImplementation.ApiMethodImpl r2 = (BaseImplementation.ApiMethodImpl) r1.next();     // Catch: Throwable -> L16
        r2.zan(null);     // Catch: Throwable -> L16
        r2.cancel();     // Catch: Throwable -> L16
        goto L8
    L10:
        this.zaa.clear();     // Catch: Throwable -> L16
        if (this.zal != null) goto L14;
    L12:
        this.zaj.unlock();
        return;
    L14:
        zak();     // Catch: Throwable -> L16
        this.zak.zaa();     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void dump(String r3, @Nullable FileDescriptor r4, PrintWriter r5, @Nullable String[] r6) {
        r5.append(r3).append("mContext=").println(this.zan);
        r5.append(r3).append("mResuming=").print(this.zap);
        r5.append(" mWorkQueue.size()=").print(this.zaa.size());
        zadc r0 = this.zai;
        r5.append(" mUnconsumedApiCalls.size()=").println(r0.zab.size());
        zaca r1 = this.zal;
        if (r1 == null) goto L6;
        r1.zas(r3, r4, r5, r6);
        return;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    @ResultIgnorabilityUnspecified
    public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(@NonNull T r5) {
        Api<?> r0 = r5.getApi();
        boolean r1 = this.zac.containsKey(r5.getClientKey());
        if (r0 == null) goto L5;
        String r2 = r0.zad();
    L6:
        Preconditions.checkArgument(r1, "GoogleApiClient is not configured to use " + r2 + " required for this call.");
        this.zaj.lock();
        zaca r3 = this.zal;     // Catch: Throwable -> L14
        if (r3 != null) goto L12;
        this.zaa.add(r5);     // Catch: Throwable -> L14
    L10:
        this.zaj.unlock();
        return r5;
    L12:
        r5 = (T) r3.zae(r5);
    L14:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    L5:
        r2 = "the API";
        goto L6
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    @ResultIgnorabilityUnspecified
    public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(@NonNull T r5) {
        Api<?> r0 = r5.getApi();
        boolean r1 = this.zac.containsKey(r5.getClientKey());
        if (r0 == null) goto L5;
        String r2 = r0.zad();
    L6:
        Preconditions.checkArgument(r1, "GoogleApiClient is not configured to use " + r2 + " required for this call.");
        this.zaj.lock();
        zaca r3 = this.zal;     // Catch: Throwable -> L21
        if (r3 == null) goto L20;
        if (this.zap == false) goto L18;
        this.zaa.add(r5);     // Catch: Throwable -> L21
    L13:
        if (this.zaa.isEmpty() == true) goto L16;
        BaseImplementation.ApiMethodImpl r4 = (BaseImplementation.ApiMethodImpl) this.zaa.remove();     // Catch: Throwable -> L21
        this.zai.zaa(r4);     // Catch: Throwable -> L21
        r4.setFailedResult(Status.RESULT_INTERNAL_ERROR);     // Catch: Throwable -> L21
    L16:
        this.zaj.unlock();
        return r5;
    L18:
        r5 = (T) r3.zaf(r5);
        goto L16
    L20:
        throw new IllegalStateException("GoogleApiClient is not connected yet.");     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    L5:
        r2 = "the API";
        goto L6
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    @NonNull
    public final <C extends Api.Client> C getClient(@NonNull Api.AnyClientKey<C> r2) {
        C r3 = (C) this.zac.get(r2);
        Preconditions.checkNotNull(r3, "Appropriate Api was not requested.");
        return r3;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    @NonNull
    public final ConnectionResult getConnectionResult(@NonNull Api<?> r4) {
        this.zaj.lock();
    L25:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    L4:
        if (isConnected() == true) goto L11;
        if (this.zap == true) goto L11;
        throw new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");     // Catch: Throwable -> L25
    L11:
        if (this.zac.containsKey(r4.zab()) == false) goto L24;
        ConnectionResult r1 = ((zaca) Preconditions.checkNotNull(this.zal)).zad(r4);     // Catch: Throwable -> L25
        if (r1 == null) goto L15;
        this.zaj.unlock();
        return r1;
    L15:
        if (this.zap == false) goto L19;
        ConnectionResult r5 = ConnectionResult.RESULT_SUCCESS;     // Catch: Throwable -> L25
    L17:
        this.zaj.unlock();
        return r5;
    L19:
        Log.w("GoogleApiClientImpl", zaf());     // Catch: Throwable -> L25
        Log.wtf("GoogleApiClientImpl", r4.zad() + " requested in getConnectionResult is not connected but is not present in the failed  connections map", new Exception());     // Catch: Throwable -> L25
        r5 = new ConnectionResult(8, null);     // Catch: Throwable -> L25
        goto L17
    L24:
        throw new IllegalArgumentException(r4.zad() + " was never registered with GoogleApiClient");     // Catch: Throwable -> L25
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final Context getContext() {
        return this.zan;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final Looper getLooper() {
        return this.zao;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean hasApi(@NonNull Api<?> r2) {
        return this.zac.containsKey(r2.zab());
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean hasConnectedApi(@NonNull Api<?> r3) {
        if (isConnected() == true) goto L5;
        return false;
    L5:
        Api.Client r4 = (Api.Client) this.zac.get(r3.zab());
        if (r4 != null) goto L8;
    L11:
        return false;
    L8:
        if (r4.isConnected() == false) goto L11;
        return true;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnected() {
        zaca r0 = this.zal;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zaw() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnecting() {
        zaca r0 = this.zal;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zax() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionCallbacksRegistered(@NonNull GoogleApiClient.ConnectionCallbacks r2) {
        return this.zak.zaj(r2);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionFailedListenerRegistered(@NonNull GoogleApiClient.OnConnectionFailedListener r2) {
        return this.zak.zak(r2);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final boolean maybeSignIn(SignInConnectionListener r2) {
        zaca r0 = this.zal;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.zay(r2) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void maybeSignOut() {
        zaca r0 = this.zal;
        if (r0 == null) goto L6;
        r0.zau();
        return;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void reconnect() {
        disconnect();
        connect();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks r2) {
        this.zak.zaf(r2);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener r2) {
        this.zak.zag(r2);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final <L> ListenerHolder<L> registerListener(@NonNull L r4) {
        this.zaj.lock();
        ListenerHolder<L> r5 = this.zau.zaa(r4, this.zao, "NO_TYPE");     // Catch: Throwable -> L6
        this.zaj.unlock();
        return r5;
    L6:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void stopAutoManage(@NonNull FragmentActivity r2) {
        LifecycleActivity r0 = new LifecycleActivity(r2);
        if (this.zam < 0) goto L7;
        zak.zaa(r0).zae(this.zam);
        return;
    L7:
        throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionCallbacks(@NonNull GoogleApiClient.ConnectionCallbacks r2) {
        this.zak.zah(r2);
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionFailedListener(@NonNull GoogleApiClient.OnConnectionFailedListener r2) {
        this.zak.zai(r2);
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    @GuardedBy
    public final void zaa(ConnectionResult r4) {
        if (this.zat.isPlayServicesPossiblyUpdating(this.zan, r4.getErrorCode()) == true) goto L6;
        zak();
    L6:
        if (this.zap == true) goto L9;
        this.zak.zac(r4);
        this.zak.zaa();
        return;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    @GuardedBy
    public final void zab(@Nullable Bundle r2) {
    L3:
        if (this.zaa.isEmpty() == true) goto L5;
        execute((BaseImplementation.ApiMethodImpl) this.zaa.remove());
        goto L3
    L5:
        this.zak.zad(r2);
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    @GuardedBy
    public final void zac(int r6, boolean r7) {
        if (r6 != 1) goto L15;
        if (r7 == false) goto L6;
    L14:
        r6 = 1;
        goto L15
    L6:
        if (this.zap == true) goto L14;
        this.zap = true;
        if (this.zab == null) goto L11;
    L13:
        zabc r8 = this.zas;
        r8.sendMessageDelayed(r8.obtainMessage(1), this.zaq);
        zabc r9 = this.zas;
        r9.sendMessageDelayed(r9.obtainMessage(2), this.zar);
        goto L14
    L11:
        if (ClientLibraryUtils.isPackageSide() == true) goto L13;
        this.zab = this.zat.zac(this.zan.getApplicationContext(), new zabd(this));     // Catch: SecurityException -> L22
    L15:
        int r1 = 0;
        BasePendingResult[] r10 = (BasePendingResult[]) this.zai.zab.toArray(new BasePendingResult[0]);
        int r2 = r10.length;
    L16:
        if (r1 >= r2) goto L18;
        r10[r1].forceFailureUnlessReady(zadc.zaa);
        r1 = r1 + 1;
        goto L16
    L18:
        this.zak.zae(r6);
        this.zak.zaa();
        if (r6 != 2) goto L26;
        zan();
        return;
    }

    final String zaf() {
        StringWriter r0 = new StringWriter();
        dump("", null, new PrintWriter(r0), null);
        return r0.toString();
    }

    @ResultIgnorabilityUnspecified
    @GuardedBy
    final boolean zak() {
        if (this.zap == true) goto L5;
        return false;
    L5:
        this.zap = false;
        this.zas.removeMessages(2);
        this.zas.removeMessages(1);
        zabx r0 = this.zab;
        if (r0 == null) goto L8;
        r0.zab();
        this.zab = null;
    L8:
        return true;
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void zao(zada r2) {
        this.zaj.lock();
    L9:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    L4:
        if (this.zah != null) goto L6;
        this.zah = new HashSet();     // Catch: Throwable -> L9
    L6:
        this.zah.add(r2);     // Catch: Throwable -> L9
        this.zaj.unlock();
    }

    @Override // com.google.android.gms.common.api.GoogleApiClient
    public final void zap(zada r3) {
        this.zaj.lock();
        Set r0 = this.zah;     // Catch: Throwable -> L28
        if (r0 != null) goto L9;
        String r4 = "Attempted to remove pending transform when no transforms are registered.";
        Exception r1 = new Exception();     // Catch: Throwable -> L28
    L7:
        Log.wtf("GoogleApiClientImpl", r4, r1);     // Catch: Throwable -> L28
    L23:
        this.zaj.unlock();
        return;
    L9:
        if (r0.remove(r3) == true) goto L11;
        r4 = "Failed to remove pending transform - this may lead to memory leaks!";
        r1 = new Exception();     // Catch: Throwable -> L28
        goto L7
    L11:
        this.zaj.lock();     // Catch: Throwable -> L28
        Set r5 = this.zah;     // Catch: Throwable -> L25
        if (r5 != null) goto L16;
        this.zaj.unlock();     // Catch: Throwable -> L28
    L20:
        zaca r6 = this.zal;     // Catch: Throwable -> L28
        if (r6 == null) goto L23;
        r6.zat();     // Catch: Throwable -> L28
        goto L23
    L16:
        boolean r7 = !r5.isEmpty();
        this.zaj.unlock();     // Catch: Throwable -> L28
        if (r7 == true) goto L23;
    L25:
        th = move-exception;
        this.zaj.unlock();     // Catch: Throwable -> L28
        throw th;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        this.zaj.unlock();
        throw th;
    }
}
