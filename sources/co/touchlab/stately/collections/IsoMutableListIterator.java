package co.touchlab.stately.collections;

import co.touchlab.stately.isolate.IsolateState;
import co.touchlab.stately.isolate.e;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class IsoMutableListIterator<T> extends IsolateState<ListIterator<T>> implements ListIterator<T>, a {
    public IsoMutableListIterator(@NotNull e<? extends ListIterator<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "stateHolder");
        super(r2);
    }

    @Override // java.util.ListIterator
    public void add(final T r2) {
        a(new AnonymousClass1(r2));
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return ((Boolean) a(C29031.INSTANCE)).booleanValue();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return ((Boolean) a(C29041.INSTANCE)).booleanValue();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public T next() {
        return (T) a(C29051.INSTANCE);
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return ((Number) a(C29061.INSTANCE)).intValue();
    }

    @Override // java.util.ListIterator
    public T previous() {
        return (T) a(C29071.INSTANCE);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return ((Number) a(C29081.INSTANCE)).intValue();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        a(C29091.INSTANCE);
    }

    @Override // java.util.ListIterator
    public void set(final T r2) {
        a(new C29101(r2));
    }
}
