package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfh {
    final /* synthetic */ zzfn zza;
    private final String zzb;
    private final boolean zzc;
    private boolean zzd;
    private boolean zze;

    public zzfh(zzfn r1, String r2, boolean r3) {
        this.zza = r1;
        Preconditions.checkNotEmpty(r2);
        this.zzb = r2;
        this.zzc = r3;
    }

    @WorkerThread
    public final void zza(boolean r3) {
        SharedPreferences.Editor r0 = this.zza.zza().edit();
        r0.putBoolean(this.zzb, r3);
        r0.apply();
        this.zze = r3;
    }

    @WorkerThread
    public final boolean zzb() {
        if (this.zzd == true) goto L6;
        this.zzd = true;
        this.zze = this.zza.zza().getBoolean(this.zzb, this.zzc);
    L6:
        return this.zze;
    }
}
