package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public interface zzg extends HasApiKey {
    Task zza(zzbw r1);

    Task zzb(@NonNull AccountChangeEventsRequest r1);

    Task zzc(@NonNull Account r1, @NonNull String r2, Bundle r3);

    Task zzd(@NonNull Account r1);

    Task zze(@NonNull String r1);
}
