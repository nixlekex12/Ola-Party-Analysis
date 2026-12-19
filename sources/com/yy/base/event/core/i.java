package com.yy.base.event.core;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    private final Class<?> a;
    private final WeakReference<Object> b;
    private final int c;

    public i(Object r2) {
        this.b = new WeakReference(r2);
        this.a = r2.getClass();
        this.c = r2.hashCode();
    }

    public boolean equals(Object r5) {
        if ((r5 instanceof i) == true) goto L5;
        return false;
    L5:
        i r6 = (i) r5;
        Object r0 = this.b.get();
        Object r2 = r6.b.get();
        if (r6.a != this.a) goto L12;
        if (r0 != null) goto L9;
        return false;
    L9:
        if (r0.equals(r2) == false) goto L14;
        return true;
    L14:
        return false;
    L12:
        return false;
    }

    public int hashCode() {
        return this.c;
    }
}
