package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.DoNotMock;
import java.lang.Comparable;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@Beta
@GwtIncompatible
@DoNotMock
@ElementTypesAreNonnullByDefault
public interface s0<C extends Comparable> {
    Set<Range<C>> asRanges();

    s0<C> complement();

    boolean encloses(Range<C> r1);

    boolean isEmpty();

    void removeAll(s0<C> r1);

    s0<C> subRangeSet(Range<C> r1);
}
