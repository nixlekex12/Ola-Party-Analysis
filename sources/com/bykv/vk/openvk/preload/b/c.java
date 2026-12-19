package com.bykv.vk.openvk.preload.b;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static <IN> b<IN> a(List<h> r2, e r3, d r4) {
        if (r2 == null) goto L8;
        if (r3 != null) goto L6;
        r3 = new e.a();
    L6:
        return new i(Collections.unmodifiableList(new ArrayList(r2)), 0, r3, r4);
    L8:
        throw new IllegalArgumentException("interceptors == null !");
    }
}
