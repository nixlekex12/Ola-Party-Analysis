package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcx extends zzfzd {
    final Iterator zza;
    final /* synthetic */ zzgcy zzb;

    zzgcx(zzgcy r1) {
        this.zzb = r1;
        this.zza = r1.zza.iterator();
    }

    @Override // com.google.android.gms.internal.ads.zzfzd
    @CheckForNull
    protected final Object zza() {
    L3:
        if (this.zza.hasNext() == false) goto L7;
        Iterator r0 = this.zza;
        Set r1 = this.zzb.zzb;
        Object r2 = r0.next();
        if (r1.contains(r2) == false) goto L3;
        return r2;
    L7:
        zzb();
        return null;
    }
}
