package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzerb implements zzexw {
    private final Set zza;

    zzerb(Set r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 8;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        final ArrayList r0 = new ArrayList();
        Iterator r1 = this.zza.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0.add((String) r1.next());
        goto L4
    L7:
        return zzgft.zzh(new zzera(r0));
    }
}
