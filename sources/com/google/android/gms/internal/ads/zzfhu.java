package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.AdSize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfhu {
    public static com.google.android.gms.ads.internal.client.zzq zza(Context r4, List r5) {
        ArrayList r0 = new ArrayList();
        Iterator r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        zzfgu r1 = (zzfgu) r6.next();
        if (r1.zzc == true) goto L7;
        r0.add(new AdSize(r1.zza, r1.zzb));
        goto L4
    L7:
        r0.add(AdSize.FLUID);
        goto L4
    L10:
        return new com.google.android.gms.ads.internal.client.zzq(r4, (AdSize[]) r0.toArray(new AdSize[r0.size()]));
    }

    public static zzfgu zzb(com.google.android.gms.ads.internal.client.zzq r3) {
        if (r3.zzi == false) goto L7;
        return new zzfgu(-3, 0, true);
    L7:
        return new zzfgu(r3.zze, r3.zzb, false);
    }
}
