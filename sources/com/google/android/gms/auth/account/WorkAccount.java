package com.google.android.gms.auth.account;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzal;

/* JADX INFO: loaded from: classes2.dex */
public class WorkAccount {

    @NonNull
    public static final Api<Api.ApiOptions.NoOptions> API = null;

    @NonNull
    @Deprecated
    public static final WorkAccountApi WorkAccountApi = null;
    private static final Api.ClientKey zza = null;
    private static final Api.AbstractClientBuilder zzb = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zza = r0;
        zzf r1 = new zzf();
        zzb = r1;
        API = new Api("WorkAccount.API", r1, r0);
        WorkAccountApi = new zzal();
    }

    private WorkAccount() {
    }

    @NonNull
    public static WorkAccountClient getClient(@NonNull Activity r1) {
        return new WorkAccountClient(r1);
    }

    @NonNull
    public static WorkAccountClient getClient(@NonNull Context r1) {
        return new WorkAccountClient(r1);
    }
}
