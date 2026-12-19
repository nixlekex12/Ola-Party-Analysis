package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class v3 extends tg implements Serializable {
    final Comparator a;

    v3(Comparator r1) {
        this.a = (Comparator) Preconditions.checkNotNull(r1);
    }

    @Override // com.applovin.impl.tg, java.util.Comparator
    public int compare(Object r2, Object r3) {
        return this.a.compare(r2, r3);
    }

    @Override // java.util.Comparator
    public boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof v3) == true) goto L8;
        return false;
    L8:
        return this.a.equals(((v3) r2).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }
}
