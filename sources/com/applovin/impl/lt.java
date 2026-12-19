package com.applovin.impl;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lt {
    public static /* synthetic */ String a(CharSequence r2, Iterable r3) {
        if (r2 == null) goto L11;
        StringBuilder r0 = new StringBuilder();
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L9;
    L5:
        r0.append((CharSequence) r4.next());
        if (r4.hasNext() == false) goto L9;
        r0.append(r2);
    L9:
        return r0.toString();
    L11:
        throw new NullPointerException("delimiter");
    }
}
