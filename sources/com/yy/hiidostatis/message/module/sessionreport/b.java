package com.yy.hiidostatis.message.module.sessionreport;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    volatile Object a;
    volatile Number b;
    AtomicInteger c;

    public b() {
        this.c = new AtomicInteger(0);
    }

    public b a(Object r1) {
        this.a = r1;
        return this;
    }

    public b b(Number r1) {
        this.b = r1;
        this.c.incrementAndGet();
        return this;
    }
}
