package com.google.android.gms.fido.fido2;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public class Fido2ApiClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    private static final Api.ClientKey zza = null;
    private static final Api zzb = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zza = r0;
        zzb = new Api("Fido.FIDO2_API", new com.google.android.gms.internal.fido.zzo(), r0);
    }

    @Deprecated
    public Fido2ApiClient(@NonNull Activity r4) {
        super(r4, zzb, Api.ApiOptions.NO_OPTIONS, new ApiExceptionMapper());
    }

    @Deprecated
    public Fido2ApiClient(@NonNull Context r4) {
        super(r4, zzb, Api.ApiOptions.NO_OPTIONS, new ApiExceptionMapper());
    }

    @NonNull
    @Deprecated
    public Task<Fido2PendingIntent> getRegisterIntent(@NonNull final PublicKeyCredentialCreationOptions r3) {
        return doRead(TaskApiCall.builder().setMethodKey(5409).run(new zzd(this, r3)).build());
    }

    @NonNull
    public Task<PendingIntent> getRegisterPendingIntent(@NonNull final PublicKeyCredentialCreationOptions r3) {
        return doRead(TaskApiCall.builder().run(new zzc(this, r3)).setMethodKey(5407).build());
    }

    @NonNull
    @Deprecated
    public Task<Fido2PendingIntent> getSignIntent(@NonNull final PublicKeyCredentialRequestOptions r3) {
        return doRead(TaskApiCall.builder().setMethodKey(5410).run(new zza(this, r3)).build());
    }

    @NonNull
    public Task<PendingIntent> getSignPendingIntent(@NonNull final PublicKeyCredentialRequestOptions r3) {
        return doRead(TaskApiCall.builder().run(new zze(this, r3)).setMethodKey(5408).build());
    }

    @NonNull
    public Task<Boolean> isUserVerifyingPlatformAuthenticatorAvailable() {
        return doRead(TaskApiCall.builder().run(new zzb(this)).setFeatures(new Feature[]{com.google.android.gms.fido.zza.zzh}).setMethodKey(5411).build());
    }
}
