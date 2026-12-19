package kotlinx.coroutines;

import kotlin.ExperimentalStdlibApi;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class CoroutineDispatcher extends kotlin.coroutines.a implements kotlin.coroutines.d {

    @NotNull
    public static final Key b = null;

    @ExperimentalStdlibApi
    public static final class Key extends kotlin.coroutines.b<kotlin.coroutines.d, CoroutineDispatcher> {
        private Key() {
            super(kotlin.coroutines.d.b8, AnonymousClass1.INSTANCE);
        }

        public /* synthetic */ Key(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new Key(null);
    }

    public CoroutineDispatcher() {
        super(kotlin.coroutines.d.b8);
    }

    @Override // kotlin.coroutines.d
    @NotNull
    public final <T> kotlin.coroutines.c<T> B(@NotNull kotlin.coroutines.c<? super T> r2) {
        return new kotlinx.coroutines.internal.h(this, r2);
    }

    public abstract void b0(@NotNull CoroutineContext r1, @NotNull Runnable r2);

    @Override // kotlin.coroutines.d
    public final void c(@NotNull kotlin.coroutines.c<?> r2) {
        Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((kotlinx.coroutines.internal.h) r2).q();
    }

    @InternalCoroutinesApi
    public void c0(@NotNull CoroutineContext r1, @NotNull Runnable r2) {
        b0(r1, r2);
    }

    public boolean d0(@NotNull CoroutineContext r1) {
        return true;
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public CoroutineDispatcher e0(int r2) {
        kotlinx.coroutines.internal.n.a(r2);
        return new kotlinx.coroutines.internal.m(this, r2);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a<E> r1) {
        return (E) kotlin.coroutines.d.a.a(this, r1);
    }

    @Override // kotlin.coroutines.a, kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a<?> r1) {
        return kotlin.coroutines.d.a.b(this, r1);
    }

    @NotNull
    public String toString() {
        return i0.a(this) + '@' + i0.b(this);
    }
}
