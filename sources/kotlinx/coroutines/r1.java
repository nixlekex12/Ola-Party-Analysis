package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@SourceDebugExtension
public class r1 implements l1, t, z1 {

    @NotNull
    private static final AtomicReferenceFieldUpdater a = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater b = null;

    @Volatile
    @Nullable
    private volatile Object _parentHandle;

    @Volatile
    @Nullable
    private volatile Object _state;

    @SourceDebugExtension
    private static final class a<T> extends m<T> {

        @NotNull
        private final r1 j;

        public a(@NotNull kotlin.coroutines.c<? super T> r2, @NotNull r1 r3) {
            super(r2, 1);
            this.j = r3;
        }

        @Override // kotlinx.coroutines.m
        @NotNull
        protected String J() {
            return "AwaitContinuation";
        }

        @Override // kotlinx.coroutines.m
        @NotNull
        public Throwable t(@NotNull l1 r3) {
            Object r0 = this.j.p0();
            if ((r0 instanceof c) == false) goto L8;
            Throwable r1 = ((c) r0).e();
            if (r1 == null) goto L8;
            return r1;
        L8:
            if ((r0 instanceof x) == false) goto L12;
            return ((x) r0).a;
        L12:
            return r3.K();
        }
    }

    private static final class b extends q1 {

        @NotNull
        private final r1 f;

        @NotNull
        private final c g;

        @NotNull
        private final s h;

        @Nullable
        private final Object i;

        public b(@NotNull r1 r1, @NotNull c r2, @NotNull s r3, @Nullable Object r4) {
            this.f = r1;
            this.g = r2;
            this.h = r3;
            this.i = r4;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
            q(r1);
            return Unit.a;
        }

        @Override // kotlinx.coroutines.z
        public void q(@Nullable Throwable r4) {
            r1.I(this.f, this.g, this.h, this.i);
        }
    }

    @SourceDebugExtension
    private static final class c implements f1 {

        @NotNull
        private static final AtomicIntegerFieldUpdater b = null;

        @NotNull
        private static final AtomicReferenceFieldUpdater c = null;

        @NotNull
        private static final AtomicReferenceFieldUpdater d = null;

        @Volatile
        @Nullable
        private volatile Object _exceptionsHolder;

        @Volatile
        private volatile int _isCompleting;

        @Volatile
        @Nullable
        private volatile Object _rootCause;

        @NotNull
        private final w1 a;

        static {
            b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting");
            c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause");
            d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder");
        }

        public c(@NotNull w1 r1, boolean r2, @Nullable Throwable r3) {
            this.a = r1;
            this._isCompleting = r2 ? 1 : 0;
            this._rootCause = r3;
        }

        private final ArrayList<Throwable> c() {
            return new ArrayList(4);
        }

        private final Object d() {
            return d.get(this);
        }

        private final void k(Object r2) {
            d.set(this, r2);
        }

        @Override // kotlinx.coroutines.f1
        public boolean a() {
            if (e() != null) goto L5;
            return true;
        L5:
            return false;
        }

        public final void b(@NotNull Throwable r4) {
            Throwable r0 = e();
            if (r0 != null) goto L6;
            l(r4);
            return;
        L6:
            if (r4 != r0) goto L8;
            return;
        L8:
            Object r1 = d();
            if (r1 != null) goto L12;
            k(r4);
            return;
        L12:
            if ((r1 instanceof Throwable) == false) goto L17;
            if (r4 != r1) goto L15;
            return;
        L15:
            ArrayList<Throwable> r2 = c();
            r2.add(r1);
            r2.add(r4);
            k(r2);
            return;
        L17:
            if ((r1 instanceof ArrayList) == false) goto L21;
            ((ArrayList) r1).add(r4);
            return;
        L21:
            throw new IllegalStateException(("State is " + r1).toString());
        }

        @Nullable
        public final Throwable e() {
            return (Throwable) c.get(this);
        }

        public final boolean f() {
            if (e() == null) goto L5;
            return true;
        L5:
            return false;
        }

        public final boolean g() {
            if (b.get(this) == 0) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // kotlinx.coroutines.f1
        @NotNull
        public w1 getList() {
            return this.a;
        }

        public final boolean h() {
            if (d() != s1.e()) goto L5;
            return true;
        L5:
            return false;
        }

        @NotNull
        public final List<Throwable> i(@Nullable Throwable r4) {
            Object r0 = d();
            if (r0 != null) goto L6;
            ArrayList<Throwable> r1 = c();
        L11:
            Throwable r2 = e();
            if (r2 == null) goto L14;
            r1.add(0, r2);
        L14:
            if (r4 != null) goto L16;
        L18:
            k(s1.e());
            return r1;
        L16:
            if (Intrinsics.c(r4, r2) == true) goto L18;
            r1.add(r4);
            goto L18
        L6:
            if ((r0 instanceof Throwable) == false) goto L9;
            ArrayList<Throwable> r3 = c();
            r3.add(r0);
            r1 = r3;
            goto L11
        L9:
            if ((r0 instanceof ArrayList) == false) goto L21;
            r1 = (ArrayList) r0;
            goto L11
        L21:
            throw new IllegalStateException(("State is " + r0).toString());
        }

        public final void j(boolean r2) {
            b.set(this, r2 ? 1 : 0);
        }

        public final void l(@Nullable Throwable r2) {
            c.set(this, r2);
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + f() + ", completing=" + g() + ", rootCause=" + e() + ", exceptions=" + d() + ", list=" + getList() + ']';
        }
    }

