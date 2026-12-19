package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfj {
    final /* synthetic */ zzfn zza;
    private final String zzb;
    private final long zzc;
    private boolean zzd;
    private long zze;

    public zzfj(zzfn r1, String r2, long r3) {
        this.zza = r1;
        Preconditions.checkNotEmpty(r2);
        this.zzb = r2;
        this.zzc = r3;
    }

    @WorkerThread
    public final long zza() {
        if (this.zzd == true) goto L6;
        this.zzd = true;
        this.zze = this.zza.zza().getLong(this.zzb, this.zzc);
    L6:
        return this.zze;
    }

    @WorkerThread
    public final void zzb(long r3) {
        SharedPreferences.Editor r0 = this.zza.zza().edit();
        r0.putLong(this.zzb, r3);
        r0.apply();
        this.zze = r3;
    }
}
