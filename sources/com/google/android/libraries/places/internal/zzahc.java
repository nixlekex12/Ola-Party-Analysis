package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzahc {
    zzahc() {
    }

    public static final int zza(int r0, Object r1, Object r2) {
        zzahb r3 = (zzahb) r1;
        zzaha r4 = (zzaha) r2;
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
}
