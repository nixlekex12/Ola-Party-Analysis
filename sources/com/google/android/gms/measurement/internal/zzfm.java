package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfm {
    final /* synthetic */ zzfn zza;
    private final String zzb;
    private boolean zzc;
    private String zzd;

    public zzfm(zzfn r1, String r2, String r3) {
        this.zza = r1;
        Preconditions.checkNotEmpty(r2);
        this.zzb = r2;
    }

    @WorkerThread
    public final String zza() {
        if (this.zzc == true) goto L6;
        this.zzc = true;
        this.zzd = this.zza.zza().getString(this.zzb, null);
    L6:
        return this.zzd;
    }

    @WorkerThread
    public final void zzb(String r3) {
        SharedPreferences.Editor r0 = this.zza.zza().edit();
        r0.putString(this.zzb, r3);
        r0.apply();
        this.zzd = r3;
    }
}
