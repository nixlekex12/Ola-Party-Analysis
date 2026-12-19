package com.google.android.gms.internal.appset;

import android.content.Context;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends GoogleApi<Api.ApiOptions.NoOptions> implements AppSetIdClient {
    private static final Api.ClientKey<zzd> zza = null;
    private static final Api.AbstractClientBuilder<zzd, Api.ApiOptions.NoOptions> zzb = null;
    private static final Api<Api.ApiOptions.NoOptions> zzc = null;
    private final Context zzd;
    private final GoogleApiAvailabilityLight zze;

    static {
        Api.ClientKey<zzd> r0 = new Api.ClientKey();
        zza = r0;
        zzn r1 = new zzn();
        zzb = r1;
        zzc = new Api("AppSet.API", r1, r0);
    }

    zzp(Context r4, GoogleApiAvailabilityLight r5) {
        super(r4, zzc, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.appset.AppSetIdClient
    public final Task<AppSetIdInfo> getAppSetIdInfo() {
        if (this.zze.isGooglePlayServicesAvailable(this.zzd, 212800000) != 0) goto L7;
        return doRead(TaskApiCall.builder().setFeatures(new Feature[]{com.google.android.gms.appset.zze.zza}).run(new zzm(this)).setAutoResolveMissingFeatures(false).setMethodKey(27601).build());
    L7:
        return Tasks.forException(new ApiException(new Status(17)));
    }
}
