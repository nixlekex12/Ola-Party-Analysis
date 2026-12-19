package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import java.util.Collections;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Present<T> extends Optional<T> {
    private static final long serialVersionUID = 0;
    private final T reference;

    Present(T r1) {
        this.reference = r1;
    }

    @Override // com.google.common.base.Optional
    public Set<T> asSet() {
        return Collections.singleton(this.reference);
    }

    @Override // com.google.common.base.Optional
    public boolean equals(@CheckForNull Object r2) {
        if ((r2 instanceof Present) == true) goto L5;
        return false;
    L5:
        return this.reference.equals(((Present) r2).reference);
    }

    @Override // com.google.common.base.Optional
    public T get() {
        return this.reference;
    }

    @Override // com.google.common.base.Optional
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // com.google.common.base.Optional
    public boolean isPresent() {
        return true;
    }

    @Override // com.google.common.base.Optional
    public Optional<T> or(Optional<? extends T> r1) {
        o.p(r1);
        return this;
    }

    @Override // com.google.common.base.Optional
    public T or(s<? extends T> r1) {
        o.p(r1);
        return this.reference;
    }

    @Override // com.google.common.base.Optional
    public T or(T r2) {
        o.q(r2, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    @Override // com.google.common.base.Optional
    public T orNull() {
        return this.reference;
    }

    @Override // com.google.common.base.Optional
    public String toString() {
        String r0 = String.valueOf(this.reference);
        StringBuilder r2 = new StringBuilder(r0.length() + 13);
        r2.append("Optional.of(");
        r2.append(r0);
        r2.append(")");
        return r2.toString();
    }

    @Override // com.google.common.base.Optional
    public <V> Optional<V> transform(g<? super T, V> r3) {
        return new Present(o.q(r3.apply(this.reference), "the Function passed to Optional.transform() must not return null."));
    }
}
