package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Function;
import com.applovin.exoplayer2.common.base.Objects;
import com.applovin.exoplayer2.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class p2 extends tg implements Serializable {
    final Function a;
    final tg b;

    p2(Function r1, tg r2) {
        this.a = (Function) Preconditions.checkNotNull(r1);
        this.b = (tg) Preconditions.checkNotNull(r2);
    }

    @Override // com.applovin.impl.tg, java.util.Comparator
    public int compare(Object r3, Object r4) {
        return this.b.compare(this.a.apply(r3), this.a.apply(r4));
    }

    @Override // java.util.Comparator
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof p2) == false) goto L14;
        p2 r6 = (p2) r5;
        if (this.a.equals(r6.a) == true) goto L10;
    L12:
        return false;
    L10:
        if (this.b.equals(r6.b) == false) goto L12;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.a, this.b});
    }

    public String toString() {
        return this.b + ".onResultOf(" + this.a + ")";
    }
}
