package com.google.android.play.core.splitinstall.internal;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzab extends zzv {
    final /* synthetic */ IBinder zza;
    final /* synthetic */ zzae zzb;

    zzab(zzae r1, IBinder r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzv
    public final void zzc() {
        zzaf.zzm(this.zzb.zza, zzbn.zzb(this.zza));
        zzaf.zzq(this.zzb.zza);
        zzaf.zzl(this.zzb.zza, false);
        Iterator r0 = zzaf.zzh(this.zzb.zza).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Runnable) r0.next()).run();
        goto L4
    L6:
        zzaf.zzh(this.zzb.zza).clear();
    }
}
