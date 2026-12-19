package com.google.android.play.core.review.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzp extends zzj {
    final /* synthetic */ IBinder zza;
    final /* synthetic */ zzs zzb;

    zzp(zzs r1, IBinder r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void zza() {
        zzt.zzk(this.zzb.zza, zze.zzb(this.zza));
        zzt.zzn(this.zzb.zza);
        zzt.zzj(this.zzb.zza, false);
        Iterator r0 = zzt.zzg(this.zzb.zza).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Runnable) r0.next()).run();
        goto L4
    L6:
        zzt.zzg(this.zzb.zza).clear();
    }
}
