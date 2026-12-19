package com.google.android.gms.internal.p001authapiphone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.auth.api.phone.SmsCodeBrowserClient;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv extends GoogleApi<Api.ApiOptions.NoOptions> implements SmsCodeBrowserClient {
    private static final Api.ClientKey<zzw> zza = null;
    private static final Api.AbstractClientBuilder<zzw, Api.ApiOptions.NoOptions> zzb = null;
    private static final Api<Api.ApiOptions.NoOptions> zzc = null;

    static {
        Api.ClientKey<zzw> r0 = new Api.ClientKey();
        zza = r0;
        zzt r1 = new zzt();
        zzb = r1;
        zzc = new Api("SmsCodeBrowser.API", r1, r0);
    }

    public zzv(Activity r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    public zzv(Context r4) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.auth.api.phone.SmsCodeBrowserClient
    public final Task<Void> startSmsCodeRetriever() {
        return doWrite(TaskApiCall.builder().setFeatures(new Feature[]{zzac.zzb}).run(new zzs(this)).setMethodKey(1566).build());
    }
}
