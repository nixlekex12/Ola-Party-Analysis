package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcux implements zzelg {
    public final List zza;

    public zzcux(zzcup r1) {
        this.zza = Collections.singletonList(zzgft.zzh(r1));
    }

    public zzcux(List r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzelg
    public final void zzq() {
        Iterator r0 = this.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzgft.zzr((com.google.common.util.concurrent.m) r0.next(), new zzcuw(this), zzggk.zzb());
        goto L4
    }
}
