package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
class Functions$FunctionComposition<A, B, C> implements g<A, C>, Serializable {
    private static final long serialVersionUID = 0;
    private final g<A, ? extends B> f;
    private final g<B, C> g;

    public Functions$FunctionComposition(g<B, C> r1, g<A, ? extends B> r2) {
        this.g = (g) o.p(r1);
        this.f = (g) o.p(r2);
    }

    @Override // com.google.common.base.g
    @ParametricNullness
    public C apply(@ParametricNullness A r3) {
        return (C) this.g.apply(this.f.apply(r3));
    }

    @Override // com.google.common.base.g
    public boolean equals(@CheckForNull Object r4) {
        if ((r4 instanceof Functions$FunctionComposition) == false) goto L10;
        Functions$FunctionComposition r5 = (Functions$FunctionComposition) r4;
        if (this.f.equals(r5.f) == true) goto L7;
        return false;
    L7:
        if (this.g.equals(r5.g) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    public int hashCode() {
        return this.f.hashCode() ^ this.g.hashCode();
    }

    public String toString() {
        String r0 = String.valueOf(this.g);
        String r1 = String.valueOf(this.f);
        StringBuilder r3 = new StringBuilder((r0.length() + 2) + r1.length());
        r3.append(r0);
        r3.append("(");
        r3.append(r1);
        r3.append(")");
        return r3.toString();
    }
}
