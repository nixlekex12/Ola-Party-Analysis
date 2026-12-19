package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzaj {
    public static zzap zza(zzal r4, zzap r5, zzg r6, List r7) {
        if (r4.zzt(r5.zzi()) == false) goto L11;
        zzap r8 = r4.zzf(r5.zzi());
        if ((r8 instanceof zzai) == false) goto L9;
        return ((zzai) r8).zza(r6, r7);
    L9:
        throw new IllegalArgumentException(String.format("%s is not a function", new Object[]{r5.zzi()}));
    L11:
        if ("hasOwnProperty".equals(r5.zzi()) == false) goto L19;
        zzh.zzh("hasOwnProperty", 1, r7);
        if (r4.zzt(r6.zzb((zzap) r7.get(0)).zzi()) == false) goto L17;
        return zzap.zzk;
    L17:
        return zzap.zzl;
    L19:
        throw new IllegalArgumentException(String.format("Object has no function %s", new Object[]{r5.zzi()}));
    }

    public static Iterator zzb(Map r1) {
        return new zzak(r1.keySet().iterator());
    }
}
