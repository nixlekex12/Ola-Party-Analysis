package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgbs {
    public static ArrayList zza(int r1) {
        zzfzz.zza(r1, "initialArraySize");
        return new ArrayList(r1);
    }

    public static List zzb(List r1, zzfxu r2) {
        if ((r1 instanceof RandomAccess) == false) goto L6;
        return new zzgbp(r1, r2);
    L6:
        return new zzgbr(r1, r2);
    }
}