    private final class d extends q1 {

        @NotNull
        private final kotlinx.coroutines.selects.k<?> f;
        final /* synthetic */ r1 g;

        public d(@NotNull r1 r1, kotlinx.coroutines.selects.k<?> r2) {
            this.g = r1;
            this.f = r2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
            q(r1);
            return Unit.a;
        }

        @Override // kotlinx.coroutines.z
        public void q(@Nullable Throwable r3) {
            Object r4 = this.g.p0();
            if ((r4 instanceof x) == true) goto L6;
            r4 = s1.h(r4);
        L6:
            this.f.e(this.g, r4);
        }
    }

    private final class e extends q1 {

        @NotNull
        private final kotlinx.coroutines.selects.k<?> f;
        final /* synthetic */ r1 g;

        public e(@NotNull r1 r1, kotlinx.coroutines.selects.k<?> r2) {
            this.g = r1;
            this.f = r2;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
            q(r1);
            return Unit.a;
        }

        @Override // kotlinx.coroutines.z
        public void q(@Nullable Throwable r3) {
            this.f.e(this.g, Unit.a);
        }
    }

    @SourceDebugExtension
    public static final class f extends LockFreeLinkedListNode.a {
        final /* synthetic */ r1 d;
        final /* synthetic */ Object e;

        public f(LockFreeLinkedListNode r1, r1 r2, Object r3) {
            this.d = r2;
            this.e = r3;
            super(r1);
        }

        @Override // kotlinx.coroutines.internal.b
        public /* bridge */ /* synthetic */ Object d(LockFreeLinkedListNode r1) {
            return f(r1);
        }

        @Nullable
        public Object f(@NotNull LockFreeLinkedListNode r2) {
            if (this.d.p0() != this.e) goto L5;
            boolean r3 = true;
        L6:
            if (r3 == false) goto L9;
            return null;
        L9:
            return kotlinx.coroutines.internal.p.a();
        L5:
            r3 = false;
            goto L6
        }
    }

    static {
        a = AtomicReferenceFieldUpdater.newUpdater(r1.class, Object.class, "_state");
        b = AtomicReferenceFieldUpdater.newUpdater(r1.class, Object.class, "_parentHandle");
    }

    public r1(boolean r1) {
        if (r1 == false) goto L5;
        w0 r2 = s1.c();
    L6:
        this._state = r2;
        return;
    L5:
        r2 = s1.d();
        goto L6
    }

    private final s A0(LockFreeLinkedListNode r2) {
    L3:
        if (r2.l() == false) goto L5;
        r2 = r2.k();
    L5:
        r2 = r2.j();
        if (r2.l() == true) goto L5;
        if ((r2 instanceof s) == true) goto L10;
        if ((r2 instanceof w1) == false) goto L5;
        return null;
    L10:
        return (s) r2;
    }

    private final void B0(w1 r7, Throwable r8) {
        F0(r8);
        Object r0 = r7.i();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        LockFreeLinkedListNode r1 = (LockFreeLinkedListNode) r0;
        CompletionHandlerException r2 = null;
    L4:
        if (Intrinsics.c(r1, r7) == true) goto L15;
        if ((r1 instanceof m1) == false) goto L14;
        q1 r3 = (q1) r1;
        r3.q(r8);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r2 == null) goto L13;
        kotlin.e.a(r2, th);
        goto L14
    L13:
        r2 = new CompletionHandlerException("Exception in completion handler " + r3 + " for " + this, th);
        Unit r4 = Unit.a;
    L14:
        r1 = r1.j();
        goto L4
    L15:
        if (r2 == null) goto L17;
        r0(r2);
    L17:
        Z(r8);
    }

    private final void C0(w1 r7, Throwable r8) {
        Object r0 = r7.i();
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        LockFreeLinkedListNode r1 = (LockFreeLinkedListNode) r0;
        CompletionHandlerException r2 = null;
    L4:
        if (Intrinsics.c(r1, r7) == true) goto L15;
        if ((r1 instanceof q1) == false) goto L14;
        q1 r3 = (q1) r1;
        r3.q(r8);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        if (r2 == null) goto L13;
        kotlin.e.a(r2, th);
        goto L14
    L13:
        r2 = new CompletionHandlerException("Exception in completion handler " + r3 + " for " + this, th);
        Unit r4 = Unit.a;
    L14:
        r1 = r1.j();
        goto L4
    L15:
        if (r2 == null) goto L25;
        r0(r2);
        return;
    }

