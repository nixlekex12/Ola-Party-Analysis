package com.yy.base.utils;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.nonagon.signalgeneration.zzj;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class o0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static <K, V> HashMap<K, V> a(@NonNull Pair<K, V>... r5) {
        zzj r0 = (HashMap<K, V>) new HashMap();
        int r1 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        Pair<K, V> r3 = r5[r2];
        r0.put(r3.first, r3.second);
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    @NonNull
    public static <K, V> V b(@NonNull Map<K, V> r0, @NonNull K r1, @NonNull V r2) {
        V r3 = r0.get(r1);
        if (r3 != null) goto L6;
        return r2;
    L6:
        return r3;
    }
}
