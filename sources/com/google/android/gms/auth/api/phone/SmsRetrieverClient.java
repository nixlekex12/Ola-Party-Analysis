package com.google.android.gms.auth.api.phone;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.internal.p001authapiphone.zzw;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SmsRetrieverClient extends GoogleApi<Api.ApiOptions.NoOptions> implements SmsRetrieverApi {
    private static final Api.ClientKey<zzw> zza = null;
    private static final Api.AbstractClientBuilder<zzw, Api.ApiOptions.NoOptions> zzb = null;
    private static final Api<Api.ApiOptions.NoOptions> zzc = null;

    static {
        Api.ClientKey<zzw> r0 = new Api.ClientKey();
        zza = r0;
        zza r1 = new zza();
        zzb = r1;
        zzc = new Api("SmsRetriever.API", r1, r0);
    }

    public SmsRetrieverClient(@NonNull Activity r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public SmsRetrieverClient(@NonNull Context r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.auth.api.phone.SmsRetrieverApi
    @NonNull
    public abstract Task<Void> startSmsRetriever();

    @Override // com.google.android.gms.auth.api.phone.SmsRetrieverApi
    @NonNull
    public abstract Task<Void> startSmsUserConsent(@Nullable String r1);
}
