package com.google.android.gms.internal.ads;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzfxc extends zzfww {
    final /* synthetic */ IBinder zza;
    final /* synthetic */ zzfxf zzb;

    zzfxc(zzfxf r1, IBinder r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzfww
    public final void zza() {
        zzfxg.zzm(this.zzb.zza, zzfvn.zzb(this.zza));
        zzfxg.zzq(this.zzb.zza);
        zzfxg.zzl(this.zzb.zza, false);
        Iterator r0 = zzfxg.zzh(this.zzb.zza).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Runnable) r0.next()).run();
        goto L4
    L6:
        zzfxg.zzh(this.zzb.zza).clear();
    }
}
