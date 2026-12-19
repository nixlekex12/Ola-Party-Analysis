package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzhl {
    final Context zza;

    @Nullable
    String zzb;

    @Nullable
    String zzc;

    @Nullable
    String zzd;

    @Nullable
    Boolean zze;
    long zzf;

    @Nullable
    com.google.android.gms.internal.measurement.zzcl zzg;
    boolean zzh;

    @Nullable
    final Long zzi;

    @Nullable
    String zzj;

    @VisibleForTesting
    public zzhl(Context r4, @Nullable com.google.android.gms.internal.measurement.zzcl r5, @Nullable Long r6) {
        this.zzh = true;
        Preconditions.checkNotNull(r4);
        Context r7 = r4.getApplicationContext();
        Preconditions.checkNotNull(r7);
        this.zza = r7;
        this.zzi = r6;
        if (r5 == null) goto L8;
        this.zzg = r5;
        this.zzb = r5.zzf;
        this.zzc = r5.zze;
        this.zzd = r5.zzd;
        this.zzh = r5.zzc;
        this.zzf = r5.zzb;
        this.zzj = r5.zzh;
        Bundle r8 = r5.zzg;
        if (r8 == null) goto L9;
        this.zze = Boolean.valueOf(r8.getBoolean("dataCollectionDefaultEnabled", true));
        return;
    L9:
        return;
    }
}
