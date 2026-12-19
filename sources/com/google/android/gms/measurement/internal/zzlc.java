package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzlc implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ Bundle zzc;
    final /* synthetic */ zzld zzd;

    zzlc(zzld r1, String r2, String r3, Bundle r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = "_err";
        this.zzc = r4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzav r0 = this.zzd.zza.zzv().zzz(this.zza, this.zzb, this.zzc, "auto", this.zzd.zza.zzaw().currentTimeMillis(), false, true);
        this.zzd.zza.zzE((zzav) Preconditions.checkNotNull(r0), this.zza);
    }
}
