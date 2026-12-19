package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzoc;
import com.google.android.gms.internal.measurement.zzpp;

/* JADX INFO: loaded from: classes3.dex */
final class zzkq {
    final /* synthetic */ zzkr zza;

    zzkq(zzkr r1) {
        this.zza = r1;
    }

    @WorkerThread
    final void zza() {
        this.zza.zzg();
        if (this.zza.zzs.zzm().zzk(this.zza.zzs.zzaw().currentTimeMillis()) == false) goto L8;
        this.zza.zzs.zzm().zzg.zza(true);
        ActivityManager.RunningAppProcessInfo r0 = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(r0);
        if (r0.importance != 100) goto L9;
        this.zza.zzs.zzaz().zzj().zza("Detected application was in foreground");
        zzc(this.zza.zzs.zzaw().currentTimeMillis(), false);
        return;
    L9:
        return;
    }

    @WorkerThread
    final void zzb(long r4, boolean r6) {
        this.zza.zzg();
        zzkr.zzi(this.zza);
        if (this.zza.zzs.zzm().zzk(r4) == false) goto L7;
        this.zza.zzs.zzm().zzg.zza(true);
        zzpp.zzc();
        if (this.zza.zzs.zzf().zzs(null, zzel.zzaI) == false) goto L7;
        this.zza.zzs.zzh().zzo();
    L7:
        this.zza.zzs.zzm().zzj.zzb(r4);
        if (this.zza.zzs.zzm().zzg.zzb() == false) goto L11;
        zzc(r4, r6);
        return;
    }

    @VisibleForTesting
    @WorkerThread
    final void zzc(long r10, boolean r12) {
        this.zza.zzg();
        if (this.zza.zzs.zzJ() == true) goto L5;
        return;
    L5:
        this.zza.zzs.zzm().zzj.zzb(r10);
        long r0 = this.zza.zzs.zzaw().elapsedRealtime();
        this.zza.zzs.zzaz().zzj().zzb("Session started, time", Long.valueOf(r0));
        Long r1 = Long.valueOf(r10 / 1000);
        this.zza.zzs.zzq().zzaa("auto", "_sid", r1, r10);
        this.zza.zzs.zzm().zzg.zza(false);
        Bundle r8 = new Bundle();
        r8.putLong("_sid", r1.longValue());
        if (this.zza.zzs.zzf().zzs(null, zzel.zzaa) == false) goto L9;
        if (r12 == false) goto L9;
        r8.putLong("_aib", 1);
    L9:
        this.zza.zzs.zzq().zzI("auto", "_s", r10, r8);
        zzoc.zzc();
        if (this.zza.zzs.zzf().zzs(null, zzel.zzad) == false) goto L15;
        String r13 = this.zza.zzs.zzm().zzo.zza();
        if (TextUtils.isEmpty(r13) == true) goto L16;
        Bundle r6 = new Bundle();
        r6.putString("_ffr", r13);
        this.zza.zzs.zzq().zzI("auto", "_ssr", r10, r6);
        return;
    L16:
        return;
    }
}
