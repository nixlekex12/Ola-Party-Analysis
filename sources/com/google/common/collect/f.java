package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.lang.Comparable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
abstract class f<C extends Comparable> implements s0<C> {
    f() {
    }

    public void add(Range<C> r1) {
        throw new UnsupportedOperationException();
    }

    public void addAll(s0<C> r1) {
        addAll(r1.asRanges());
    }

    public void addAll(Iterable<Range<C>> r2) {
        Iterator<Range<C>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        add(r3.next());
        goto L4
    }

    public void clear() {
        remove(Range.all());
    }

    public boolean contains(C r1) {
        if (rangeContaining(r1) == null) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.common.collect.s0
    public abstract boolean encloses(Range<C> r1);

    public boolean enclosesAll(s0<C> r1) {
        return enclosesAll(r1.asRanges());
    }

    public boolean enclosesAll(Iterable<Range<C>> r2) {
        Iterator<Range<C>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (encloses(r3.next()) == true) goto L4;
        return false;
    L9:
        return true;
    }

    public boolean equals(@CheckForNull Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof s0) == true) goto L8;
        return false;
    L8:
        return asRanges().equals(((s0) r2).asRanges());
    }

    public final int hashCode() {
        return asRanges().hashCode();
    }

    public boolean intersects(Range<C> r1) {
        return !subRangeSet(r1).isEmpty();
    }

    @Override // com.google.common.collect.s0
    public boolean isEmpty() {
        return asRanges().isEmpty();
    }

    @CheckForNull
    public abstract Range<C> rangeContaining(C r1);

    public void remove(Range<C> r1) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.s0
    public void removeAll(s0<C> r1) {
        removeAll(r1.asRanges());
    }

    public void removeAll(Iterable<Range<C>> r2) {
        Iterator<Range<C>> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        remove(r3.next());
        goto L4
    }

    public final String toString() {
        return asRanges().toString();
    }
}
