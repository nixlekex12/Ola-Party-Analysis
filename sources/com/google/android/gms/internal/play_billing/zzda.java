package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzda {
    zzda() {
    }

    public static final int zza(int r0, Object r1, Object r2) {
        zzcz r3 = (zzcz) r1;
        zzcy r4 = (zzcy) r2;
        if (r3.isEmpty() == true) goto L11;
        Iterator r5 = r3.entrySet().iterator();
        if (r5.hasNext() == true) goto L9;
        return 0;
    L9:
        Map.Entry r6 = (Map.Entry) r5.next();
        r6.getKey();
        r6.getValue();
        throw null;
    L11:
        return 0;
    }

    public static final Object zzb(Object r1, Object r2) {
        zzcz r3 = (zzcz) r1;
        zzcz r4 = (zzcz) r2;
        if (r4.isEmpty() == false) goto L5;
    L8:
        return r3;
    L5:
        if (r3.zze() == true) goto L7;
        r3 = r3.zzb();
    L7:
        r3.zzd(r4);
        goto L8
    }
}
