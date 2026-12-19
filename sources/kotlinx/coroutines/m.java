package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@PublishedApi
@SourceDebugExtension
public class m<T> extends q0<T> implements l<T>, kotlin.coroutines.jvm.internal.c, m2 {

    @NotNull
    private static final AtomicIntegerFieldUpdater g = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater h = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater i = null;

    @Volatile
    private volatile int _decisionAndIndex;

    @Volatile
    @Nullable
    private volatile Object _parentHandle;

    @Volatile
    @Nullable
    private volatile Object _state;

    @NotNull
    private final kotlin.coroutines.c<T> d;

    @NotNull
    private final CoroutineContext f;

    static {
        g = AtomicIntegerFieldUpdater.newUpdater(m.class, "_decisionAndIndex");
        h = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_state");
        i = AtomicReferenceFieldUpdater.newUpdater(m.class, Object.class, "_parentHandle");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(@NotNull kotlin.coroutines.c<? super T> r1, int r2) {
        super(r2);
        this.d = r1;
        this.f = r1.getContext();
        this._decisionAndIndex = 536870911;
        this._state = d.a;
    }

    private final t0 C() {
        l1 r1 = (l1) getContext().get(l1.d8);
        if (r1 != null) goto L5;
        return null;
    L5:
        t0 r2 = l1.a.d(r1, true, false, new q(this), 2, null);
        androidx.concurrent.futures.a.a(i, this, null, r2);
        return r2;
    }

    private final void E(Object r21) {
        AtomicReferenceFieldUpdater r2 = h;
    L3:
        Object r11 = r2.get(this);
        if ((r11 instanceof d) == true) goto L6;
        if ((r11 instanceof j) == false) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == true) goto L13;
        boolean r4 = r11 instanceof x;
        if (r4 == true) goto L16;
        if ((r11 instanceof w) == true) goto L34;
        if ((r21 instanceof kotlinx.coroutines.internal.a0) == true) goto L49;
        Intrinsics.f(r21, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
        if (androidx.concurrent.futures.a.a(h, this, r11, new w(r11, (j) r21, null, null, null, 28, null)) == false) goto L3;
        return;
    L49:
        return;
    L34:
        w r12 = (w) r11;
        if (r12.b == null) goto L38;
        I(r21, r11);
    L38:
        if ((r21 instanceof kotlinx.coroutines.internal.a0) == true) goto L39;
        Intrinsics.f(r21, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
        j r14 = (j) r21;
        if (r12.c() == true) goto L42;
        if (androidx.concurrent.futures.a.a(h, this, r11, w.b(r12, null, r14, null, null, null, 29, null)) == false) goto L3;
        return;
    L42:
        k(r14, r12.e);
        return;
    L39:
        return;
    L16:
        x r5 = (x) r11;
        if (r5.b() == true) goto L20;
        I(r21, r11);
    L20:
        if ((r11 instanceof p) == false) goto L71;
        Throwable r6 = null;
        if (r4 == true) goto L25;
        r5 = null;
    L25:
        if (r5 == null) goto L28;
        r6 = r5.a;
    L28:
        if ((r21 instanceof j) == false) goto L30;
        k((j) r21, r6);
        return;
    L30:
        Intrinsics.f(r21, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
        m((kotlinx.coroutines.internal.a0) r21, r6);
        return;
    L71:
        return;
    L13:
        I(r21, r11);
        goto L3
    L11:
        r3 = r11 instanceof kotlinx.coroutines.internal.a0;
        goto L12
    L6:
        if (androidx.concurrent.futures.a.a(h, this, r11, r21) == false) goto L3;
    }

    private final boolean G() {
        if (r0.c(this.c) == false) goto L7;
        kotlin.coroutines.c<T> r0 = this.d;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        if (((kotlinx.coroutines.internal.h) r0).n() == false) goto L7;
        return true;
    L7:
        return false;
    }

    private final j H(Function1<? super Throwable, Unit> r2) {
        if ((r2 instanceof j) == false) goto L6;
        return (j) r2;
    L6:
        return new i1(r2);
    }

    private final void I(Object r4, Object r5) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + r4 + ", already has " + r5).toString());
    }

