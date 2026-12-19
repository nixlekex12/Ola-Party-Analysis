package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzs {
    private final CopyOnWriteArrayList zza;

    public zzzs() {
        this.zza = new CopyOnWriteArrayList();
    }

    public final void zza(Handler r2, zzzt r3) {
        zzc(r3);
        zzzr r0 = new zzzr(r2, r3);
        this.zza.add(r0);
    }

    public final void zzb(final int r11, final long r12, final long r14) {
        Iterator r0 = this.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        final zzzr r3 = (zzzr) r0.next();
        if (zzzr.zzd(r3) == true) goto L4;
        zzzr.zza(r3).post(new zzzq(r3, r11, r12, r14));
        goto L4
    }

    public final void zzc(zzzt r4) {
        Iterator r0 = this.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        zzzr r1 = (zzzr) r0.next();
        if (zzzr.zzb(r1) != r4) goto L4;
        r1.zzc();
        this.zza.remove(r1);
        goto L4
    }
}
