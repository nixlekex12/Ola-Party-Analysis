package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.ConnectionCallbacks;
import com.google.android.gms.common.api.internal.OnConnectionFailedListener;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public abstract class GmsClient<T extends IInterface> extends BaseGmsClient<T> implements Api.Client, zaj {

    @Nullable
    private static volatile Executor zaa;
    private final ClientSettings zab;
    private final Set zac;

    @Nullable
    private final Account zad;

    @VisibleForTesting
    @KeepForSdk
    protected GmsClient(@NonNull Context r9, @NonNull Handler r10, int r11, @NonNull ClientSettings r12) {
        super(r9, r10, GmsClientSupervisor.getInstance(r9), GoogleApiAvailability.getInstance(), r11, null, null);
        this.zab = (ClientSettings) Preconditions.checkNotNull(r12);
        this.zad = r12.getAccount();
        this.zac = zaa(r12.getAllRequestedScopes());
    }

    @KeepForSdk
    protected GmsClient(@NonNull Context r10, @NonNull Looper r11, int r12, @NonNull ClientSettings r13) {
        this(r10, r11, GmsClientSupervisor.getInstance(r10), GoogleApiAvailability.getInstance(), r12, r13, null, null);
    }

    @KeepForSdk
    @Deprecated
    protected GmsClient(@NonNull Context r1, @NonNull Looper r2, int r3, @NonNull ClientSettings r4, @NonNull GoogleApiClient.ConnectionCallbacks r5, @NonNull GoogleApiClient.OnConnectionFailedListener r6) {
        this(r1, r2, r3, r4, r5, r6);
    }

    @KeepForSdk
    protected GmsClient(@NonNull Context r10, @NonNull Looper r11, int r12, @NonNull ClientSettings r13, @NonNull ConnectionCallbacks r14, @NonNull OnConnectionFailedListener r15) {
        this(r10, r11, GmsClientSupervisor.getInstance(r10), GoogleApiAvailability.getInstance(), r12, r13, (ConnectionCallbacks) Preconditions.checkNotNull(r14), (OnConnectionFailedListener) Preconditions.checkNotNull(r15));
    }

    @VisibleForTesting
    protected GmsClient(@NonNull Context r11, @NonNull Looper r12, @NonNull GmsClientSupervisor r13, @NonNull GoogleApiAvailability r14, int r15, @NonNull ClientSettings r16, @Nullable ConnectionCallbacks r17, @Nullable OnConnectionFailedListener r18) {
        if (r17 != null) goto L5;
        zah r6 = null;
    L6:
        if (r18 != null) goto L8;
        zai r7 = null;
    L9:
        super(r11, r12, r13, r14, r15, r6, r7, r16.zac());
        this.zab = r16;
        this.zad = r16.getAccount();
        this.zac = zaa(r16.getAllRequestedScopes());
        return;
    L8:
        r7 = new zai(r18);
        goto L9
    L5:
        r6 = new zah(r17);
        goto L6
    }

    private final Set zaa(@NonNull Set r4) {
        Set<Scope> r0 = validateScopes(r4);
        Iterator<Scope> r1 = r0.iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        if (r4.contains(r1.next()) == true) goto L4;
        throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
    L10:
        return r0;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @Nullable
    public final Account getAccount() {
        return this.zad;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @Nullable
    protected final Executor getBindServiceExecutor() {
        return null;
    }

    @NonNull
    @KeepForSdk
    protected final ClientSettings getClientSettings() {
        return this.zab;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    @KeepForSdk
    public Feature[] getRequiredFeatures() {
        return new Feature[0];
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient
    @NonNull
    @KeepForSdk
    protected final Set<Scope> getScopes() {
        return this.zac;
    }

    @Override // com.google.android.gms.common.api.Api.Client
    @NonNull
    @KeepForSdk
    public Set<Scope> getScopesForConnectionlessNonSignIn() {
        if (requiresSignIn() == false) goto L6;
        return this.zac;
    L6:
        return Collections.emptySet();
    }

    @NonNull
    @KeepForSdk
    protected Set<Scope> validateScopes(@NonNull Set<Scope> r1) {
        return r1;
    }
}