    private final void N(Object r10, int r11, Function1<? super Throwable, Unit> r12) {
        AtomicReferenceFieldUpdater r0 = h;
    L3:
        Object r1 = r0.get(this);
        if ((r1 instanceof y1) == false) goto L10;
        Object r2 = P((y1) r1, r10, r11, r12, null);
        if (androidx.concurrent.futures.a.a(h, this, r1, r2) == false) goto L3;
        r();
        s(r11);
        return;
    L10:
        if ((r1 instanceof p) == false) goto L16;
        p r3 = (p) r1;
        if (r3.c() == false) goto L16;
        if (r12 == null) goto L21;
        l(r12, r3.a);
        return;
    L21:
        return;
    L16:
        j(r10);
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void O(m r0, Object r1, int r2, Function1 r3, int r4, Object r5) {
        if (r5 != null) goto L9;
        if ((r4 & 4) == 0) goto L6;
        r3 = null;
    L6:
        r0.N(r1, r2, r3);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
    }

    private final Object P(y1 r9, Object r10, int r11, Function1<? super Throwable, Unit> r12, Object r13) {
        if ((r10 instanceof x) == false) goto L6;
        return r10;
    L6:
        if (r0.b(r11) == true) goto L9;
        if (r13 != null) goto L9;
        return r10;
    L9:
        if (r12 != null) goto L14;
        if ((r9 instanceof j) == true) goto L14;
        if (r13 != null) goto L14;
        return r10;
    L14:
        if ((r9 instanceof j) == false) goto L16;
        j r14 = (j) r9;
    L18:
        return new w(r10, r14, r12, r13, null, 16, null);
    L16:
        r14 = null;
        goto L18
    }

    private final boolean Q() {
        AtomicIntegerFieldUpdater r0 = g;
    L3:
        int r1 = r0.get(this);
        int r2 = r1 >> 29;
        if (r2 != 0) goto L5;
        if (g.compareAndSet(this, r1, 1073741824 + (536870911 & r1)) == false) goto L3;
        return true;
    L5:
        if (r2 != 1) goto L9;
        return false;
    L9:
        throw new IllegalStateException("Already resumed".toString());
    }

    private final kotlinx.coroutines.internal.d0 R(Object r10, Object r11, Function1<? super Throwable, Unit> r12) {
        AtomicReferenceFieldUpdater r0 = h;
    L3:
        Object r1 = r0.get(this);
        if ((r1 instanceof y1) == false) goto L10;
        Object r2 = P((y1) r1, r10, this.c, r12, r11);
        if (androidx.concurrent.futures.a.a(h, this, r1, r2) == false) goto L3;
        r();
        return n.a;
    L10:
        if ((r1 instanceof w) == false) goto L19;
        if (r11 != null) goto L13;
        return null;
    L13:
        if (((w) r1).d == r11) goto L15;
        return null;
    L15:
        return n.a;
    L19:
        return null;
    }

    private final boolean S() {
        AtomicIntegerFieldUpdater r0 = g;
    L3:
        int r1 = r0.get(this);
        int r2 = r1 >> 29;
        if (r2 != 0) goto L6;
        if (g.compareAndSet(this, r1, 536870912 + (536870911 & r1)) == false) goto L3;
        return true;
    L6:
        if (r2 != 2) goto L10;
        return false;
    L10:
        throw new IllegalStateException("Already suspended".toString());
    }

    private final Void j(Object r4) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + r4).toString());
    }

    private final void m(kotlinx.coroutines.internal.a0<?> r4, Throwable r5) {
        int r0 = g.get(this) & 536870911;
        if (r0 == 536870911) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L13;
        r4.o(r0, r5, getContext());     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        d0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
        return;
    L13:
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
    L5:
        r1 = false;
        goto L6
    }

    private final boolean p(Throwable r3) {
        if (G() == true) goto L6;
        return false;
    L6:
        kotlin.coroutines.c<T> r0 = this.d;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((kotlinx.coroutines.internal.h) r0).p(r3);
    }

    private final void r() {
        if (G() == true) goto L6;
        q();
        return;
    }

    private final void s(int r2) {
        if (Q() == false) goto L5;
        return;
    L5:
        r0.a(this, r2);
    }

    private final t0 u() {
        return (t0) i.get(this);
    }

    private final String z() {
        Object r0 = w();
        if ((r0 instanceof y1) == false) goto L6;
        return "Active";
    L6:
        if ((r0 instanceof p) == false) goto L8;
        return "Cancelled";
    L8:
        return "Completed";
    }

    @Override // kotlinx.coroutines.l
    @Nullable
    public Object A(T r1, @Nullable Object r2, @Nullable Function1<? super Throwable, Unit> r3) {
        return R(r1, r2, r3);
    }

    public void B() {
        t0 r0 = C();
        if (r0 != null) goto L6;
        return;
    L6:
        if (F() == false) goto L9;
        r0.dispose();
        i.set(this, x1.a);
        return;
    }

    @Override // kotlinx.coroutines.l
    public void D(@NotNull CoroutineDispatcher r7, T r8) {
        kotlin.coroutines.c<T> r0 = this.d;
        CoroutineDispatcher r2 = null;
        if ((r0 instanceof kotlinx.coroutines.internal.h) == false) goto L5;
        kotlinx.coroutines.internal.h r1 = (kotlinx.coroutines.internal.h) r0;
    L6:
        if (r1 == null) goto L8;
        r2 = r1.d;
    L8:
        if (r2 != r7) goto L10;
        int r3 = 4;
    L11:
        O(this, r8, r3, null, 4, null);
        return;
    L10:
        r3 = this.c;
        goto L11
    L5:
        r1 = null;
        goto L6
    }

    public boolean F() {
        return !(w() instanceof y1);
    }

    @NotNull
    protected String J() {
        return "CancellableContinuation";
    }

    public final void K(@NotNull Throwable r2) {
        if (p(r2) == false) goto L5;
        return;
    L5:
        n(r2);
        r();
    }

    public final void L() {
        kotlin.coroutines.c<T> r0 = this.d;
        if ((r0 instanceof kotlinx.coroutines.internal.h) == false) goto L5;
        kotlinx.coroutines.internal.h r1 = (kotlinx.coroutines.internal.h) r0;
    L6:
        if (r1 == null) goto L12;
        Throwable r2 = r1.r(this);
        if (r2 == null) goto L13;
        q();
        n(r2);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    @JvmName
    public final boolean M() {
        AtomicReferenceFieldUpdater r0 = h;
        Object r1 = r0.get(this);
        if ((r1 instanceof w) == true) goto L5;
    L8:
        g.set(this, 536870911);
        r0.set(this, d.a);
        return true;
    L5:
        if (((w) r1).d == null) goto L8;
        q();
        return false;
    }

    @Override // kotlinx.coroutines.l
    public boolean a() {
        return w() instanceof y1;
    }

    @Override // kotlinx.coroutines.m2
    public void b(@NotNull kotlinx.coroutines.internal.a0<?> r5, int r6) {
        AtomicIntegerFieldUpdater r0 = g;
    L3:
        int r1 = r0.get(this);
        if ((r1 & 536870911) != 536870911) goto L6;
        boolean r2 = true;
    L7:
        if (r2 == false) goto L13;
        if (r0.compareAndSet(this, r1, ((r1 >> 29) << 29) + r6) == false) goto L3;
        E(r5);
        return;
    L13:
        throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
    L6:
        r2 = false;
        goto L7
    }

    @Override // kotlinx.coroutines.q0
    public void c(@Nullable Object r20, @NotNull Throwable r21) {
        AtomicReferenceFieldUpdater r1 = h;
    L3:
        Object r10 = r1.get(this);
        if ((r10 instanceof y1) == true) goto L22;
        if ((r10 instanceof x) == true) goto L7;
        if ((r10 instanceof w) == true) goto L10;
        if (androidx.concurrent.futures.a.a(h, this, r10, new w(r10, null, null, null, r21, 14, null)) == false) goto L3;
        return;
    L10:
        w r2 = (w) r10;
        if ((!r2.c()) == false) goto L17;
        if (androidx.concurrent.futures.a.a(h, this, r10, w.b(r2, null, null, null, null, r21, 15, null)) == false) goto L3;
        r2.d(this, r21);
        return;
    L17:
        throw new IllegalStateException("Must be called at most once".toString());
    L7:
        return;
    L22:
        throw new IllegalStateException("Not completed".toString());
    }

    @Override // kotlinx.coroutines.q0
    @NotNull
    public final kotlin.coroutines.c<T> d() {
        return this.d;
    }

    @Override // kotlinx.coroutines.q0
    @Nullable
    public Throwable e(@Nullable Object r1) {
        Throwable r2 = super.e(r1);
        if (r2 != null) goto L7;
        return null;
    L7:
        return r2;
    }

    @Override // kotlinx.coroutines.l
    public void f(@NotNull CoroutineDispatcher r10, @NotNull Throwable r11) {
        kotlin.coroutines.c<T> r0 = this.d;
        CoroutineDispatcher r2 = null;
        if ((r0 instanceof kotlinx.coroutines.internal.h) == false) goto L5;
        kotlinx.coroutines.internal.h r1 = (kotlinx.coroutines.internal.h) r0;
    L6:
        x r4 = new x(r11, false, 2, null);
        if (r1 == null) goto L9;
        r2 = r1.d;
    L9:
        if (r2 != r10) goto L11;
        int r5 = 4;
    L12:
        O(this, r4, r5, null, 4, null);
        return;
    L11:
        r5 = this.c;
        goto L12
    L5:
        r1 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.q0
    public <T> T g(@Nullable Object r2) {
        if ((r2 instanceof w) == true) goto L5;
        return r2;
    L5:
        return (T) ((w) r2).a;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public kotlin.coroutines.jvm.internal.c getCallerFrame() {
        kotlin.coroutines.c<T> r0 = this.d;
        if ((r0 instanceof kotlin.coroutines.jvm.internal.c) == true) goto L7;
        return null;
    L7:
        return (kotlin.coroutines.jvm.internal.c) r0;
    }

    @Override // kotlin.coroutines.c
    @NotNull
    public CoroutineContext getContext() {
        return this.f;
    }

    @Override // kotlin.coroutines.jvm.internal.c
    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.q0
    @Nullable
    public Object i() {
        return w();
    }

    public final void k(@NotNull j r4, @Nullable Throwable r5) {
        r4.g(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        d0.a(getContext(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th));
    }

    public final void l(@NotNull Function1<? super Throwable, Unit> r4, @NotNull Throwable r5) {
        r4.invoke(r5);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        d0.a(getContext(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th));
    }

    public boolean n(@Nullable Throwable r7) {
        AtomicReferenceFieldUpdater r0 = h;
    L3:
        Object r1 = r0.get(this);
        boolean r3 = false;
        if ((r1 instanceof y1) == false) goto L5;
        if ((r1 instanceof j) == false) goto L9;
    L10:
        r3 = true;
    L11:
        p r2 = new p(this, r7, r3);
        if (androidx.concurrent.futures.a.a(h, this, r1, r2) == false) goto L3;
        y1 r4 = (y1) r1;
        if ((r4 instanceof j) == false) goto L17;
        k((j) r1, r7);
    L19:
        r();
        s(this.c);
        return true;
    L17:
        if ((r4 instanceof kotlinx.coroutines.internal.a0) == false) goto L19;
        m((kotlinx.coroutines.internal.a0) r1, r7);
        goto L19
    L9:
        if ((r1 instanceof kotlinx.coroutines.internal.a0) == false) goto L11;
    L5:
        return false;
    }

    @Override // kotlinx.coroutines.l
    public void o(T r2, @Nullable Function1<? super Throwable, Unit> r3) {
        N(r2, this.c, r3);
    }

    public final void q() {
        t0 r0 = u();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.dispose();
        i.set(this, x1.a);
    }

    @Override // kotlin.coroutines.c
    public void resumeWith(@NotNull Object r7) {
        O(this, a0.c(r7, this), this.c, null, 4, null);
    }

    @NotNull
    public Throwable t(@NotNull l1 r1) {
        return r1.K();
    }

    @NotNull
    public String toString() {
        return J() + '(' + i0.c(this.d) + "){" + z() + "}@" + i0.b(this);
    }

    @PublishedApi
    @Nullable
    public final Object v() {
        boolean r0 = G();
        if (S() == true) goto L5;
        if (r0 == false) goto L13;
        L();
    L13:
        Object r1 = w();
        if ((r1 instanceof x) == true) goto L27;
        if (r0.b(this.c) == false) goto L25;
        l1 r2 = (l1) getContext().get(l1.d8);
        if (r2 == null) goto L25;
        if (r2.a() == true) goto L25;
        CancellationException r3 = r2.K();
        c(r1, r3);
        throw r3;
    L25:
        return g(r1);
    L27:
        throw ((x) r1).a;
    L5:
        if (u() != null) goto L7;
        C();
    L7:
        if (r0 == false) goto L10;
        L();
    L10:
        return kotlin.coroutines.intrinsics.a.d();
    }

    @Nullable
    public final Object w() {
        return h.get(this);
    }

    @Override // kotlinx.coroutines.l
    public void x(@NotNull Object r1) {
        s(this.c);
    }

    @Override // kotlinx.coroutines.l
    public void y(@NotNull Function1<? super Throwable, Unit> r1) {
        E(H(r1));
    }
}
