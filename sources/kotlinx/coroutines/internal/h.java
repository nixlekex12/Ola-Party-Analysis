package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.g2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class h<T> extends q0<T> implements kotlin.coroutines.jvm.internal.c, kotlin.coroutines.c<T> {

    @NotNull
    private static final AtomicReferenceFieldUpdater i = null;

    @Volatile
    @Nullable
    private volatile Object _reusableCancellableContinuation;

    @JvmField
    @NotNull
    public final CoroutineDispatcher d;

    @JvmField
    @NotNull
    public final kotlin.coroutines.c<T> f;

    @JvmField
    @Nullable
    public Object g;

    @JvmField
    @NotNull
    public final Object h;

    static {
        i = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull CoroutineDispatcher r2, @NotNull kotlin.coroutines.c<? super T> r3) {
        super(-1);
        this.d = r2;
        this.f = r3;
        this.g = i.a();
        this.h = ThreadContextKt.b(getContext());
    }

    private final kotlinx.coroutines.m<?> m() {
        Object r0 = i.get(this);
        if ((r0 instanceof kotlinx.coroutines.m) == true) goto L7;
        return null;
    L7:
        return (kotlinx.coroutines.m) r0;
    }

    @Override // kotlinx.coroutines.q0
    public void c(@Nullable Object r2, @NotNull Throwable r3) {
        if ((r2 instanceof kotlinx.coroutines.y) == false) goto L6;
        ((kotlinx.coroutines.y) r2).b.invoke(r3);
        return;
    }

    @Override // kotlinx.coroutines.q0
    @NotNull
    public kotlin.coroutines.c<T> d() {
        return this;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        kotlin.coroutines.c<T> r0 = this.f;
        if ((r0 instanceof kotlin.coroutines.jvm.internal.c) == true) goto L7;
        return null;
    L7:
        return (kotlin.coroutines.jvm.internal.c) r0;
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        return this.f.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.q0
    @Nullable
    public Object i() {
        Object r0 = this.g;
        this.g = i.a();
        return r0;
    }

    public final void j() {
        AtomicReferenceFieldUpdater r0 = i;
    L4:
        if (r0.get(this) == i.b) goto L4;
    }

    @Nullable
    public final kotlinx.coroutines.m<T> k() {
        AtomicReferenceFieldUpdater r0 = i;
    L3:
        Object r1 = r0.get(this);
        if (r1 == null) goto L5;
        if ((r1 instanceof kotlinx.coroutines.m) == true) goto L10;
        if (r1 == i.b) goto L3;
        if ((r1 instanceof Throwable) == true) goto L3;
        throw new IllegalStateException(("Inconsistent state " + r1).toString());
    L10:
        if (androidx.concurrent.futures.a.a(i, this, r1, i.b) == false) goto L3;
        return (kotlinx.coroutines.m) r1;
    L5:
        i.set(this, i.b);
        return null;
    }

    public final void l(@NotNull CoroutineContext r1, T r2) {
        this.g = r2;
        this.c = 1;
        this.d.c0(r1, this);
    }

    public final boolean n() {
        if (i.get(this) == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean p(@NotNull Throwable r6) {
        AtomicReferenceFieldUpdater r0 = i;
    L3:
        Object r1 = r0.get(this);
        d0 r2 = i.b;
        if (Intrinsics.c(r1, r2) == true) goto L6;
        if ((r1 instanceof Throwable) == true) goto L10;
        if (androidx.concurrent.futures.a.a(i, this, r1, null) == false) goto L3;
        return false;
    L10:
        return true;
    L6:
        if (androidx.concurrent.futures.a.a(i, this, r2, r6) == false) goto L3;
        return true;
    }

    public final void q() {
        j();
        kotlinx.coroutines.m<?> r0 = m();
        if (r0 == null) goto L6;
        r0.q();
        return;
    }

    @Nullable
    public final Throwable r(@NotNull kotlinx.coroutines.l<?> r5) {
        AtomicReferenceFieldUpdater r0 = i;
    L3:
        Object r1 = r0.get(this);
        d0 r2 = i.b;
        if (r1 != r2) goto L9;
        if (androidx.concurrent.futures.a.a(i, this, r2, r5) == false) goto L3;
        return null;
    L9:
        if ((r1 instanceof Throwable) == false) goto L17;
        if (androidx.concurrent.futures.a.a(i, this, r1, null) == false) goto L15;
        return (Throwable) r1;
    L15:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L17:
        throw new IllegalStateException(("Inconsistent state " + r1).toString());
    }

    @Override // kotlin.coroutines.c
    public void resumeWith(@NotNull Object r7) {
        CoroutineContext r0 = this.f.getContext();
        Object r3 = kotlinx.coroutines.a0.d(r7, null, 1, null);
        if (this.d.d0(r0) == false) goto L5;
        this.g = r3;
        this.c = 0;
        this.d.b0(r0, this);
        return;
    L5:
        x0 r1 = g2.a.b();
        if (r1.m0() == false) goto L8;
        this.g = r3;
        this.c = 0;
        r1.i0(this);
        return;
    L8:
        r1.k0(true);
        CoroutineContext r4 = getContext();     // Catch: Throwable -> L18
        Object r5 = ThreadContextKt.c(r4, this.h);     // Catch: Throwable -> L18
        this.f.resumeWith(r7);     // Catch: Throwable -> L15
        Unit r8 = Unit.a;     // Catch: Throwable -> L15
        ThreadContextKt.a(r4, r5);     // Catch: Throwable -> L18
    L13:
        if (r1.p0() == true) goto L13;
    L20:
        r1.f0(true);
        return;
    L15:
        th = move-exception;
        ThreadContextKt.a(r4, r5);     // Catch: Throwable -> L18
        throw th;     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        h(th, null);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        r1.f0(true);
        throw th;
    }

    @NotNull
    public String toString() {
        return "DispatchedContinuation[" + this.d + ", " + kotlinx.coroutines.i0.c(this.f) + ']';
    }
}
