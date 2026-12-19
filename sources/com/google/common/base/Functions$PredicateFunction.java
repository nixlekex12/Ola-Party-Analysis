package com.google.common.base;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
class Functions$PredicateFunction<T> implements g<T, Boolean>, Serializable {
    private static final long serialVersionUID = 0;
    private final p<T> predicate;

    private Functions$PredicateFunction(p<T> r1) {
        this.predicate = (p) o.p(r1);
    }

    /* synthetic */ Functions$PredicateFunction(p r1, h r2) {
        this(r1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.common.base.g
    public Boolean apply(@ParametricNullness T r2) {
        return Boolean.valueOf(this.predicate.apply(r2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.base.g
    public /* bridge */ /* synthetic */ Boolean apply(@ParametricNullness Object r1) {
        return apply(r1);
    }

    @Override // com.google.common.base.g
    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof Functions$PredicateFunction) == true) goto L5;
        return false;
    L5:
        return this.predicate.equals(((Functions$PredicateFunction) r2).predicate);
    }

    public int hashCode() {
        return this.predicate.hashCode();
    }

    public String toString() {
        String r0 = String.valueOf(this.predicate);
        StringBuilder r2 = new StringBuilder(r0.length() + 24);
        r2.append("Functions.forPredicate(");
        r2.append(r0);
        r2.append(")");
        return r2.toString();
    }
}
