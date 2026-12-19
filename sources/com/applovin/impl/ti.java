package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class ti extends tg implements Serializable {
    final tg a;

    ti(tg r1) {
        this.a = (tg) Preconditions.checkNotNull(r1);
    }

    @Override // com.applovin.impl.tg
    public tg c() {
        return this.a;
    }

    @Override // com.applovin.impl.tg, java.util.Comparator
    public int compare(Object r2, Object r3) {
        return this.a.compare(r3, r2);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof ti) == true) goto L8;
        return false;
    L8:
        return this.a.equals(((ti) r2).a);
    }

    public int hashCode() {
        return -this.a.hashCode();
    }

    public String toString() {
        return this.a + ".reverse()";
    }
}
