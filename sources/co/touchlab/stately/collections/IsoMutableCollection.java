package co.touchlab.stately.collections;

import co.touchlab.stately.isolate.IsolateState;
import co.touchlab.stately.isolate.e;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.b;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public class IsoMutableCollection<T> extends IsolateState<Collection<T>> implements Collection<T>, b {
    public IsoMutableCollection(@NotNull e<? extends Collection<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "stateHolder");
        super(r2);
    }

    @Override // java.util.Collection
    public boolean add(final T r2) {
        return ((Boolean) a(new AnonymousClass1(r2))).booleanValue();
    }

    @Override // java.util.Collection
    public boolean addAll(@NotNull final Collection<? extends T> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return ((Boolean) a(new C28891(r2))).booleanValue();
    }

    @Override // java.util.Collection
    public void clear() {
        a(C28901.INSTANCE);
    }

    @Override // java.util.Collection
    public boolean contains(final Object r2) {
        return ((Boolean) a(new C28911(r2))).booleanValue();
    }

    @Override // java.util.Collection
    public boolean containsAll(@NotNull final Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return ((Boolean) a(new C28921(r2))).booleanValue();
    }

    @Override // java.util.Collection
    public boolean equals(@Nullable final Object r2) {
        return ((Boolean) a(new C28931(r2))).booleanValue();
    }

    public int g() {
        return ((Number) a(C29001.INSTANCE)).intValue();
    }

    @Override // java.util.Collection
    public int hashCode() {
        return ((Number) a(C28941.INSTANCE)).intValue();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return ((Boolean) a(C28951.INSTANCE)).booleanValue();
    }

    @Override // java.util.Collection, java.lang.Iterable
    @NotNull
    public Iterator<T> iterator() {
        return (Iterator) a(new C28961(this));
    }

    @Override // java.util.Collection
    public boolean remove(final Object r2) {
        return ((Boolean) a(new C28971(r2))).booleanValue();
    }

    @Override // java.util.Collection
    public boolean removeAll(@NotNull final Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return ((Boolean) a(new C28981(r2))).booleanValue();
    }

    @Override // java.util.Collection
    public boolean retainAll(@NotNull final Collection<? extends Object> r2) {
        Intrinsics.checkNotNullParameter(r2, "elements");
        return ((Boolean) a(new C28991(r2))).booleanValue();
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return g();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return q.a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] r2) {
        Intrinsics.checkNotNullParameter(r2, "array");
        return (T[]) q.b(this, r2);
    }
}
