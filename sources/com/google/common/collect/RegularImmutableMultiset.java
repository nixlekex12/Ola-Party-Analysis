package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    static final RegularImmutableMultiset<Object> EMPTY = null;
    final transient n0<E> contents;

    @CheckForNull
    @LazyInit
    private transient ImmutableSet<E> elementSet;
    private final transient int size;

    private final class ElementSet extends IndexedImmutableSet<E> {
        final /* synthetic */ RegularImmutableMultiset this$0;

        private ElementSet(RegularImmutableMultiset r1) {
            this.this$0 = r1;
        }

        /* synthetic */ ElementSet(RegularImmutableMultiset r1, a r2) {
            this(r1);
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object r2) {
            return this.this$0.contains(r2);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        E get(int r2) {
            return this.this$0.contents.i(r2);
        }

        @Override // com.google.common.collect.ImmutableCollection
        boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.contents.C();
        }
    }

    @GwtIncompatible
    private static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        SerializedForm(k0<? extends Object> r5) {
            int r0 = r5.entrySet().size();
            this.elements = new Object[r0];
            this.counts = new int[r0];
            Iterator<k0.a<? extends Object>> r6 = r5.entrySet().iterator();
            int r1 = 0;
        L4:
            if (r6.hasNext() == false) goto L6;
            k0.a<? extends Object> r2 = r6.next();
            this.elements[r1] = r2.getElement();
            this.counts[r1] = r2.getCount();
            r1 = r1 + 1;
            goto L4
        }

        /* JADX WARN: Multi-variable type inference failed */
        Object readResolve() {
            ImmutableMultiset.b r0 = new ImmutableMultiset.b(this.elements.length);
            int r1 = 0;
        L3:
            Object[] r2 = this.elements;
            if (r1 >= r2.length) goto L7;
            r0.j(r2[r1], this.counts[r1]);
            r1 = r1 + 1;
            goto L3
        L7:
            return r0.k();
        }
    }

    static /* synthetic */ class a {
    }

    static {
        EMPTY = new RegularImmutableMultiset(n0.b());
    }

    RegularImmutableMultiset(n0<E> r6) {
        this.contents = r6;
        long r0 = 0;
        int r2 = 0;
    L4:
        if (r2 >= r6.C()) goto L6;
        r0 = r0 + ((long) r6.k(r2));
        r2 = r2 + 1;
        goto L4
    L6:
        this.size = Ints.k(r0);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public int count(@CheckForNull Object r2) {
        return this.contents.f(r2);
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> r0 = this.elementSet;
        if (r0 != null) goto L6;
        ElementSet r1 = new ElementSet(this, null);
        this.elementSet = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.k0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }

    @Override // com.google.common.collect.ImmutableMultiset
    k0.a<E> getEntry(int r2) {
        return this.contents.g(r2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.k0
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    @GwtIncompatible
    Object writeReplace() {
        return new SerializedForm(this);
    }
}
