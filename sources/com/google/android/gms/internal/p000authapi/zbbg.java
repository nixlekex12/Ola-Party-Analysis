package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.auth.api.identity.BeginSignInResult;
import com.google.android.gms.auth.api.identity.GetPhoneNumberHintIntentRequest;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.auth.api.identity.SignInClient;
import com.google.android.gms.auth.api.identity.SignInCredential;
import com.google.android.gms.auth.api.identity.zbu;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zbbg extends GoogleApi implements SignInClient {
    private static final Api.ClientKey zba = null;
    private static final Api.AbstractClientBuilder zbb = null;
    private static final Api zbc = null;
    private final String zbd;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zba = r0;
        zbbb r1 = new zbbb();
        zbb = r1;
        zbc = new Api("Auth.Api.Identity.SignIn.API", r1, r0);
    }

    public zbbg(@NonNull Activity r3, @NonNull zbu r4) {
        super(r3, zbc, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zbd = zbbj.zba();
    }

    public zbbg(@NonNull Context r3, @NonNull zbu r4) {
        super(r3, zbc, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zbd = zbbj.zba();
    }

    @Override // com.google.android.gms.auth.api.identity.SignInClient
    public final Task<BeginSignInResult> beginSignIn(@NonNull BeginSignInRequest r5) {
        Preconditions.checkNotNull(r5);
        BeginSignInRequest.Builder r6 = BeginSignInRequest.zba(r5);
        r6.zba(this.zbd);
        final BeginSignInRequest r7 = r6.build();
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zbbi.zba}).run(new zbax(this, r7)).setAutoResolveMissingFeatures(false).setMethodKey(1553).build());
    }

    @Override // com.google.android.gms.auth.api.identity.SignInClient
    public final String getPhoneNumberFromIntent(@Nullable Intent r3) throws ApiException {
        if (r3 == null) goto L17;
        Status r0 = (Status) SafeParcelableSerializer.deserializeFromIntentExtra(r3, "status", Status.CREATOR);
        if (r0 == null) goto L15;
        if (r0.isSuccess() == false) goto L13;
        String r4 = r3.getStringExtra("phone_number_hint_result");
        if (r4 == null) goto L11;
        return r4;
    L11:
        throw new ApiException(Status.RESULT_INTERNAL_ERROR);
    L13:
        throw new ApiException(r0);
    L15:
        throw new ApiException(Status.RESULT_CANCELED);
    L17:
        throw new ApiException(Status.RESULT_INTERNAL_ERROR);
    }

    @Override // com.google.android.gms.auth.api.identity.SignInClient
    public final Task<PendingIntent> getPhoneNumberHintIntent(@NonNull final GetPhoneNumberHintIntentRequest r5) {
        Preconditions.checkNotNull(r5);
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zbbi.zbh}).run(new zbba(this, r5)).setMethodKey(1653).build());
    }

    @Override // com.google.android.gms.auth.api.identity.SignInClient
    public final SignInCredential getSignInCredentialFromIntent(@Nullable Intent r3) throws ApiException {
        if (r3 == null) goto L17;
        Status r0 = (Status) SafeParcelableSerializer.deserializeFromIntentExtra(r3, "status", Status.CREATOR);
        if (r0 == null) goto L15;
        if (r0.isSuccess() == false) goto L13;
        SignInCredential r4 = (SignInCredential) SafeParcelableSerializer.deserializeFromIntentExtra(r3, "sign_in_credential", SignInCredential.CREATOR);
        if (r4 == null) goto L11;
        return r4;
    L11:
        throw new ApiException(Status.RESULT_INTERNAL_ERROR);
    L13:
        throw new ApiException(r0);
    L15:
        throw new ApiException(Status.RESULT_CANCELED);
    L17:
        throw new ApiException(Status.RESULT_INTERNAL_ERROR);
    }

    @Override // com.google.android.gms.auth.api.identity.SignInClient
    public final Task<PendingIntent> getSignInIntent(@NonNull GetSignInIntentRequest r5) {
        Preconditions.checkNotNull(r5);
        GetSignInIntentRequest.Builder r6 = GetSignInIntentRequest.zba(r5);
        r6.zba(this.zbd);
        final GetSignInIntentRequest r7 = r6.build();
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zbbi.zbf}).run(new zbay(this, r7)).setMethodKey(1555).build());
    }

    @Override // com.google.android.gms.auth.api.identity.SignInClient
    public final Task<Void> signOut() {
        getApplicationContext().getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Iterator<GoogleApiClient> r0 = GoogleApiClient.getAllClients().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().maybeSignOut();
        goto L4
    L6:
        GoogleApiManager.reportSignOut();
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{zbbi.zbb}).run(new zbaz(this)).setAutoResolveMissingFeatures(false).setMethodKey(1554).build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zba(GetPhoneNumberHintIntentRequest r2, zbbh r3, TaskCompletionSource r4) throws RemoteException {
        zbbf r0 = new zbbf(this, r4);
        ((zbam) r3.getService()).zbd(r0, r2, this.zbd);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ void zbb(zbbh r2, TaskCompletionSource r3) throws RemoteException {
        zbbd r0 = new zbbd(this, r3);
        ((zbam) r2.getService()).zbf(r0, this.zbd);
    }
}
