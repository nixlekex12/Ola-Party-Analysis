package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class b0<E> extends s<E> implements Set<E> {
    protected b0() {
    }

    @Override // com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.z
    protected abstract Set<E> delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L4;
    L7:
        return true;
    L4:
        if (delegate().equals(r2) == true) goto L7;
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    protected boolean standardEquals(@CheckForNull Object r1) {
        return Sets.a(this, r1);
    }

    protected int standardHashCode() {
        return Sets.b(this);
    }

    @Override // com.google.common.collect.s
    protected boolean standardRemoveAll(Collection<?> r1) {
        return Sets.g(this, (Collection) com.google.common.base.o.p(r1));
    }
}
