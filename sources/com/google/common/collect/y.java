package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class y<E> extends s<E> implements k0<E> {
    protected y() {
    }

    @CanIgnoreReturnValue
    public int add(@ParametricNullness E r2, int r3) {
        return delegate().add(r2, r3);
    }

    @Override // com.google.common.collect.k0
    public int count(@CheckForNull Object r2) {
        return delegate().count(r2);
    }

    @Override // com.google.common.collect.s, com.google.common.collect.z
    protected abstract k0<E> delegate();

    @Override // com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.s, com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Collection delegate() {
        return delegate();
    }

    public Set<E> elementSet() {
        return delegate().elementSet();
    }

    public Set<k0.a<E>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Collection, com.google.common.collect.k0
    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L4;
    L7:
        return true;
    L4:
        if (delegate().equals(r2) == true) goto L7;
        return false;
    }

    @Override // java.util.Collection, com.google.common.collect.k0
    public int hashCode() {
        return delegate().hashCode();
    }

    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object r2, int r3) {
        return delegate().remove(r2, r3);
    }

    @CanIgnoreReturnValue
    public int setCount(@ParametricNullness E r2, int r3) {
        return delegate().setCount(r2, r3);
    }

    @CanIgnoreReturnValue
    public boolean setCount(@ParametricNullness E r2, int r3, int r4) {
        return delegate().setCount(r2, r3, r4);
    }

    protected boolean standardAdd(@ParametricNullness E r2) {
        add(r2, 1);
        return true;
    }

    @Override // com.google.common.collect.s
    @Beta
    protected boolean standardAddAll(Collection<? extends E> r1) {
        return Multisets.c(this, r1);
    }

    @Override // com.google.common.collect.s
    protected void standardClear() {
        Iterators.d(entrySet().iterator());
    }

    @Override // com.google.common.collect.s
    protected boolean standardContains(@CheckForNull Object r1) {
        if (count(r1) <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Beta
    protected int standardCount(@CheckForNull Object r4) {
        Iterator<k0.a<E>> r0 = entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        k0.a<E> r1 = r0.next();
        if (com.google.common.base.l.a(r1.getElement(), r4) == false) goto L4;
        return r1.getCount();
    L9:
        return 0;
    }

    protected boolean standardEquals(@CheckForNull Object r1) {
        return Multisets.f(this, r1);
    }

    protected int standardHashCode() {
        return entrySet().hashCode();
    }

    protected Iterator<E> standardIterator() {
        return Multisets.i(this);
    }

    @Override // com.google.common.collect.s
    protected boolean standardRemove(@CheckForNull Object r2) {
        if (remove(r2, 1) > 0) goto L7;
        return false;
    L7:
        return true;
    }

    @Override // com.google.common.collect.s
    protected boolean standardRemoveAll(Collection<?> r1) {
        return Multisets.k(this, r1);
    }

    @Override // com.google.common.collect.s
    protected boolean standardRetainAll(Collection<?> r1) {
        return Multisets.l(this, r1);
    }

    protected int standardSetCount(@ParametricNullness E r1, int r2) {
        return Multisets.m(this, r1, r2);
    }

    protected boolean standardSetCount(@ParametricNullness E r1, int r2, int r3) {
        return Multisets.n(this, r1, r2, r3);
    }

    protected int standardSize() {
        return Multisets.j(this);
    }

    @Override // com.google.common.collect.s
    protected String standardToString() {
        return entrySet().toString();
    }
}
