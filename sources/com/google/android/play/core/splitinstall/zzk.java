package com.google.android.play.core.splitinstall;

import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk {
    private final Map zza;

    /* synthetic */ zzk(Map r1, zzj r2) {
        this.zza = r1;
    }

    public final Map zza(Collection r8) {
        HashMap r0 = new HashMap();
        Iterator r1 = this.zza.keySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L16;
        String r2 = (String) r1.next();
        if (this.zza.containsKey(r2) == true) goto L8;
        Set r3 = Collections.emptySet();
    L15:
        r0.put(r2, r3);
        goto L4
    L8:
        HashSet r4 = new HashSet();
        Iterator r5 = ((Map) this.zza.get(r2)).entrySet().iterator();
    L10:
        if (r5.hasNext() == false) goto L14;
        Map.Entry r6 = (Map.Entry) r5.next();
        if (r8.contains(r6.getKey()) == false) goto L10;
        r4.add((String) r6.getValue());
        goto L10
    L14:
        r3 = Collections.unmodifiableSet(r4);
        goto L15
    L16:
        return r0;
    }
}
