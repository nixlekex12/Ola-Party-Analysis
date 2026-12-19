package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes3.dex */
public final class zzkr extends zzf {
    protected final zzkq zza;
    protected final zzkp zzb;
    protected final zzkn zzc;
    private Handler zzd;

    zzkr(zzgi r1) {
        super(r1);
        this.zza = new zzkq(this);
        this.zzb = new zzkp(this);
        this.zzc = new zzkn(this);
    }

    static /* bridge */ /* synthetic */ Handler zzh(zzkr r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ void zzi(zzkr r0) {
        r0.zzm();
    }

    static /* bridge */ /* synthetic */ void zzj(zzkr r3, long r4) {
        r3.zzg();
        r3.zzm();
        r3.zzs.zzaz().zzj().zzb("Activity paused, time", Long.valueOf(r4));
        r3.zzc.zza(r4);
        if (r3.zzs.zzf().zzu() == false) goto L6;
        r3.zzb.zzb(r4);
        return;
    }

    static /* bridge */ /* synthetic */ void zzl(zzkr r3, long r4) {
        r3.zzg();
        r3.zzm();
        r3.zzs.zzaz().zzj().zzb("Activity resumed, time", Long.valueOf(r4));
        if (r3.zzs.zzf().zzu() == false) goto L5;
    L6:
        r3.zzb.zzc(r4);
    L7:
        r3.zzc.zzb();
        zzkq r5 = r3.zza;
        r5.zza.zzg();
        if (r5.zza.zzs.zzJ() == true) goto L10;
        return;
    L10:
        r5.zzb(r5.zza.zzs.zzaw().currentTimeMillis(), false);
        return;
    L5:
        if (r3.zzs.zzm().zzl.zzb() == false) goto L7;
        goto L6
    }

    @WorkerThread
    private final void zzm() {
        zzg();
        if (this.zzd != null) goto L6;
        this.zzd = new com.google.android.gms.internal.measurement.zzby(Looper.getMainLooper());
        return;
    }

    @Override // com.google.android.gms.measurement.internal.zzf
    protected final boolean zzf() {
        return false;
    }
}
