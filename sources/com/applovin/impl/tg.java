package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Function;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class tg implements Comparator {
    protected tg() {
    }

    public static tg a() {
        return vf.a;
    }

    public static tg a(Comparator r1) {
        if ((r1 instanceof tg) == false) goto L6;
        return (tg) r1;
    L6:
        return new v3(r1);
    }

    public ab a(Iterable r1) {
        return ab.a(this, r1);
    }

    public tg a(Function r2) {
        return new p2(r2, this);
    }

    tg b() {
        return a(qc.a());
    }

    public tg c() {
        return new ti(this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object r1, Object r2);
}
