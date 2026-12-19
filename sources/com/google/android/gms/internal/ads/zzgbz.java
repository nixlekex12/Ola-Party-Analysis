package com.google.android.gms.internal.ads;

import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgbz {
    @CheckForNull
    static Object zza(Map r0, @CheckForNull Object r1) {
        r0.getClass();
        return r0.get(r1);
    L5:
        return null;
    }

    static boolean zzb(Map r1, @CheckForNull Object r2) {
        if (r1 != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof Map) == true) goto L8;
        return false;
    L8:
        return r1.entrySet().equals(((Map) r2).entrySet());
    }
}
