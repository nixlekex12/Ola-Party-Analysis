package co.touchlab.stately.collections;

import co.touchlab.stately.isolate.IsoStateKt;
import co.touchlab.stately.isolate.e;
import co.touchlab.stately.isolate.f;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public class IsoMutableList<T> extends IsoMutableCollection<T> implements List<T>, d {
    public IsoMutableList(@NotNull e<? extends List<T>> r2) {
        Intrinsics.checkNotNullParameter(r2, "stateHolder");
        super(r2);
    }

    public IsoMutableList(@Nullable f r2, @NotNull Function0<? extends List<T>> r3) {
        Intrinsics.checkNotNullParameter(r3, "producer");
        this(IsoStateKt.a(r2, r3));
    }

    public /* synthetic */ IsoMutableList(f r1, Function0 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = null;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = AnonymousClass1.INSTANCE;
    L8:
        this(r1, r2);
    }

    @Override // java.util.List
    public void add(final int r2, final T r3) {
        a(new IsoMutableList$add$$inlined$asAccess$1(r2, r3));
    }

    @Override // java.util.List
    public boolean addAll(final int r2, @NotNull final Collection<? extends T> r3) {
        Intrinsics.checkNotNullParameter(r3, "elements");
        return ((Boolean) a(new IsoMutableList$addAll$$inlined$asAccess$1(r2, r3))).booleanValue();
    }

    @Override // java.util.List
    public T get(final int r2) {
        return (T) a(new IsoMutableList$get$$inlined$asAccess$1(r2));
    }

    public T h(final int r2) {
        return (T) a(new IsoMutableList$removeAt$$inlined$asAccess$1(r2));
    }

    @Override // java.util.List
    public int indexOf(final Object r2) {
        return ((Number) a(new IsoMutableList$indexOf$$inlined$asAccess$1(r2))).intValue();
    }

    @Override // java.util.List
    public int lastIndexOf(final Object r2) {
        return ((Number) a(new IsoMutableList$lastIndexOf$$inlined$asAccess$1(r2))).intValue();
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<T> listIterator() {
        return (ListIterator) a(new IsoMutableList$listIterator$$inlined$asAccess$1(this));
    }

    @Override // java.util.List
    @NotNull
    public ListIterator<T> listIterator(final int r2) {
        return (ListIterator) a(new IsoMutableList$listIterator$$inlined$asAccess$2(this, r2));
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int r1) {
        return h(r1);
    }

    @Override // java.util.List
    public T set(final int r2, final T r3) {
        return (T) a(new IsoMutableList$set$$inlined$asAccess$1(r2, r3));
    }

    @Override // java.util.List
    @NotNull
    public List<T> subList(final int r2, final int r3) {
        return (List) a(new IsoMutableList$subList$$inlined$asAccess$1(this, r2, r3));
    }
}
