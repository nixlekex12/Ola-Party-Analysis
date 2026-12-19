package com.google.android.play.core.splitinstall;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzi {
    private final Map zza;

    public zzi() {
        this.zza = new HashMap();
    }

    public final zzi zza(String r3, String r4, String r5) {
        if (this.zza.containsKey(r4) == true) goto L5;
        this.zza.put(r4, new HashMap());
    L5:
        ((Map) this.zza.get(r4)).put(r3, r5);
        return this;
    }

    public final zzk zzb() {
        HashMap r0 = new HashMap();
        Iterator r1 = this.zza.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        Map.Entry r2 = (Map.Entry) r1.next();
        r0.put((String) r2.getKey(), Collections.unmodifiableMap(new HashMap((Map) r2.getValue())));
        goto L4
    L7:
        return new zzk(Collections.unmodifiableMap(r0), null);
    }
}
