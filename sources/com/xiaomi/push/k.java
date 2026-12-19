package com.xiaomi.push;

import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class k {
    public static <T> boolean a(Collection<T> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.isEmpty() == true) goto L7;
        return false;
    }
}
