package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzol;

/* JADX INFO: loaded from: classes3.dex */
final class zzkp {

    @VisibleForTesting
    protected long zza;

    @VisibleForTesting
    protected long zzb;
    final /* synthetic */ zzkr zzc;
    private final zzao zzd;

    public zzkp(zzkr r3) {
        this.zzc = r3;
        this.zzd = new zzko(this, r3.zzs);
        long r0 = r3.zzs.zzaw().elapsedRealtime();
        this.zza = r0;
        this.zzb = r0;
    }

    final void zza() {
        this.zzd.zzb();
        this.zza = 0;
        this.zzb = 0;
    }

    @WorkerThread
    final void zzb(long r1) {
        this.zzd.zzb();
    }

    @WorkerThread
    final void zzc(long r2) {
        this.zzc.zzg();
        this.zzd.zzb();
        this.zza = r2;
        this.zzb = r2;
    }

    @WorkerThread
    public final boolean zzd(boolean r5, boolean r6, long r7) {
        this.zzc.zzg();
        this.zzc.zza();
        zzol.zzc();
        if (this.zzc.zzs.zzf().zzs(null, zzel.zzae) == true) goto L5;
    L6:
        this.zzc.zzs.zzm().zzj.zzb(this.zzc.zzs.zzaw().currentTimeMillis());
    L7:
        long r0 = r7 - this.zza;
        if (r5 == false) goto L10;
    L14:
        if (r6 == true) goto L16;
        r0 = r7 - this.zzb;
        this.zzb = r7;
    L16:
        this.zzc.zzs.zzaz().zzj().zzb("Recording user engagement, ms", Long.valueOf(r0));
        Bundle r8 = new Bundle();
        r8.putLong("_et", r0);
        zzlp.zzK(this.zzc.zzs.zzs().zzj(!this.zzc.zzs.zzf().zzu()), r8, true);
        if (r6 == true) goto L19;
        this.zzc.zzs.zzq().zzH("auto", "_e", r8);
    L19:
        this.zza = r7;
        this.zzd.zzb();
        this.zzd.zzd(3600000);
        return true;
    L10:
        if (r0 >= 1000) goto L14;
        this.zzc.zzs.zzaz().zzj().zzb("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(r0));
        return false;
    L5:
        if (this.zzc.zzs.zzJ() == false) goto L7;
        goto L6
    }
}
