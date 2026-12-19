package com.google.android.gms.common.api.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public final class NonGmsServiceBrokerClient implements Api.Client, ServiceConnection {
    private static final String zaa = null;

    @Nullable
    private final String zab;

    @Nullable
    private final String zac;

    @Nullable
    private final ComponentName zad;
    private final Context zae;
    private final ConnectionCallbacks zaf;
    private final Handler zag;
    private final OnConnectionFailedListener zah;

    @Nullable
    private IBinder zai;
    private boolean zaj;

    @Nullable
    private String zak;

    @Nullable
    private String zal;

    static {
        zaa = NonGmsServiceBrokerClient.class.getSimpleName();
    }

    @KeepForSdk
    public NonGmsServiceBrokerClient(@NonNull Context r9, @NonNull Looper r10, @NonNull ComponentName r11, @NonNull ConnectionCallbacks r12, @NonNull OnConnectionFailedListener r13) {
        this(r9, r10, null, null, r11, r12, r13);
    }

    private NonGmsServiceBrokerClient(Context r1, Looper r2, @Nullable String r3, @Nullable String r4, @Nullable ComponentName r5, ConnectionCallbacks r6, OnConnectionFailedListener r7) {
        this.zae = r1;
        this.zag = new com.google.android.gms.internal.base.zau(r2);
        this.zaf = r6;
        this.zah = r7;
        if (r3 == null) goto L7;
        if (r4 == null) goto L7;
        if (r5 != null) goto L11;
        r5 = null;
    L8:
        this.zab = r3;
        this.zac = r4;
        this.zad = r5;
        return;
    L11:
        throw new AssertionError("Must specify either package or component, but not both");
    L7:
        if (r5 == null) goto L11;
        goto L8
    }

    @KeepForSdk
    public NonGmsServiceBrokerClient(@NonNull Context r9, @NonNull Looper r10, @NonNull String r11, @NonNull String r12, @NonNull ConnectionCallbacks r13, @NonNull OnConnectionFailedListener r14) {
        this(r9, r10, r11, r12, null, r13, r14);
    }

    @WorkerThread
    private final void zad() {
        if (Thread.currentThread() != this.zag.getLooper().getThread()) goto L6;
        return;
    L6:
        throw new IllegalStateException("This method should only run on the NonGmsServiceBrokerClient's handler thread.");
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @WorkerThread
    public final void connect(@NonNull BaseGmsClient.ConnectionProgressReportCallbacks r4) {
        zad();
        String.valueOf(this.zai);
        if (isConnected() == false) goto L19;
        disconnect("connect() called when already connected");     // Catch: Exception -> L18
    L19:
        Intent r0 = new Intent();     // Catch: SecurityException -> L15
        ComponentName r1 = this.zad;     // Catch: SecurityException -> L15
        if (r1 == null) goto L9;
        r0.setComponent(r1);     // Catch: SecurityException -> L15
    L10:
        boolean r2 = this.zae.bindService(r0, this, GmsClientSupervisor.getDefaultBindFlags());     // Catch: SecurityException -> L15
        this.zaj = r2;     // Catch: SecurityException -> L15
        if (r2 == true) goto L13;
        this.zai = null;
        this.zah.onConnectionFailed(new ConnectionResult(16));
    L13:
        String.valueOf(this.zai);
        return;
    L9:
        r0.setPackage(this.zab).setAction(this.zac);     // Catch: SecurityException -> L15
    L15:
        e = move-exception;
        this.zaj = false;
        this.zai = null;
        throw e;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @WorkerThread
    public final void disconnect() {
        zad();
        String.valueOf(this.zai);
        this.zae.unbindService(this);     // Catch: IllegalArgumentException -> L6
    L4:
        this.zaj = false;
        this.zai = null;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @WorkerThread
    public final void disconnect(@NonNull String r1) {
        zad();
        this.zak = r1;
        disconnect();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void dump(@NonNull String r1, @Nullable FileDescriptor r2, @NonNull PrintWriter r3, @Nullable String[] r4) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    public final Feature[] getAvailableFeatures() {
        return new Feature[0];
    }

    @Nullable
    @KeepForSdk
    @WorkerThread
    public IBinder getBinder() {
        zad();
        return this.zai;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    public final String getEndpointPackageName() {
        String r0 = this.zab;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Preconditions.checkNotNull(this.zad);
        return this.zad.getPackageName();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @Nullable
    public final String getLastDisconnectMessage() {
        return this.zak;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final int getMinApkVersion() {
        return 0;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void getRemoteService(@Nullable IAccountAccessor r1, @Nullable Set<Scope> r2) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    public final Feature[] getRequiredFeatures() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    public final Set<Scope> getScopesForConnectionlessNonSignIn() {
        return Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @Nullable
    public final IBinder getServiceBrokerBinder() {
        return null;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    public final Intent getSignInIntent() {
        return new Intent();
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @WorkerThread
    public final boolean isConnected() {
        zad();
        if (this.zai == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @WorkerThread
    public final boolean isConnecting() {
        zad();
        return this.zaj;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NonNull ComponentName r2, @NonNull final IBinder r3) {
        this.zag.post(new zacg(this, r3));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NonNull ComponentName r2) {
        this.zag.post(new zacf(this));
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final void onUserSignOut(@NonNull BaseGmsClient.SignOutCallbacks r1) {
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean providesSignIn() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean requiresAccount() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean requiresGooglePlayServices() {
        return false;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    public final boolean requiresSignIn() {
        return false;
    }

    final /* synthetic */ void zaa(IBinder r2) {
        this.zaj = false;
        this.zai = r2;
        String.valueOf(r2);
        this.zaf.onConnected(new Bundle());
    }

    final /* synthetic */ void zab() {
        this.zaj = false;
        this.zai = null;
        this.zaf.onConnectionSuspended(1);
    }

    public final void zac(@Nullable String r1) {
        this.zal = r1;
    }
}
