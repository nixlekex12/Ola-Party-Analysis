package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzgfb extends zzgfd {
    zzgfb(zzgax r1, boolean r2) {
        super(r1, r2);
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzgfd
    public final /* bridge */ /* synthetic */ Object zzG(List r3) {
        ArrayList r0 = zzgbs.zza(r3.size());
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L11;
        zzgfc r1 = (zzgfc) r4.next();
        if (r1 == null) goto L8;
        Object r2 = r1.zza;
    L9:
        r0.add(r2);
        goto L4
    L8:
        r2 = null;
        goto L9
    L11:
        return Collections.unmodifiableList(r0);
    }
}
