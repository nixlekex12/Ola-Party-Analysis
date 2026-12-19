package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdbu extends zzdez implements zzdaf, zzdbk {
    private final zzfgt zzb;
    private final AtomicBoolean zzc;

    public zzdbu(Set r1, zzfgt r2) {
        super(r1);
        this.zzc = new AtomicBoolean();
        this.zzb = r2;
    }

    private final void zzb() {
        zzbeg r0 = zzbep.zzhT;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (this.zzc.compareAndSet(false, true) == false) goto L13;
        com.google.android.gms.ads.internal.client.zzs r1 = this.zzb.zzaf;
        if (r1 != null) goto L9;
        return;
    L9:
        if (r1.zza != 3) goto L15;
        zzq(new zzdbt(this));
        return;
    L15:
        return;
    }

    final /* synthetic */ void zza(zzdbw r2) throws Exception {
        r2.zzh(this.zzb.zzaf);
    }

    @Override // com.google.android.gms.internal.ads.zzdbk
    public final void zzg() {
        if (this.zzb.zzb != 1) goto L6;
        zzb();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        int r0 = this.zzb.zzb;
        if (r0 != 2) goto L5;
    L14:
        zzb();
        return;
    L5:
        if (r0 == 5) goto L14;
        if (r0 == 4) goto L14;
        if (r0 == 6) goto L14;
        if (r0 == 7) goto L14;
    }
}
