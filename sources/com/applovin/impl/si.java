package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class si extends tg implements Serializable {
    static final si a = null;

    static {
        a = new si();
    }

    private si() {
    }

    public int a(Comparable r1, Comparable r2) {
        Preconditions.checkNotNull(r1);
        if (r1 != r2) goto L7;
        return 0;
    L7:
        return r2.compareTo(r1);
    }

    @Override // com.applovin.impl.tg
    public tg c() {
        return tg.a();
    }

    @Override // com.applovin.impl.tg, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
        return a((Comparable) r1, (Comparable) r2);
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }
}
