package com.google.android.gms.auth.api.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.GoogleSignInResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.PendingResults;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.OptionalPendingResultImpl;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zbm {
    private static final Logger zba = null;

    static {
        zba = new Logger("GoogleSignInCommon", new String[0]);
    }

    public static Intent zba(Context r3, GoogleSignInOptions r4) {
        zba.d("getFallbackSignInIntent()", new Object[0]);
        Intent r5 = zbc(r3, r4);
        r5.setAction("com.google.android.gms.auth.APPAUTH_SIGN_IN");
        return r5;
    }

    public static Intent zbb(Context r3, GoogleSignInOptions r4) {
        zba.d("getNoImplementationSignInIntent()", new Object[0]);
        Intent r5 = zbc(r3, r4);
        r5.setAction("com.google.android.gms.auth.NO_IMPL");
        return r5;
    }

    public static Intent zbc(Context r3, GoogleSignInOptions r4) {
        zba.d("getSignInIntent()", new Object[0]);
        SignInConfiguration r0 = new SignInConfiguration(r3.getPackageName(), r4);
        Intent r5 = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        r5.setPackage(r3.getPackageName());
        r5.setClass(r3, SignInHubActivity.class);
        Bundle r6 = new Bundle();
        r6.putParcelable("config", r0);
        r5.putExtra("config", r6);
        return r5;
    }

    @Nullable
    public static GoogleSignInResult zbd(@Nullable Intent r3) {
        if (r3 == null) goto L5;
        Status r1 = (Status) r3.getParcelableExtra("googleSignInStatus");
        GoogleSignInAccount r4 = (GoogleSignInAccount) r3.getParcelableExtra("googleSignInAccount");
        if (r4 != null) goto L14;
        if (r1 != null) goto L12;
        r1 = Status.RESULT_INTERNAL_ERROR;
    L12:
        return new GoogleSignInResult(null, r1);
    L14:
        return new GoogleSignInResult(r4, Status.RESULT_SUCCESS);
    L5:
        return new GoogleSignInResult(null, Status.RESULT_INTERNAL_ERROR);
    }

    public static OptionalPendingResult zbe(GoogleApiClient r6, Context r7, GoogleSignInOptions r8, boolean r9) {
        Logger r0 = zba;
        r0.d("silentSignIn()", new Object[0]);
        r0.d("getEligibleSavedSignInResult()", new Object[0]);
        Preconditions.checkNotNull(r8);
        GoogleSignInOptions r2 = zbn.zbc(r7).zbb();
        if (r2 != null) goto L5;
    L4:
        GoogleSignInResult r4 = null;
    L31:
        if (r4 == null) goto L34;
        r0.d("Eligible saved sign in result found", new Object[0]);
        return PendingResults.immediatePendingResult(r4, r6);
    L34:
        if (r9 == true) goto L36;
        r0.d("trySilentSignIn()", new Object[0]);
        return new OptionalPendingResultImpl(r6.enqueue(new zbg(r6, r7, r8)));
    L36:
        return PendingResults.immediatePendingResult(new GoogleSignInResult(null, new Status(4)), r6);
    L5:
        Account r5 = r2.getAccount();
        Account r10 = r8.getAccount();
        if (r5 != null) goto L10;
        if (r10 != null) goto L4;
    L13:
        if (r8.isServerAuthCodeRequested() == true) goto L4;
        if (r8.isIdTokenRequested() == false) goto L24;
        if (r2.isIdTokenRequested() == false) goto L4;
        if (Objects.equal(r8.getServerClientId(), r2.getServerClientId()) == false) goto L4;
    L24:
        if (new HashSet(r2.getScopes()).containsAll(new HashSet(r8.getScopes())) == false) goto L4;
        GoogleSignInAccount r3 = zbn.zbc(r7).zba();
        if (r3 == null) goto L4;
        if (r3.isExpired() == true) goto L4;
        r4 = new GoogleSignInResult(r3, Status.RESULT_SUCCESS);
        goto L31
    L10:
        if (r5.equals(r10) == true) goto L13;
        goto L4
    }

    public static PendingResult zbf(GoogleApiClient r3, Context r4, boolean r5) {
        zba.d("Revoking access", new Object[0]);
        String r0 = Storage.getInstance(r4).getSavedRefreshToken();
        zbh(r4);
        if (r5 == false) goto L7;
        return zbb.zba(r0);
    L7:
        return r3.execute(new zbk(r3));
    }

    public static PendingResult zbg(GoogleApiClient r3, Context r4, boolean r5) {
        zba.d("Signing out", new Object[0]);
        zbh(r4);
        if (r5 == false) goto L7;
        return PendingResults.immediatePendingResult(Status.RESULT_SUCCESS, r3);
    L7:
        return r3.execute(new zbi(r3));
    }

    private static void zbh(Context r1) {
        zbn.zbc(r1).zbd();
        Iterator<GoogleApiClient> r2 = GoogleApiClient.getAllClients().iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r2.next().maybeSignOut();
        goto L4
    L6:
        GoogleApiManager.reportSignOut();
    }
}
