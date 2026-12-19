package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzcbq {
    final /* synthetic */ zzcbr zza;
    private long zzb;
    private long zzc;

    public zzcbq(zzcbr r3) {
        this.zza = r3;
        this.zzb = -1;
        this.zzc = -1;
    }

    public final long zza() {
        return this.zzc;
    }

    public final Bundle zzb() {
        Bundle r0 = new Bundle();
        r0.putLong("topen", this.zzb);
        r0.putLong("tclose", this.zzc);
        return r0;
    }

    public final void zzc() {
        this.zzc = zzcbr.zzb(this.zza).elapsedRealtime();
    }

    public final void zzd() {
        this.zzb = zzcbr.zzb(this.zza).elapsedRealtime();
    }
}
