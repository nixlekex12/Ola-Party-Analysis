package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzz {
    final TreeMap zza;
    final TreeMap zzb;

    public zzz() {
        this.zza = new TreeMap();
        this.zzb = new TreeMap();
    }

    private static final int zzc(zzg r0, zzao r1, zzap r2) {
        zzap r3 = r1.zza(r0, Collections.singletonList(r2));
        if ((r3 instanceof zzah) == true) goto L5;
        return -1;
    L5:
        return zzh.zzb(r3.zzh().doubleValue());
    }

    public final void zza(String r1, int r2, zzao r3, String r4) {
        if ("create".equals(r4) == false) goto L6;
        TreeMap r5 = this.zzb;
    L9:
        if (r5.containsKey(Integer.valueOf(r2)) == false) goto L11;
        r2 = ((Integer) r5.lastKey()).intValue() + 1;
    L11:
        r5.put(Integer.valueOf(r2), r3);
        return;
    L6:
        if ("edit".equals(r4) == false) goto L14;
        r5 = this.zza;
        goto L9
    L14:
        throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(r4)));
    }

    public final void zzb(zzg r6, zzab r7) {
        zzl r0 = new zzl(r7);
        Iterator r1 = this.zza.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L10;
        Integer r2 = (Integer) r1.next();
        zzaa r3 = r7.zzb().zzb();
        int r4 = zzc(r6, (zzao) this.zza.get(r2), r0);
        if (r4 == 2) goto L9;
        if (r4 != (-1)) goto L4;
    L9:
        r7.zzf(r3);
        goto L4
    L10:
        Iterator r8 = this.zzb.keySet().iterator();
    L12:
        if (r8.hasNext() == false) goto L14;
        Integer r5 = (Integer) r8.next();
        zzc(r6, (zzao) this.zzb.get(r5), r0);
        goto L12
    }
}
