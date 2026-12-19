package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcor {
    private final Map zza;
    private final Map zzb;

    zzcor(Map r1, Map r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final void zza(zzfhf r7) throws Exception {
        Iterator r8 = r7.zzb.zzc.iterator();
    L4:
        if (r8.hasNext() == false) goto L17;
        zzfhd r0 = (zzfhd) r8.next();
        if (this.zza.containsKey(r0.zza) == true) goto L7;
        if (this.zzb.containsKey(r0.zza) == false) goto L4;
        zzcot r1 = (zzcot) this.zzb.get(r0.zza);
        JSONObject r2 = r0.zzb;
        HashMap r3 = new HashMap();
        Iterator<String> r4 = r2.keys();
    L12:
        if (r4.hasNext() == false) goto L16;
        String r5 = r4.next();
        String r6 = r2.optString(r5);
        if (r6 == null) goto L12;
        r3.put(r5, r6);
        goto L12
    L16:
        r1.zza(r3);
        goto L4
    L7:
        ((zzcou) this.zza.get(r0.zza)).zza(r0.zzb);
        goto L4
    }
}