    private final Object D0(Object r1, Object r2) {
        if ((r2 instanceof x) == true) goto L6;
        return r2;
    L6:
        throw ((x) r2).a;
    }

    private final void E0(kotlinx.coroutines.selects.k<?> r2, Object r3) {
    L2:
        Object r4 = p0();
        if ((r4 instanceof f1) == false) goto L5;
        if (N0(r4) < 0) goto L2;
        r2.d(j(new d(this, r2)));
        return;
    L5:
        if ((r4 instanceof x) == true) goto L8;
        r4 = s1.h(r4);
    L8:
        r2.c(r4);
    }

    public static final /* synthetic */ String H(r1 r0) {
        return r0.b0();
    }

    public static final /* synthetic */ void I(r1 r0, c r1, s r2, Object r3) {
        r0.e0(r1, r2, r3);
    }

    private final void I0(w0 r3) {
        w1 r0 = new w1();
        Object r1 = r0;
        if (r3.a() == true) goto L6;
        r1 = new e1(r0);
    L6:
        androidx.concurrent.futures.a.a(a, this, r3, r1);
    }

    public static final /* synthetic */ Object J(r1 r0, Object r1, Object r2) {
        return r0.D0(r1, r2);
    }

    private final void J0(q1 r3) {
        r3.e(new w1());
        LockFreeLinkedListNode r0 = r3.j();
        androidx.concurrent.futures.a.a(a, this, r3, r0);
    }

    private final void K0(kotlinx.coroutines.selects.k<?> r1, Object r2) {
        if (u0() == true) goto L6;
        r1.c(Unit.a);
        return;
    L6:
        r1.d(j(new e(this, r1)));
    }

    public static final /* synthetic */ void L(r1 r0, kotlinx.coroutines.selects.k r1, Object r2) {
        r0.E0(r1, r2);
    }

    public static final /* synthetic */ void M(r1 r0, kotlinx.coroutines.selects.k r1, Object r2) {
        r0.K0(r1, r2);
    }

    private final boolean N(Object r3, w1 r4, q1 r5) {
        f r0 = new f(r5, this, r3);
    L3:
        int r6 = r4.k().p(r5, r4, r0);
        if (r6 == 1) goto L13;
        if (r6 != 2) goto L3;
        return false;
    L13:
        return true;
    }

    private final int N0(Object r5) {
        if ((r5 instanceof w0) == false) goto L13;
        if (((w0) r5).a() == false) goto L8;
        return 0;
    L8:
        if (androidx.concurrent.futures.a.a(a, this, r5, s1.c()) == true) goto L10;
        return -1;
    L10:
        H0();
        return 1;
    L13:
        if ((r5 instanceof e1) == true) goto L15;
        return 0;
    L15:
        if (androidx.concurrent.futures.a.a(a, this, r5, ((e1) r5).getList()) == true) goto L17;
        return -1;
    L17:
        H0();
        return 1;
    }

    private final void O(Throwable r4, List<? extends Throwable> r5) {
        if (r5.size() > 1) goto L5;
        return;
    L5:
        Set r0 = Collections.newSetFromMap(new IdentityHashMap(r5.size()));
        Iterator<? extends Throwable> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L16;
        Throwable r1 = r6.next();
        if (r1 == r4) goto L7;
        if (r1 == r4) goto L7;
        if ((r1 instanceof CancellationException) == true) goto L7;
        if (r0.add(r1) == false) goto L7;
        kotlin.e.a(r4, r1);
        goto L7
    }

    private final String O0(Object r3) {
        if ((r3 instanceof c) == false) goto L11;
        c r4 = (c) r3;
        if (r4.f() == false) goto L8;
        return "Cancelling";
    L8:
        if (r4.g() == false) goto L22;
        return "Completing";
    L22:
        return "Active";
    L11:
        if ((r3 instanceof f1) == false) goto L17;
        if (((f1) r3).a() == true) goto L26;
        return "New";
    L26:
        return "Active";
    L17:
        if ((r3 instanceof x) == false) goto L19;
        return "Cancelled";
    L19:
        return "Completed";
    }

    public static /* synthetic */ CancellationException Q0(r1 r0, Throwable r1, String r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L7;
        r2 = null;
    L7:
        return r0.P0(r1, r2);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
    }

    private final boolean S0(f1 r3, Object r4) {
        if (androidx.concurrent.futures.a.a(a, this, r3, s1.g(r4)) == true) goto L6;
        return false;
    L6:
        F0(null);
        G0(r4);
        d0(r3, r4);
        return true;
    }

