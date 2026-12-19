package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
class Functions$SupplierFunction<F, T> implements g<F, T>, Serializable {
    private static final long serialVersionUID = 0;
    private final s<T> supplier;

    private Functions$SupplierFunction(s<T> r1) {
        this.supplier = (s) o.p(r1);
    }

    /* synthetic */ Functions$SupplierFunction(s r1, h r2) {
        this(r1);
    }

    @Override // com.google.common.base.g
    @ParametricNullness
    public T apply(@ParametricNullness F r1) {
        return this.supplier.get();
    }

    @Override // com.google.common.base.g
    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof Functions$SupplierFunction) == true) goto L5;
        return false;
    L5:
        return this.supplier.equals(((Functions$SupplierFunction) r2).supplier);
    }

    public int hashCode() {
        return this.supplier.hashCode();
    }

    public String toString() {
        String r0 = String.valueOf(this.supplier);
        StringBuilder r2 = new StringBuilder(r0.length() + 23);
        r2.append("Functions.forSupplier(");
        r2.append(r0);
        r2.append(")");
        return r2.toString();
    }
}
