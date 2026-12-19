package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.auth.account.WorkAccount;
import com.google.android.gms.auth.account.WorkAccountApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public final class zzal implements WorkAccountApi {
    private static final Status zza = null;

    static {
        zza = new Status(13);
    }

    public zzal() {
    }

    static /* bridge */ /* synthetic */ Status zza() {
        return zza;
    }

    @Override // com.google.android.gms.auth.account.WorkAccountApi
    public final PendingResult<WorkAccountApi.AddAccountResult> addWorkAccount(GoogleApiClient r3, String r4) {
        return r3.execute(new zzae(this, WorkAccount.API, r3, r4));
    }

    @Override // com.google.android.gms.auth.account.WorkAccountApi
    public final PendingResult<Result> removeWorkAccount(GoogleApiClient r3, Account r4) {
        return r3.execute(new zzag(this, WorkAccount.API, r3, r4));
    }

    @Override // com.google.android.gms.auth.account.WorkAccountApi
    public final void setWorkAuthenticatorEnabled(GoogleApiClient r1, boolean r2) {
        setWorkAuthenticatorEnabledWithResult(r1, r2);
    }

    @Override // com.google.android.gms.auth.account.WorkAccountApi
    public final PendingResult<Result> setWorkAuthenticatorEnabledWithResult(GoogleApiClient r3, boolean r4) {
        return r3.execute(new zzac(this, WorkAccount.API, r3, r4));
    }
}
