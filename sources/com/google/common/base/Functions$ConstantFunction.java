package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
class Functions$ConstantFunction<E> implements g<Object, E>, Serializable {
    private static final long serialVersionUID = 0;

    @ParametricNullness
    private final E value;

    public Functions$ConstantFunction(@ParametricNullness E r1) {
        this.value = r1;
    }

    @Override // com.google.common.base.g
    @ParametricNullness
    public E apply(@CheckForNull Object r1) {
        return this.value;
    }

    @Override // com.google.common.base.g
    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof Functions$ConstantFunction) == true) goto L5;
        return false;
    L5:
        return l.a(this.value, ((Functions$ConstantFunction) r2).value);
    }

    public int hashCode() {
        E r0 = this.value;
        if (r0 != null) goto L6;
        return 0;
    L6:
        return r0.hashCode();
    }

    public String toString() {
        String r0 = String.valueOf(this.value);
        StringBuilder r2 = new StringBuilder(r0.length() + 20);
        r2.append("Functions.constant(");
        r2.append(r0);
        r2.append(")");
        return r2.toString();
    }
}