    private final Object T(kotlin.coroutines.c<Object> r3) {
        a r0 = new a(kotlin.coroutines.intrinsics.a.c(r3), this);
        r0.B();
        o.a(r0, j(new a2(r0)));
        Object r1 = r0.v();
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r3);
    L5:
        return r1;
    }

    private final boolean T0(f1 r5, Throwable r6) {
        w1 r0 = n0(r5);
        if (r0 != null) goto L5;
        return false;
    L5:
        c r2 = new c(r0, false, r6);
        if (androidx.concurrent.futures.a.a(a, this, r5, r2) == true) goto L8;
        return false;
    L8:
        B0(r0, r6);
        return true;
    }

    private final Object U0(Object r2, Object r3) {
        if ((r2 instanceof f1) == true) goto L7;
        return s1.a();
    L7:
        if ((r2 instanceof w0) == true) goto L11;
        if ((r2 instanceof q1) == true) goto L11;
    L20:
        return V0((f1) r2, r3);
    L11:
        if ((r2 instanceof s) == true) goto L20;
        if ((r3 instanceof x) == true) goto L20;
        if (S0((f1) r2, r3) == false) goto L18;
        return r3;
    L18:
        return s1.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, kotlinx.coroutines.r1] */
    private final Object V0(f1 r9, Object r10) {
        w1 r0 = n0(r9);
        if (r0 == null) goto L5;
        ?? r2 = 0;
        if ((r9 instanceof c) == false) goto L9;
        c r1 = (c) r9;
    L10:
        boolean r3 = false;
        if (r1 != null) goto L13;
        r1 = new c(r0, false, null);
    L13:
        Ref$ObjectRef r4 = new Ref$ObjectRef();
        monitor-enter(r1);
    L53:
        th = move-exception;
        throw th;
    L16:
        if (r1.g() == false) goto L21;
        kotlinx.coroutines.internal.d0 r11 = s1.a();     // Catch: Throwable -> L53
        monitor-exit(r1);
        return r11;
    L21:
        r1.j(true);     // Catch: Throwable -> L53
        if (r1 != r9) goto L24;
    L28:
        boolean r6 = r1.f();     // Catch: Throwable -> L53
        if ((r10 instanceof x) == false) goto L31;
        x r7 = (x) r10;     // Catch: Throwable -> L53
    L32:
        if (r7 == null) goto L34;
        r1.b(r7.a);     // Catch: Throwable -> L53
    L34:
        Throwable r8 = r1.e();     // Catch: Throwable -> L53
        if (r6 == true) goto L38;
        r3 = true;
    L38:
        if (Boolean.valueOf(r3).booleanValue() == false) goto L40;
        r2 = r8;
    L40:
        r4.element = r2;     // Catch: Throwable -> L53
        Unit r5 = Unit.a;     // Catch: Throwable -> L53
        monitor-exit(r1);
        Throwable r12 = (Throwable) r2;
        if (r2 == 0) goto L45;
        B0(r0, r2);
    L45:
        s r13 = h0(r9);
        if (r13 == null) goto L52;
        if (W0(r1, r13, r10) == false) goto L52;
        return s1.b;
    L52:
        return g0(r1, r10);
    L31:
        r7 = null;
        goto L32
    L24:
        if (androidx.concurrent.futures.a.a(a, this, r9, r1) == true) goto L28;
        kotlinx.coroutines.internal.d0 r14 = s1.b();     // Catch: Throwable -> L53
        monitor-exit(r1);
        return r14;
    L9:
        r1 = null;
        goto L10
    L5:
        return s1.b();
    }

    private final boolean W0(c r7, s r8, Object r9) {
    L3:
        if (l1.a.d(r8.f, false, false, new b(this, r7, r8, r9), 1, null) != x1.a) goto L4;
        r8 = A0(r8);
        if (r8 != null) goto L3;
        return false;
    L4:
        return true;
    }

    private final Object Y(Object r7) {
    L2:
        Object r0 = p0();
        if ((r0 instanceof f1) == false) goto L13;
        if ((r0 instanceof c) == true) goto L7;
    L9:
        Object r1 = U0(r0, new x(f0(r7), false, 2, null));
        if (r1 == s1.b()) goto L2;
        return r1;
    L7:
        if (((c) r0).g() == false) goto L9;
    L13:
        return s1.a();
    }

    private final boolean Z(Throwable r5) {
        if (t0() == false) goto L5;
        return true;
    L5:
        boolean r0 = r5 instanceof CancellationException;
        r r2 = o0();
        if (r2 != null) goto L8;
    L16:
        return r0;
    L8:
        if (r2 == x1.a) goto L16;
        if (r2.b(r5) == true) goto L17;
        if (r0 == true) goto L18;
        return false;
    L18:
        return true;
    L17:
        return true;
    }

    private final void d0(f1 r4, Object r5) {
        r r0 = o0();
        if (r0 == null) goto L5;
        r0.dispose();
        M0(x1.a);
    L5:
        Throwable r1 = null;
        if ((r5 instanceof x) == false) goto L8;
        x r6 = (x) r5;
    L9:
        if (r6 == null) goto L12;
        r1 = r6.a;
    L12:
        if ((r4 instanceof q1) == true) goto L21;
        w1 r7 = r4.getList();
        if (r7 == null) goto L24;
        C0(r7, r1);
        return;
    L24:
        return;
    L21:
        ((q1) r4).q(r1);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        r0(new CompletionHandlerException("Exception in completion handler " + r4 + " for " + this, th));
        return;
    L8:
        r6 = null;
        goto L9
    }

    private final void e0(c r1, s r2, Object r3) {
        s r4 = A0(r2);
        if (r4 != null) goto L5;
    L7:
        P(g0(r1, r3));
        return;
    L5:
        if (W0(r1, r4, r3) == false) goto L7;
    }

    private final Throwable f0(Object r3) {
        if (r3 != null) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L9;
        Throwable r4 = (Throwable) r3;
        if (r4 == null) goto L12;
        return r4;
    L12:
        return new JobCancellationException(H(this), null, this);
    L9:
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((z1) r3).Q();
    L4:
        r0 = r3 instanceof Throwable;
        goto L5
    }

    private final Object g0(c r6, Object r7) {
        DefaultConstructorMarker r1 = null;
        if ((r7 instanceof x) == false) goto L5;
        x r0 = (x) r7;
    L6:
        if (r0 == null) goto L8;
        Throwable r2 = r0.a;
    L9:
        monitor-enter(r6);
        boolean r3 = r6.f();     // Catch: Throwable -> L32
        List<Throwable> r4 = r6.i(r2);     // Catch: Throwable -> L32
        Throwable r5 = k0(r6, r4);     // Catch: Throwable -> L32
        if (r5 == null) goto L13;
        O(r5, r4);     // Catch: Throwable -> L32
    L13:
        monitor-exit(r6);
        boolean r8 = false;
        if (r5 == null) goto L20;
        if (r5 == r2) goto L20;
        r7 = new x(r5, r8, 2, r1);
    L20:
        if (r5 != null) goto L22;
    L28:
        if (r3 == true) goto L30;
        F0(r5);
    L30:
        G0(r7);
        androidx.concurrent.futures.a.a(a, this, r6, s1.g(r7));
        d0(r6, r7);
        return r7;
    L22:
        if (Z(r5) == false) goto L24;
    L25:
        r8 = true;
    L26:
        if (r8 == false) goto L28;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
        ((x) r7).b();
        goto L28
    L24:
        if (q0(r5) == false) goto L26;
    L32:
        th = move-exception;
        throw th;
    L8:
        r2 = null;
        goto L9
    L5:
        r0 = null;
        goto L6
    }

    private final s h0(f1 r3) {
        if ((r3 instanceof s) == false) goto L5;
        s r0 = (s) r3;
    L6:
        if (r0 != null) goto L11;
        w1 r4 = r3.getList();
        if (r4 != null) goto L13;
        return null;
    L13:
        return A0(r4);
    L11:
        return r0;
    L5:
        r0 = null;
        goto L6
    }

    private final Throwable j0(Object r3) {
        if ((r3 instanceof x) == false) goto L5;
        x r4 = (x) r3;
    L6:
        if (r4 != null) goto L8;
        return null;
    L8:
        return r4.a;
    L5:
        r4 = null;
        goto L6
    }

    private final Throwable k0(c r6, List<? extends Throwable> r7) {
        Object r1 = null;
        if (r7.isEmpty() == true) goto L5;
        Iterator<T> r8 = r7.iterator();
    L11:
        if (r8.hasNext() == false) goto L15;
        Object r0 = r8.next();
        if ((!(((Throwable) r0) instanceof CancellationException)) == false) goto L11;
    L16:
        Throwable r2 = (Throwable) r0;
        if (r2 == null) goto L19;
        return r2;
    L19:
        Throwable r3 = r7.get(0);
        if ((r3 instanceof TimeoutCancellationException) == false) goto L35;
        Iterator<T> r9 = r7.iterator();
    L23:
        if (r9.hasNext() == false) goto L32;
        Object r4 = r9.next();
        Throwable r5 = (Throwable) r4;
        if (r5 != r3) goto L27;
    L29:
        boolean r10 = false;
    L30:
        if (r10 == false) goto L23;
        r1 = r4;
        goto L32
    L27:
        if ((r5 instanceof TimeoutCancellationException) == false) goto L29;
        r10 = true;
    L32:
        Throwable r11 = (Throwable) r1;
        if (r11 == null) goto L35;
        return r11;
    L35:
        return r3;
    L15:
        r0 = null;
        goto L16
    L5:
        if (r6.f() == true) goto L7;
        return null;
    L7:
        return new JobCancellationException(H(this), null, this);
    }

    private final w1 n0(f1 r4) {
        w1 r0 = r4.getList();
        if (r0 == null) goto L5;
        return r0;
    L5:
        if ((r4 instanceof w0) == false) goto L8;
        return new w1();
    L8:
        if ((r4 instanceof q1) == false) goto L11;
        J0((q1) r4);
        return null;
    L11:
        throw new IllegalStateException(("State should have list: " + r4).toString());
    }

    private final boolean u0() {
    L2:
        Object r0 = p0();
        if ((r0 instanceof f1) == false) goto L4;
        if (N0(r0) < 0) goto L2;
        return true;
    L4:
        return false;
    }

    private final Object v0(kotlin.coroutines.c<? super Unit> r4) {
        m r0 = new m(kotlin.coroutines.intrinsics.a.c(r4), 1);
        r0.B();
        o.a(r0, j(new b2(r0)));
        Object r1 = r0.v();
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L6;
        kotlin.coroutines.jvm.internal.e.c(r4);
    L6:
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L9;
        return r1;
    L9:
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object w0(Object r7) {
        Throwable r0 = null;
        Object[] r1 = 0;
        Throwable r2 = null;
    L3:
        Object r3 = p0();
        if ((r3 instanceof c) == true) goto L5;
        if ((r3 instanceof f1) == false) goto L47;
        if (r2 != null) goto L33;
        r2 = f0(r7);
    L33:
        f1 r4 = (f1) r3;
        if (r4.a() == true) goto L36;
        Object r5 = U0(r3, new x(r2, false, 2, r1 == true ? 1 : 0));
        if (r5 == s1.a()) goto L45;
        if (r5 == s1.b()) goto L3;
        return r5;
    L45:
        throw new IllegalStateException(("Cannot happen in " + r3).toString());
    L36:
        if (T0(r4, r2) == false) goto L3;
        return s1.a();
    L47:
        return s1.f();
    L5:
        monitor-enter(r3);
    L26:
        th = move-exception;
        throw th;
    L7:
        if (((c) r3).h() == false) goto L11;
        kotlinx.coroutines.internal.d0 r8 = s1.f();     // Catch: Throwable -> L26
        monitor-exit(r3);
        return r8;
    L11:
        boolean r6 = ((c) r3).f();     // Catch: Throwable -> L26
        if (r7 != null) goto L14;
        if (r6 == false) goto L14;
    L17:
        Throwable r9 = ((c) r3).e();     // Catch: Throwable -> L26
        if ((!r6) == false) goto L21;
        r0 = r9;
    L21:
        monitor-exit(r3);
        if (r0 == null) goto L25;
        B0(((c) r3).getList(), r0);
    L25:
        return s1.a();
    L14:
        if (r2 != null) goto L16;
        r2 = f0(r7);     // Catch: Throwable -> L26
    L16:
        ((c) r3).b(r2);     // Catch: Throwable -> L26
        goto L17
    }

    private final q1 y0(Function1<? super Throwable, Unit> r2, boolean r3) {
        q1 r0 = null;
        if (r3 == false) goto L10;
        if ((r2 instanceof m1) == false) goto L7;
        r0 = (m1) r2;
    L7:
        if (r0 != null) goto L15;
        r0 = new j1(r2);
    L15:
        r0.s(this);
        return r0;
    L10:
        if ((r2 instanceof q1) == false) goto L12;
        r0 = (q1) r2;
    L12:
        if (r0 != null) goto L15;
        r0 = new k1(r2);
        goto L15
    }

    @Override // kotlinx.coroutines.l1
    @NotNull
    public final t0 C(boolean r7, boolean r8, @NotNull Function1<? super Throwable, Unit> r9) {
        q1 r0 = y0(r9, r7);
    L3:
        Object r1 = p0();
        if ((r1 instanceof w0) == true) goto L5;
        Throwable r3 = null;
        if ((r1 instanceof f1) == false) goto L48;
        w1 r2 = ((f1) r1).getList();
        if (r2 == null) goto L15;
        t0 r4 = x1.a;
        if (r7 == false) goto L41;
        if ((r1 instanceof c) == false) goto L41;
        monitor-enter(r1);
        r3 = ((c) r1).e();     // Catch: Throwable -> L38
        if (r3 == null) goto L28;
        if ((r9 instanceof s) == false) goto L35;
        if (((c) r1).g() == false) goto L28;
    L35:
        Unit r5 = Unit.a;     // Catch: Throwable -> L38
        monitor-exit(r1);
    L28:
        if (N(r1, r2, r0) == false) goto L29;
        if (r3 == null) goto L32;
        r4 = r0;
        goto L35
    L32:
        monitor-exit(r1);
        return r0;
    L29:
        monitor-exit(r1);
    L38:
        th = move-exception;
        throw th;
    L41:
        if (r3 != null) goto L42;
        if (N(r1, r2, r0) == false) goto L3;
        return r0;
    L42:
        if (r8 == false) goto L44;
        r9.invoke(r3);
    L44:
        return r4;
    L15:
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
        J0((q1) r1);
        goto L3
    L48:
        if (r8 == false) goto L57;
        if ((r1 instanceof x) == false) goto L52;
        x r6 = (x) r1;
    L53:
        if (r6 == null) goto L55;
        r3 = r6.a;
    L55:
        r9.invoke(r3);
        goto L57
    L52:
        r6 = null;
    L57:
        return x1.a;
    L5:
        w0 r10 = (w0) r1;
        if (r10.a() == true) goto L8;
        I0(r10);
        goto L3
    L8:
        if (androidx.concurrent.futures.a.a(a, this, r1, r0) == false) goto L3;
        return r0;
    }

    protected void F0(@Nullable Throwable r1) {
    }

    protected void G0(@Nullable Object r1) {
    }

    protected void H0() {
    }

    @Override // kotlinx.coroutines.l1
    @NotNull
    public final CancellationException K() {
        Object r0 = p0();
        if ((r0 instanceof c) == false) goto L12;
        Throwable r1 = ((c) r0).e();
        if (r1 == null) goto L10;
        CancellationException r2 = P0(r1, i0.a(this) + " is cancelling");
        if (r2 == null) goto L10;
        return r2;
    L10:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    L12:
        if ((r0 instanceof f1) == true) goto L19;
        if ((r0 instanceof x) == false) goto L17;
        return Q0(this, ((x) r0).a, null, 1, null);
    L17:
        return new JobCancellationException(i0.a(this) + " has completed normally", null, this);
    L19:
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public final void L0(@NotNull q1 r4) {
    L2:
        Object r0 = p0();
        if ((r0 instanceof q1) == false) goto L10;
        if (r0 != r4) goto L5;
        if (androidx.concurrent.futures.a.a(a, this, r0, s1.c()) == false) goto L2;
        return;
    L5:
        return;
    L10:
        if ((r0 instanceof f1) == true) goto L12;
        return;
    L12:
        if (((f1) r0).getList() == null) goto L20;
        r4.m();
        return;
    }

    public final void M0(@Nullable r r2) {
        b.set(this, r2);
    }

    protected void P(@Nullable Object r1) {
    }

    @NotNull
    protected final CancellationException P0(@NotNull Throwable r2, @Nullable String r3) {
        if ((r2 instanceof CancellationException) == false) goto L5;
        CancellationException r0 = (CancellationException) r2;
    L6:
        if (r0 == null) goto L8;
    L11:
        return r0;
    L8:
        if (r3 != null) goto L10;
        r3 = H(this);
    L10:
        r0 = new JobCancellationException(r3, r2, this);
        goto L11
    L5:
        r0 = null;
        goto L6
    }

    @Override // kotlinx.coroutines.z1
    @NotNull
    public CancellationException Q() {
        Object r0 = p0();
        CancellationException r2 = null;
        if ((r0 instanceof c) == false) goto L6;
        Throwable r1 = ((c) r0).e();
    L12:
        if ((r1 instanceof CancellationException) == false) goto L14;
        r2 = (CancellationException) r1;
    L14:
        if (r2 == null) goto L16;
        return r2;
    L16:
        return new JobCancellationException("Parent job is " + O0(r0), r1, this);
    L6:
        if ((r0 instanceof x) == false) goto L9;
        r1 = ((x) r0).a;
        goto L12
    L9:
        if ((r0 instanceof f1) == true) goto L18;
        r1 = null;
        goto L12
    L18:
        throw new IllegalStateException(("Cannot be cancelling child in this state: " + r0).toString());
    }

    @Override // kotlinx.coroutines.l1
    public final boolean R() {
        return !(p0() instanceof f1);
    }

    @InternalCoroutinesApi
    @NotNull
    public final String R0() {
        return z0() + '{' + O0(p0()) + '}';
    }

    @Nullable
    protected final Object S(@NotNull kotlin.coroutines.c<Object> r3) {
    L2:
        Object r0 = p0();
        if ((r0 instanceof f1) == false) goto L5;
        if (N0(r0) < 0) goto L2;
        return T(r3);
    L5:
        if ((r0 instanceof x) == true) goto L9;
        return s1.h(r0);
    L9:
        throw ((x) r0).a;
    }

    public final boolean U(@Nullable Throwable r1) {
        return W(r1);
    }

    @Override // kotlinx.coroutines.l1
    @Nullable
    public final Object V(@NotNull kotlin.coroutines.c<? super Unit> r2) {
        if (u0() == true) goto L6;
        o1.f(r2.getContext());
        return Unit.a;
    L6:
        Object r3 = v0(r2);
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        return r3;
    L10:
        return Unit.a;
    }

    public final boolean W(@Nullable Object r4) {
        Object r0 = s1.a();
        if (m0() == false) goto L8;
        r0 = Y(r4);
        if (r0 != s1.b) goto L8;
        return true;
    L8:
        if (r0 != s1.a()) goto L11;
        r0 = w0(r4);
    L11:
        if (r0 != s1.a()) goto L14;
        return true;
    L14:
        if (r0 != s1.b) goto L17;
        return true;
    L17:
        if (r0 != s1.f()) goto L19;
        return false;
    L19:
        P(r0);
        return true;
    }

    public void X(@NotNull Throwable r1) {
        W(r1);
    }

    @Override // kotlinx.coroutines.l1
    public boolean a() {
        Object r0 = p0();
        if ((r0 instanceof f1) == true) goto L5;
    L7:
        return false;
    L5:
        if (((f1) r0).a() == false) goto L7;
        return true;
    }

    @Override // kotlinx.coroutines.l1, kotlinx.coroutines.channels.ReceiveChannel
    public void b(@Nullable CancellationException r3) {
        if (r3 != null) goto L4;
        r3 = new JobCancellationException(H(this), null, this);
    L4:
        X(r3);
    }

    @NotNull
    protected String b0() {
        return "Job was cancelled";
    }

    public boolean c0(@NotNull Throwable r3) {
        if ((r3 instanceof CancellationException) == false) goto L6;
        return true;
    L6:
        if (W(r3) == true) goto L8;
    L10:
        return false;
    L8:
        if (l0() == false) goto L10;
        return true;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r1, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> r2) {
        return (R) l1.a.b(this, r1, r2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    @Nullable
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.a<E> r1) {
        return (E) l1.a.c(this, r1);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.a<?> getKey() {
        return l1.d8;
    }

    @Override // kotlinx.coroutines.l1
    @Nullable
    public l1 getParent() {
        r r0 = o0();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getParent();
    }

    @Override // kotlinx.coroutines.t
    public final void h(@NotNull z1 r1) {
        W(r1);
    }

    @Nullable
    public final Object i0() {
        Object r0 = p0();
        if ((!(r0 instanceof f1)) == false) goto L11;
        if ((r0 instanceof x) == true) goto L9;
        return s1.h(r0);
    L9:
        throw ((x) r0).a;
    L11:
        throw new IllegalStateException("This job has not completed yet".toString());
    }

    @Override // kotlinx.coroutines.l1
    public final boolean isCancelled() {
        Object r0 = p0();
        if ((r0 instanceof x) == false) goto L5;
    L10:
        return true;
    L5:
        if ((r0 instanceof c) == true) goto L7;
    L9:
        return false;
    L7:
        if (((c) r0).f() == false) goto L9;
        goto L9
    }

    @Override // kotlinx.coroutines.l1
    @NotNull
    public final t0 j(@NotNull Function1<? super Throwable, Unit> r3) {
        return C(false, true, r3);
    }

    public boolean l0() {
        return true;
    }

    public boolean m0() {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.a<?> r1) {
        return l1.a.e(this, r1);
    }

    @Nullable
    public final r o0() {
        return (r) b.get(this);
    }

    @Nullable
    public final Object p0() {
        AtomicReferenceFieldUpdater r0 = a;
    L3:
        Object r1 = r0.get(this);
        if ((r1 instanceof kotlinx.coroutines.internal.w) == false) goto L5;
        ((kotlinx.coroutines.internal.w) r1).a(this);
        goto L3
    L5:
        return r1;
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext r1) {
        return l1.a.f(this, r1);
    }

    protected boolean q0(@NotNull Throwable r1) {
        return false;
    }

    public void r0(@NotNull Throwable r1) {
        throw r1;
    }

    protected final void s0(@Nullable l1 r2) {
        if (r2 != null) goto L5;
        M0(x1.a);
        return;
    L5:
        r2.start();
        r r3 = r2.w(this);
        M0(r3);
        if (R() == false) goto L9;
        r3.dispose();
        M0(x1.a);
        return;
    }

    @Override // kotlinx.coroutines.l1
    public final boolean start() {
    L2:
        int r0 = N0(p0());
        if (r0 == 0) goto L8;
        if (r0 != 1) goto L2;
        return true;
    L8:
        return false;
    }

    protected boolean t0() {
        return false;
    }

    @NotNull
    public String toString() {
        return R0() + '@' + i0.b(this);
    }

    @Override // kotlinx.coroutines.l1
    @NotNull
    public final r w(@NotNull t r7) {
        t0 r8 = l1.a.d(this, true, false, new s(r7), 2, null);
        Intrinsics.f(r8, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (r) r8;
    }

    @Nullable
    public final Object x0(@Nullable Object r4) {
    L2:
        Object r0 = U0(p0(), r4);
        if (r0 == s1.a()) goto L8;
        if (r0 == s1.b()) goto L2;
        return r0;
    L8:
        throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + r4, j0(r4));
    }

    @NotNull
    public String z0() {
        return i0.a(this);
    }
}
