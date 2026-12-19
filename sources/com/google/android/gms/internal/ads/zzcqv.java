package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcqv {
    private final String zza;
    private final zzbqq zzb;
    private final Executor zzc;
    private zzcra zzd;
    private final zzblp zze;
    private final zzblp zzf;

    public zzcqv(String r2, zzbqq r3, Executor r4) {
        this.zze = new zzcqs(this);
        this.zzf = new zzcqu(this);
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    static /* bridge */ /* synthetic */ zzcra zza(zzcqv r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ Executor zzb(zzcqv r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ boolean zzg(zzcqv r1, Map r2) {
        if (r2 == null) goto L13;
        String r3 = (String) r2.get("hashCode");
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return false;
    L7:
        if (r3.equals(r1.zza) == false) goto L12;
        return true;
    L12:
        return false;
    L13:
        return false;
    }

    public final void zzc(zzcra r4) {
        this.zzb.zzb("/updateActiveView", this.zze);
        this.zzb.zzb("/untrackActiveViewUnit", this.zzf);
        this.zzd = r4;
    }

    public final void zzd(zzchd r3) {
        r3.zzag("/updateActiveView", this.zze);
        r3.zzag("/untrackActiveViewUnit", this.zzf);
    }

    public final void zze() {
        this.zzb.zzc("/updateActiveView", this.zze);
        this.zzb.zzc("/untrackActiveViewUnit", this.zzf);
    }

    public final void zzf(zzchd r3) {
        r3.zzaz("/updateActiveView", this.zze);
        r3.zzaz("/untrackActiveViewUnit", this.zzf);
    }
}
