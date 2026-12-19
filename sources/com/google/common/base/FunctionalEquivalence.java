package com.google.common.base;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class FunctionalEquivalence<F, T> extends Equivalence<F> implements Serializable {
    private static final long serialVersionUID = 0;
    private final g<? super F, ? extends T> function;
    private final Equivalence<T> resultEquivalence;

    FunctionalEquivalence(g<? super F, ? extends T> r1, Equivalence<T> r2) {
        this.function = (g) o.p(r1);
        this.resultEquivalence = (Equivalence) o.p(r2);
    }

    @Override // com.google.common.base.Equivalence
    protected boolean doEquivalent(F r3, F r4) {
        return this.resultEquivalence.equivalent(this.function.apply(r3), this.function.apply(r4));
    }

    @Override // com.google.common.base.Equivalence
    protected int doHash(F r3) {
        return this.resultEquivalence.hash(this.function.apply(r3));
    }

    public boolean equals(@CheckForNull Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FunctionalEquivalence) == false) goto L14;
        FunctionalEquivalence r6 = (FunctionalEquivalence) r5;
        if (this.function.equals(r6.function) == true) goto L10;
    L12:
        return false;
    L10:
        if (this.resultEquivalence.equals(r6.resultEquivalence) == false) goto L12;
        return true;
    L14:
        return false;
    }

    public int hashCode() {
        return l.b(new Object[]{this.function, this.resultEquivalence});
    }

    public String toString() {
        String r0 = String.valueOf(this.resultEquivalence);
        String r1 = String.valueOf(this.function);
        StringBuilder r3 = new StringBuilder((r0.length() + 13) + r1.length());
        r3.append(r0);
        r3.append(".onResultOf(");
        r3.append(r1);
        r3.append(")");
        return r3.toString();
    }
}
