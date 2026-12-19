package co.touchlab.stately.collections;

import co.touchlab.stately.isolate.IsolateState;
import co.touchlab.stately.isolate.e;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class IsoMutableIterator<T> extends IsolateState<Iterator<? extends T>> implements Iterator<T>, a {
    public IsoMutableIterator(@NotNull e<? extends Iterator<? extends T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "stateHolder");
        super(r2);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return ((Boolean) a(AnonymousClass1.INSTANCE)).booleanValue();
    }

    @Override // java.util.Iterator
    public T next() {
        return (T) a(C29011.INSTANCE);
    }

    @Override // java.util.Iterator
    public void remove() {
        a(C29021.INSTANCE);
    }
}
