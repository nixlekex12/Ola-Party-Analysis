package com.google.android.gms.auth.api.accounttransfer;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzao;

/* JADX INFO: loaded from: classes2.dex */
public final class AccountTransfer {

    @NonNull
    public static final Api zza = null;

    @Deprecated
    public static final zzao zzb = null;

    @Deprecated
    public static final zzao zzc = null;
    private static final Api.ClientKey zzd = null;
    private static final Api.AbstractClientBuilder zze = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zzd = r0;
        zza r1 = new zza();
        zze = r1;
        zza = new Api("AccountTransfer.ACCOUNT_TRANSFER_API", r1, r0);
        zzb = new zzao();
        zzc = new zzao();
    }

    private AccountTransfer() {
    }

    @NonNull
    public static AccountTransferClient getAccountTransferClient(@NonNull Activity r2) {
        return new AccountTransferClient(r2, null);
    }

    @NonNull
    public static AccountTransferClient getAccountTransferClient(@NonNull Context r2) {
        return new AccountTransferClient(r2, null);
    }
}
