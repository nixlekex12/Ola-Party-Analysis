package com.google.android.gms.fido.u2f;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;
import com.google.android.gms.internal.fido.zzx;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class U2fApiClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    private static final Api.ClientKey zza = null;
    private static final Api zzb = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zza = r0;
        zzb = new Api("Fido.U2F_API", new zzx(), r0);
    }

    public U2fApiClient(@NonNull Activity r4) {
        super(r4, zzb, Api.ApiOptions.NO_OPTIONS, new ApiExceptionMapper());
    }

    public U2fApiClient(@NonNull Context r4) {
        super(r4, zzb, Api.ApiOptions.NO_OPTIONS, new ApiExceptionMapper());
    }

    @NonNull
    public Task<U2fPendingIntent> getRegisterIntent(@NonNull final RegisterRequestParams r3) {
        return doRead(TaskApiCall.builder().setMethodKey(5424).run(new zzb(this, r3)).build());
    }

    @NonNull
    public Task<U2fPendingIntent> getSignIntent(@NonNull final SignRequestParams r3) {
        return doRead(TaskApiCall.builder().setMethodKey(5425).run(new zza(this, r3)).build());
    }
}
