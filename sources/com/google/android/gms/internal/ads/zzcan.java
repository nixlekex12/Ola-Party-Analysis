package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: loaded from: classes3.dex */
final class zzcan {
    private Context zza;
    private Clock zzb;
    private com.google.android.gms.ads.internal.util.zzg zzc;
    private zzcau zzd;

    private zzcan() {
        throw null;
    }

    /* synthetic */ zzcan(zzcam r1) {
    }

    public final zzcan zza(com.google.android.gms.ads.internal.util.zzg r1) {
        this.zzc = r1;
        return this;
    }

    public final zzcan zzb(Context r1) {
        r1.getClass();
        this.zza = r1;
        return this;
    }

    public final zzcan zzc(Clock r1) {
        r1.getClass();
        this.zzb = r1;
        return this;
    }

    public final zzcan zzd(zzcau r1) {
        this.zzd = r1;
        return this;
    }

    public final zzcav zze() {
        zzhkx.zzc(this.zza, Context.class);
        zzhkx.zzc(this.zzb, Clock.class);
        zzhkx.zzc(this.zzc, com.google.android.gms.ads.internal.util.zzg.class);
        zzhkx.zzc(this.zzd, zzcau.class);
        return new zzcap(this.zza, this.zzb, this.zzc, this.zzd, null);
    }
}
