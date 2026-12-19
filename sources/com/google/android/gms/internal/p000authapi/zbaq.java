package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.identity.AuthorizationClient;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.auth.api.identity.AuthorizationResult;
import com.google.android.gms.auth.api.identity.zbb;
import com.google.android.gms.auth.api.identity.zbc;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zbaq extends GoogleApi implements AuthorizationClient {
    private static final Api.ClientKey zba = null;
    private static final Api.AbstractClientBuilder zbb = null;
    private static final Api zbc = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zba = r0;
        zbao r1 = new zbao();
        zbb = r1;
        zbc = new Api("Auth.Api.Identity.Authorization.API", r1, r0);
    }

    public zbaq(@NonNull Activity r3, @NonNull zbc r4) {
        Api r0 = zbc;
        zbb r5 = zbb.zbc(r4);
        r5.zba(zbbj.zba());
        super(r3, r0, r5.zbb(), GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public zbaq(@NonNull Context r3, @NonNull zbc r4) {
        Api r0 = zbc;
        zbb r5 = zbb.zbc(r4);
        r5.zba(zbbj.zba());
        super(r3, r0, r5.zbb(), GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.auth.api.identity.AuthorizationClient
    public final Task<AuthorizationResult> authorize(@NonNull AuthorizationRequest r5) {
        Preconditions.checkNotNull(r5);
        AuthorizationRequest.Builder r6 = AuthorizationRequest.zba(r5);
        r6.zbb(((zbc) getApiOptions()).zbb());
        final AuthorizationRequest r7 = r6.build();
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zbbi.zbc}).run(new zban(this, r7)).setAutoResolveMissingFeatures(false).setMethodKey(1534).build());
    }

    @Override // com.google.android.gms.auth.api.identity.AuthorizationClient
    public final AuthorizationResult getAuthorizationResultFromIntent(@Nullable Intent r3) throws ApiException {
        if (r3 == null) goto L17;
        Status r0 = (Status) SafeParcelableSerializer.deserializeFromIntentExtra(r3, "status", Status.CREATOR);
        if (r0 == null) goto L15;
        if (r0.isSuccess() == false) goto L13;
        AuthorizationResult r4 = (AuthorizationResult) SafeParcelableSerializer.deserializeFromIntentExtra(r3, "authorization_result", AuthorizationResult.CREATOR);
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
}
