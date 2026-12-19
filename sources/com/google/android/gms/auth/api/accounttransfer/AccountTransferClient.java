package com.google.android.gms.auth.api.accounttransfer;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.ApiExceptionMapper;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.auth.zzaq;
import com.google.android.gms.internal.auth.zzav;
import com.google.android.gms.internal.auth.zzax;
import com.google.android.gms.internal.auth.zzaz;
import com.google.android.gms.internal.auth.zzbb;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes2.dex */
public class AccountTransferClient extends GoogleApi<zzr> {
    public static final /* synthetic */ int zza = 0;
    private static final Api.ClientKey zzb = null;
    private static final Api.AbstractClientBuilder zzc = null;
    private static final Api zzd = null;

    static {
        Api.ClientKey r0 = new Api.ClientKey();
        zzb = r0;
        zzb r1 = new zzb();
        zzc = r1;
        zzd = new Api("AccountTransfer.ACCOUNT_TRANSFER_API", r1, r0);
    }

    AccountTransferClient(@NonNull Activity r4, @Nullable zzr r5) {
        super(r4, zzd, zzr.zza, new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
    }

    AccountTransferClient(@NonNull Context r4, @Nullable zzr r5) {
        super(r4, zzd, zzr.zza, new GoogleApi.Settings.Builder().setMapper(new ApiExceptionMapper()).build());
    }

    @NonNull
    public Task<DeviceMetaData> getDeviceMetaData(@NonNull String r3) {
        Preconditions.checkNotNull(r3);
        return doRead(new zzg(this, 1608, new zzaq(r3)));
    }

    @NonNull
    public Task<Void> notifyCompletion(@NonNull String r2, int r3) {
        Preconditions.checkNotNull(r2);
        return doWrite(new zzi(this, 1610, new zzav(r2, r3)));
    }

    @NonNull
    public Task<byte[]> retrieveData(@NonNull String r3) {
        Preconditions.checkNotNull(r3);
        return doRead(new zze(this, 1607, new zzax(r3)));
    }

    @NonNull
    public Task<Void> sendData(@NonNull String r2, @NonNull byte[] r3) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        return doWrite(new zzc(this, 1606, new zzaz(r2, r3)));
    }

    @NonNull
    public Task<Void> showUserChallenge(@NonNull String r2, @NonNull PendingIntent r3) {
        Preconditions.checkNotNull(r2);
        Preconditions.checkNotNull(r3);
        return doWrite(new zzh(this, 1609, new zzbb(r2, r3)));
    }
}
