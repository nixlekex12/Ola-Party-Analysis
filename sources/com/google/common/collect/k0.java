package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface k0<E> extends Collection<E> {

    public interface a<E> {
        int getCount();

        @ParametricNullness
        E getElement();

        String toString();
    }

    @CanIgnoreReturnValue
    int add(@ParametricNullness E r1, int r2);

    boolean contains(@CheckForNull Object r1);

    @Override // java.util.Collection
    boolean containsAll(Collection<?> r1);

    int count(@CheckForNull @CompatibleWith Object r1);

    Set<E> elementSet();

    Set<a<E>> entrySet();

    boolean equals(@CheckForNull Object r1);

    int hashCode();

    Iterator<E> iterator();

    @CanIgnoreReturnValue
    int remove(@CheckForNull @CompatibleWith Object r1, int r2);

    @CanIgnoreReturnValue
    boolean remove(@CheckForNull Object r1);

    @CanIgnoreReturnValue
    int setCount(@ParametricNullness E r1, int r2);

    @CanIgnoreReturnValue
    boolean setCount(@ParametricNullness E r1, int r2, int r3);

    int size();
}
