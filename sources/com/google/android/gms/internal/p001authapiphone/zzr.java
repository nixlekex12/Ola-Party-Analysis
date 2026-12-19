package com.google.android.gms.internal.p001authapiphone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.auth.api.phone.SmsCodeAutofillClient;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr extends GoogleApi<Api.ApiOptions.NoOptions> implements SmsCodeAutofillClient {
    private static final Api.ClientKey<zzw> zza = null;
    private static final Api.AbstractClientBuilder<zzw, Api.ApiOptions.NoOptions> zzb = null;
    private static final Api<Api.ApiOptions.NoOptions> zzc = null;

    static {
        Api.ClientKey<zzw> r0 = new Api.ClientKey();
        zza = r0;
        zzn r1 = new zzn();
        zzb = r1;
        zzc = new Api("SmsCodeAutofill.API", r1, r0);
    }

    public zzr(Activity r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public zzr(Context r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.auth.api.phone.SmsCodeAutofillClient
    public final Task<Integer> checkPermissionState() {
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zzac.zza}).run(new zzk(this)).setMethodKey(1564).build());
    }

    @Override // com.google.android.gms.auth.api.phone.SmsCodeAutofillClient
    public final Task<Boolean> hasOngoingSmsRequest(final String r5) {
        Preconditions.checkNotNull(r5);
        Preconditions.checkArgument(!r5.isEmpty(), "The package name cannot be empty.");
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{zzac.zza}).run(new zzm(this, r5)).setMethodKey(1565).build());
    }

    @Override // com.google.android.gms.auth.api.phone.SmsCodeAutofillClient
    public final Task<Void> startSmsCodeRetriever() {
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{zzac.zza}).run(new zzl(this)).setMethodKey(1563).build());
    }
}
