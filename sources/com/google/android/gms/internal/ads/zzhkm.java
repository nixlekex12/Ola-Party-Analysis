package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhkm {
    static HashSet zza(int r1) {
        return new HashSet(zzd(r1));
    }

    public static LinkedHashMap zzb(int r1) {
        return new LinkedHashMap(zzd(r1));
    }

    public static List zzc(int r1) {
        if (r1 != 0) goto L6;
        return Collections.emptyList();
    L6:
        return new ArrayList(r1);
    }

    private static int zzd(int r1) {
        if (r1 >= 3) goto L7;
        return r1 + 1;
    L7:
        if (r1 < 1073741824) goto L9;
        return Integer.MAX_VALUE;
    L9:
        return (int) ((r1 / 0.75f) + 1.0f);
    }
}
