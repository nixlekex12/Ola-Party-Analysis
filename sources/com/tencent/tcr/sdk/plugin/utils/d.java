package com.tencent.tcr.sdk.plugin.utils;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    public interface a<K> {
        boolean a(K r1);
    }

    public static <K, V> Map.Entry<K, V> a(@NonNull Map<K, V> r2, @NonNull a<K> r3) {
        Iterator<Map.Entry<K, V>> r4 = r2.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Map.Entry<K, V> r0 = r4.next();
        if (r3.a(r0.getKey()) == false) goto L4;
        return r0;
    L8:
        return null;
    }
}
