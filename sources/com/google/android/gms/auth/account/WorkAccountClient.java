package com.google.android.gms.auth.account;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.internal.PendingResultUtil;
import com.google.android.gms.internal.auth.zzal;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public class WorkAccountClient extends GoogleApi<Api.ApiOptions.NoOptions> {
    private final WorkAccountApi zza;

    WorkAccountClient(@NonNull Activity r4) {
        super(r4, WorkAccount.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zza = new zzal();
    }

    WorkAccountClient(@NonNull Context r4) {
        super(r4, WorkAccount.API, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        this.zza = new zzal();
    }

    @NonNull
    public Task<Account> addWorkAccount(@NonNull String r3) {
        return PendingResultUtil.toTask(this.zza.addWorkAccount(asGoogleApiClient(), r3), new zzg(this));
    }

    @NonNull
    public Task<Void> removeWorkAccount(@NonNull Account r3) {
        return PendingResultUtil.toVoidTask(this.zza.removeWorkAccount(asGoogleApiClient(), r3));
    }

    @NonNull
    public Task<Void> setWorkAuthenticatorEnabled(boolean r3) {
        return PendingResultUtil.toVoidTask(this.zza.setWorkAuthenticatorEnabledWithResult(asGoogleApiClient(), r3));
    }
}
