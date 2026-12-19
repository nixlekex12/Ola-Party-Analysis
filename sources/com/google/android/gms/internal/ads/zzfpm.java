package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Handler;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfpm implements zzfpf {
    private static zzfpm zza;
    private float zzb;
    private final zzfpb zzc;
    private final zzfoz zzd;
    private zzfpa zze;
    private zzfpe zzf;

    public zzfpm(zzfpb r1, zzfoz r2) {
        this.zzc = r1;
        this.zzd = r2;
    }

    public static zzfpm zzb() {
        if (zza != null) goto L6;
        zzfoz r0 = new zzfoz();
        zza = new zzfpm(new zzfpb(), r0);
    L6:
        return zza;
    }

    public final float zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfpf
    public final void zzc(boolean r1) {
        if (r1 == false) goto L5;
        zzfqo.zzd().zzi();
        return;
    L5:
        zzfqo.zzd().zzh();
    }

    public final void zzd(Context r4) {
        zzfoy r0 = new zzfoy();
        this.zze = new zzfpa(new Handler(), r4, r0, this);
    }

    public final void zze(float r3) {
        this.zzb = r3;
        if (this.zzf != null) goto L5;
        this.zzf = zzfpe.zza();
    L5:
        Iterator r0 = this.zzf.zzb().iterator();
    L7:
        if (r0.hasNext() == false) goto L9;
        ((zzfon) r0.next()).zzg().zzl(r3);
        goto L7
    }

    public final void zzf() {
        zzfpd.zza().zze(this);
        zzfpd.zza().zzf();
        zzfqo.zzd().zzi();
        this.zze.zza();
    }

    public final void zzg() {
        zzfqo.zzd().zzj();
        zzfpd.zza().zzg();
        this.zze.zzb();
    }
}
