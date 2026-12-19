package com.google.android.gms.internal.p000authapi;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.identity.CredentialSavingClient;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenRequest;
import com.google.android.gms.auth.api.identity.SaveAccountLinkingTokenResult;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.auth.api.identity.SavePasswordResult;
import com.google.android.gms.auth.api.identity.zbh;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zbaw extends GoogleApi implements CredentialSavingClient {
    private static final Api.ClientKey zba = null;
    private static final Api.AbstractClientBuilder zbb = null;
    private static final Api zbc = null;
    private final String zbd;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zba = r0;
        zbat r1 = new zbat();
        zbb = r1;
        zbc = new Api("Auth.Api.Identity.CredentialSaving.API", r1, r0);
    }

    public zbaw(@NonNull Activity r3, @NonNull zbh r4) {
        super(r3, zbc, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zbd = zbbj.zba();
    }

    public zbaw(@NonNull Context r3, @NonNull zbh r4) {
        super(r3, zbc, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zbd = zbbj.zba();
    }

    @Override // com.google.android.gms.auth.api.identity.CredentialSavingClient
    public final Status getStatusFromIntent(@Nullable Intent r3) {
        if (r3 == null) goto L4;
        Status r4 = (Status) SafeParcelableSerializer.deserializeFromIntentExtra(r3, "status", Status.CREATOR);
        if (r4 == null) goto L8;
        return r4;
    L8:
        return Status.RESULT_INTERNAL_ERROR;
    L4:
        return Status.RESULT_INTERNAL_ERROR;
    }

    @Override // com.google.android.gms.auth.api.identity.CredentialSavingClient
    public final Task<SaveAccountLinkingTokenResult> saveAccountLinkingToken(@NonNull SaveAccountLinkingTokenRequest r5) {
        Preconditions.checkNotNull(r5);
        SaveAccountLinkingTokenRequest.Builder r6 = SaveAccountLinkingTokenRequest.zba(r5);
        r6.zba(this.zbd);
        final SaveAccountLinkingTokenRequest r7 = r6.build();
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zbbi.zbg}).run(new zbar(this, r7)).setAutoResolveMissingFeatures(false).setMethodKey(1535).build());
    }

    @Override // com.google.android.gms.auth.api.identity.CredentialSavingClient
    public final Task<SavePasswordResult> savePassword(@NonNull SavePasswordRequest r5) {
        Preconditions.checkNotNull(r5);
        SavePasswordRequest.Builder r6 = SavePasswordRequest.zba(r5);
        r6.zba(this.zbd);
        final SavePasswordRequest r7 = r6.build();
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zbbi.zbe}).run(new zbas(this, r7)).setAutoResolveMissingFeatures(false).setMethodKey(1536).build());
    }
}
