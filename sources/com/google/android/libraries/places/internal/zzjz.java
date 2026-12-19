package com.google.android.libraries.places.internal;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class zzjz {
    public static List zza(List r1, zzcu r2) {
        if ((r1 instanceof RandomAccess) == false) goto L6;
        return new zzjw(r1, r2);
    L6:
        return new zzjy(r1, r2);
    }
}
