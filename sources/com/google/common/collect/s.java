package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class s<E> extends z implements Collection<E> {
    protected s() {
    }

    @CanIgnoreReturnValue
    public boolean add(@ParametricNullness E r2) {
        return delegate().add(r2);
    }

    @CanIgnoreReturnValue
    public boolean addAll(Collection<? extends E> r2) {
        return delegate().addAll(r2);
    }

    public void clear() {
        delegate().clear();
    }

    public boolean contains(@CheckForNull Object r2) {
        return delegate().contains(r2);
    }

    public boolean containsAll(Collection<?> r2) {
        return delegate().containsAll(r2);
    }

    @Override // com.google.common.collect.z
    protected /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // com.google.common.collect.z
    protected abstract Collection<E> delegate();

    @Override // java.util.Collection
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Iterator<E> iterator() {
        return delegate().iterator();
    }

    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object r2) {
        return delegate().remove(r2);
    }

    @CanIgnoreReturnValue
    public boolean removeAll(Collection<?> r2) {
        return delegate().removeAll(r2);
    }

    @CanIgnoreReturnValue
    public boolean retainAll(Collection<?> r2) {
        return delegate().retainAll(r2);
    }

    @Override // java.util.Collection
    public int size() {
        return delegate().size();
    }

    protected boolean standardAddAll(Collection<? extends E> r1) {
        return Iterators.a(this, r1.iterator());
    }

    protected void standardClear() {
        Iterators.d(iterator());
    }

    protected boolean standardContains(@CheckForNull Object r2) {
        return Iterators.f(iterator(), r2);
    }

    protected boolean standardContainsAll(Collection<?> r1) {
        return n.a(this, r1);
    }

    protected boolean standardIsEmpty() {
        return !iterator().hasNext();
    }

    protected boolean standardRemove(@CheckForNull Object r3) {
        Iterator<E> r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (com.google.common.base.l.a(r0.next(), r3) == false) goto L4;
        r0.remove();
        return true;
    L9:
        return false;
    }

    protected boolean standardRemoveAll(Collection<?> r2) {
        return Iterators.r(iterator(), r2);
    }

    protected boolean standardRetainAll(Collection<?> r2) {
        return Iterators.s(iterator(), r2);
    }

    protected Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    protected <T> T[] standardToArray(T[] r1) {
        return (T[]) m0.g(this, r1);
    }

    protected String standardToString() {
        return n.e(this);
    }

    public Object[] toArray() {
        return delegate().toArray();
    }

    @CanIgnoreReturnValue
    public <T> T[] toArray(T[] r2) {
        return (T[]) delegate().toArray(r2);
    }
}
