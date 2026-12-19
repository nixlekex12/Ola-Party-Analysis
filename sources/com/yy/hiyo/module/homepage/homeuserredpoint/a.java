package com.yy.hiyo.module.homepage.homeuserredpoint;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    boolean a;
    Set<c> b;

    public a() {
        this.b = new HashSet();
    }

    public boolean a() {
        return this.a;
    }

    public abstract void b();

    void c(c r2) {
        if (r2 == null) goto L5;
        this.b.add(r2);
        return;
    }

    void d(boolean r3) {
        if (r3 == this.a) goto L5;
        this.a = r3;
    L5:
        Iterator<c> r4 = this.b.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        r4.next().onRedPointChange(this.a);
        goto L7
    }
}
