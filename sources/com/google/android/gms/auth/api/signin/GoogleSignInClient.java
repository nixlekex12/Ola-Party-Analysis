package com.google.android.gms.auth.api.signin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.auth.api.Auth;
import com.google.android.gms.auth.api.signin.internal.zbm;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public class GoogleSignInClient extends GoogleApi<GoogleSignInOptions> {

    @VisibleForTesting
    static int zba;
    private static final zbb zbb = null;

    static {
        zbb = new zbb(null);
        zba = 1;
    }

    GoogleSignInClient(@NonNull Activity r3, GoogleSignInOptions r4) {
        super(r3, Auth.GOOGLE_SIGN_IN_API, r4, new ApiExceptionMapper());
    }

    GoogleSignInClient(@NonNull Context r4, GoogleSignInOptions r5) {
        super(r4, Auth.GOOGLE_SIGN_IN_API, r5, new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
    }

    private final synchronized int zba() {
        monitor-enter(this);
        int r0 = zba;     // Catch: Throwable -> L17
        if (r0 != 1) goto L15;
        Context r1 = getApplicationContext();     // Catch: Throwable -> L17
        GoogleApiAvailability r2 = GoogleApiAvailability.getInstance();     // Catch: Throwable -> L17
        int r5 = r2.isGooglePlayServicesAvailable(r1, 12451000);     // Catch: Throwable -> L17
        if (r5 != 0) goto L9;
        zba = 4;     // Catch: Throwable -> L17
        r0 = 4;
        goto L15
    L9:
        if (r2.getErrorResolutionIntent(r1, r5, null) == null) goto L11;
    L13:
        zba = 2;     // Catch: Throwable -> L17
        r0 = 2;
        goto L15
    L11:
        if (DynamiteModule.getLocalVersion(r1, "com.google.android.gms.auth.api.fallback") == 0) goto L13;
        zba = 3;     // Catch: Throwable -> L17
        r0 = 3;
    L15:
        monitor-exit(this);
        return r0;
    L17:
        th = move-exception;
        throw th;
    }

    @NonNull
    public Intent getSignInIntent() {
        Context r0 = getApplicationContext();
        int r1 = zba();
        int r2 = r1 - 1;
        if (r1 == 0) goto L15;
        if (r2 == 2) goto L13;
        if (r2 == 3) goto L11;
        return zbm.zbb(r0, getApiOptions());
    L11:
        return zbm.zbc(r0, getApiOptions());
    L13:
        return zbm.zba(r0, getApiOptions());
    L15:
        throw null;
    }

    @NonNull
    public Task<Void> revokeAccess() {
        GoogleApiClient r0 = asGoogleApiClient();
        Context r1 = getApplicationContext();
        if (zba() != 3) goto L5;
        boolean r2 = true;
    L7:
        return PendingResultUtil.toVoidTask(zbm.zbf(r0, r1, r2));
    L5:
        r2 = false;
        goto L7
    }

    @NonNull
    public Task<Void> signOut() {
        GoogleApiClient r0 = asGoogleApiClient();
        Context r1 = getApplicationContext();
        if (zba() != 3) goto L5;
        boolean r2 = true;
    L7:
        return PendingResultUtil.toVoidTask(zbm.zbg(r0, r1, r2));
    L5:
        r2 = false;
        goto L7
    }

    @NonNull
    public Task<GoogleSignInAccount> silentSignIn() {
        GoogleApiClient r0 = asGoogleApiClient();
        Context r1 = getApplicationContext();
        GoogleSignInOptions r2 = getApiOptions();
        if (zba() != 3) goto L5;
        boolean r3 = true;
    L7:
        return PendingResultUtil.toTask(zbm.zbe(r0, r1, r2, r3), zbb);
    L5:
        r3 = false;
        goto L7
    }
}
