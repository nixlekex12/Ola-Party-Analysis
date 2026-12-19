package kotlinx.coroutines;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.ThreadContextKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class k2<T> extends kotlinx.coroutines.internal.z<T> {

    @NotNull
    private final ThreadLocal<Pair<CoroutineContext, Object>> f;
    private volatile boolean threadLocalIsSet;

    public k2(@NotNull CoroutineContext r3, @NotNull kotlin.coroutines.c<? super T> r4) {
        l2 r0 = l2.a;
        if (r3.get(r0) != null) goto L5;
        CoroutineContext r1 = r3.plus(r0);
    L6:
        super(r1, r4);
        this.f = new ThreadLocal();
        if ((r4.getContext().get(kotlin.coroutines.d.b8) instanceof CoroutineDispatcher) == true) goto L10;
        Object r5 = ThreadContextKt.c(r3, null);
        ThreadContextKt.a(r3, r5);
        c1(r3, r5);
        return;
    L10:
        return;
    L5:
        r1 = r3;
        goto L6
    }

    @Override // kotlinx.coroutines.internal.z, kotlinx.coroutines.a
    protected void X0(@Nullable Object r6) {
        if (this.threadLocalIsSet == false) goto L8;
        Pair<CoroutineContext, Object> r0 = this.f.get();
        if (r0 == null) goto L7;
        ThreadContextKt.a(r0.component1(), r0.component2());
    L7:
        this.f.remove();
    L8:
        Object r7 = a0.a(r6, this.d);
        kotlin.coroutines.c<T> r1 = this.d;
        CoroutineContext r2 = r1.getContext();
        k2<?> r3 = null;
        Object r4 = ThreadContextKt.c(r2, null);
        if (r4 == ThreadContextKt.a) goto L23;
        r3 = CoroutineContextKt.g(r1, r2, r4);
    L23:
        this.d.resumeWith(r7);     // Catch: Throwable -> L17
        Unit r8 = Unit.a;     // Catch: Throwable -> L17
        if (r3 != null) goto L14;
    L15:
        ThreadContextKt.a(r2, r4);
        return;
    L14:
        if (r3.b1() == true) goto L15;
        return;
    L17:
        th = move-exception;
        if (r3 != null) goto L20;
    L21:
        ThreadContextKt.a(r2, r4);
    L22:
        throw th;
    L20:
        if (r3.b1() == false) goto L22;
        goto L21
    }

    public final boolean b1() {
        if (this.threadLocalIsSet == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        this.f.remove();
        return !r0;
    L5:
        if (this.f.get() != null) goto L7;
        r0 = true;
        goto L8
    }

    public final void c1(@NotNull CoroutineContext r2, @Nullable Object r3) {
        this.threadLocalIsSet = true;
        this.f.set(kotlin.o.a(r2, r3));
    }
}
