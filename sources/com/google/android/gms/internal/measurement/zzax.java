package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzax {
    final Map zza;
    final zzbj zzb;

    public zzax() {
        this.zza = new HashMap();
        this.zzb = new zzbj();
        zzb(new zzav());
        zzb(new zzay());
        zzb(new zzaz());
        zzb(new zzbc());
        zzb(new zzbh());
        zzb(new zzbi());
        zzb(new zzbk());
    }

    public final zzap zza(zzg r3, zzap r4) {
        zzh.zzc(r3);
        if ((r4 instanceof zzaq) == false) goto L10;
        zzaq r5 = (zzaq) r4;
        ArrayList r0 = r5.zzc();
        String r6 = r5.zzb();
        if (this.zza.containsKey(r6) == false) goto L7;
        zzaw r1 = (zzaw) this.zza.get(r6);
    L9:
        return r1.zza(r6, r3, r0);
    L7:
        r1 = this.zzb;
        goto L9
    L10:
        return r4;
    }

    final void zzb(zzaw r4) {
        Iterator r0 = r4.zza.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        String r1 = ((zzbl) r0.next()).zzb().toString();
        this.zza.put(r1, r4);
        goto L4
    }
}
