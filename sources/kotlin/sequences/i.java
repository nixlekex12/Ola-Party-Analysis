package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class i<T> extends j<T> implements Iterator<T>, kotlin.coroutines.c<Unit>, kotlin.jvm.internal.markers.a {
    private int a;

    @Nullable
    private T b;

    @Nullable
    private Iterator<? extends T> c;

    @Nullable
    private kotlin.coroutines.c<? super Unit> d;

    public i() {
    }

    private final Throwable g() {
        int r0 = this.a;
        if (r0 == 4) goto L9;
        if (r0 == 5) goto L11;
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    L11:
        return new IllegalStateException("Iterator has failed.");
    L9:
        return new NoSuchElementException();
    }

    private final T h() {
        if (hasNext() == false) goto L7;
        return next();
    L7:
        throw new NoSuchElementException();
    }

    @Override // kotlin.sequences.j
    @Nullable
    public Object b(T r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        this.b = r2;
        this.a = 3;
        this.d = r3;
        Object r4 = kotlin.coroutines.intrinsics.a.d();
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        kotlin.coroutines.jvm.internal.e.c(r3);
    L6:
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L9;
        return r4;
    L9:
        return Unit.a;
    }

    @Override // kotlin.sequences.j
    @Nullable
    public Object d(@NotNull Iterator<? extends T> r2, @NotNull kotlin.coroutines.c<? super Unit> r3) {
        if (r2.hasNext() == false) goto L5;
        this.c = r2;
        this.a = 2;
        this.d = r3;
        Object r4 = kotlin.coroutines.intrinsics.a.d();
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        kotlin.coroutines.jvm.internal.e.c(r3);
    L10:
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L13;
        return r4;
    L13:
        return Unit.a;
    L5:
        return Unit.a;
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
    L2:
        int r0 = this.a;
        if (r0 == 0) goto L21;
        if (r0 != 1) goto L6;
        Iterator<? extends T> r1 = this.c;
        Intrinsics.e(r1);
        if (r1.hasNext() == true) goto L18;
        this.c = null;
        goto L21
    L18:
        this.a = 2;
        return true;
    L6:
        if (r0 != 2) goto L8;
    L15:
        return true;
    L8:
        if (r0 == 3) goto L15;
        if (r0 != 4) goto L14;
        return false;
    L14:
        throw g();
    L21:
        this.a = 5;
        kotlin.coroutines.c<? super Unit> r2 = this.d;
        Intrinsics.e(r2);
        this.d = null;
        Result.a r3 = Result.Companion;
        r2.resumeWith(Result.m826constructorimpl(Unit.a));
        goto L2
    }

    public final void i(@Nullable kotlin.coroutines.c<? super Unit> r1) {
        this.d = r1;
    }

    @Override // java.util.Iterator
    public T next() {
        int r0 = this.a;
        if (r0 == 0) goto L17;
        if (r0 == 1) goto L17;
        if (r0 != 2) goto L9;
        this.a = 1;
        Iterator<? extends T> r1 = this.c;
        Intrinsics.e(r1);
        return r1.next();
    L9:
        if (r0 != 3) goto L13;
        this.a = 0;
        T r2 = this.b;
        this.b = null;
        return r2;
    L13:
        throw g();
    L17:
        return h();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.c
    public void resumeWith(@NotNull Object r1) {
        kotlin.n.b(r1);
        this.a = 4;
    }
}
