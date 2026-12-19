package kotlinx.coroutines.selects;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@PublishedApi
@SourceDebugExtension
public class SelectImplementation<R> extends kotlinx.coroutines.j implements b<R>, l<R> {

    @NotNull
    private static final AtomicReferenceFieldUpdater g = null;

    @NotNull
    private final CoroutineContext a;

    @Nullable
    private List<SelectImplementation<R>.a> b;

    @Nullable
    private Object c;
    private int d;

    @Nullable
    private Object f;

    @Volatile
    @Nullable
    private volatile Object state;

    @SourceDebugExtension
    public final class a {

        @JvmField
        @NotNull
        public final Object a;

        @NotNull
        private final kotlin.jvm.functions.n<Object, k<?>, Object, Unit> b;

        @NotNull
        private final kotlin.jvm.functions.n<Object, Object, Object, Object> c;

        @Nullable
        private final Object d;

        @NotNull
        private final Object e;

        @JvmField
        @Nullable
        public final kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> f;

        @JvmField
        @Nullable
        public Object g;

        @JvmField
        public int h;
        final /* synthetic */ SelectImplementation<R> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull SelectImplementation r1, @NotNull Object r2, @NotNull kotlin.jvm.functions.n<Object, ? super k<?>, Object, Unit> r3, @Nullable kotlin.jvm.functions.n<Object, Object, Object, ? extends Object> r4, @NotNull Object r5, @Nullable Object r6, kotlin.jvm.functions.n<? super k<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> r7) {
            this.i = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
            this.f = r7;
            this.h = -1;
        }

        @Nullable
        public final Function1<Throwable, Unit> a(@NotNull k<?> r3, @Nullable Object r4) {
            kotlin.jvm.functions.n<k<?>, Object, Object, Function1<Throwable, Unit>> r0 = this.f;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.invoke(r3, this.d, r4);
        }

        public final void b() {
            Object r0 = this.g;
            SelectImplementation<R> r1 = this.i;
            t0 r3 = null;
            if ((r0 instanceof a0) == false) goto L6;
            ((a0) r0).o(this.h, null, r1.getContext());
            return;
        L6:
            if ((r0 instanceof t0) == false) goto L8;
            r3 = (t0) r0;
        L8:
            if (r3 == null) goto L12;
            r3.dispose();
            return;
        }

        @Nullable
        public final Object c(@Nullable Object r4, @NotNull kotlin.coroutines.c<? super R> r5) {
            Object r0 = this.e;
            if (this.d != SelectKt.i()) goto L6;
            Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function1) r0).invoke(r5);
        L6:
            Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function2) r0).invoke(r4, r5);
        }

        @Nullable
        public final Object d(@Nullable Object r4) {
            return this.c.invoke(this.a, this.d, r4);
        }

        public final boolean e(@NotNull SelectImplementation<R> r4) {
            this.b.invoke(this.a, r4, this.d);
            if (SelectImplementation.i(r4) != SelectKt.d()) goto L5;
            return true;
        L5:
            return false;
        }
    }

    static {
        g = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state");
    }

    public SelectImplementation(@NotNull CoroutineContext r2) {
        this.a = r2;
        this.state = SelectKt.g();
        this.b = new ArrayList(2);
        this.d = -1;
        this.f = SelectKt.d();
    }

    private final Object A(kotlin.coroutines.c<? super Unit> r6) {
        kotlinx.coroutines.m r0 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r6), 1);
        r0.B();
        AtomicReferenceFieldUpdater r1 = j();
    L3:
        Object r2 = r1.get(this);
        if (r2 == SelectKt.g()) goto L6;
        if ((r2 instanceof List) == false) goto L17;
        if (androidx.concurrent.futures.a.a(j(), this, r2, SelectKt.g()) == false) goto L3;
        List r3 = (List) r2;
        Iterator r4 = ((Iterable) r2).iterator();
    L14:
        if (r4.hasNext() == false) goto L3;
        l(this, r4.next());
        goto L14
    L17:
        if ((r2 instanceof a) == false) goto L28;
        r0.o(Unit.a, ((a) r2).a(this, i(this)));
    L19:
        Object r5 = r0.v();
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L23;
        kotlin.coroutines.jvm.internal.e.c(r6);
    L23:
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L26;
        return r5;
    L26:
        return Unit.a;
    L28:
        throw new IllegalStateException(("unexpected state: " + r2).toString());
    L6:
        if (androidx.concurrent.futures.a.a(j(), this, r2, r0) == false) goto L3;
        r0.y(this);
        goto L19
    }

    public static final /* synthetic */ Object h(SelectImplementation r0, kotlin.coroutines.c r1) {
        return r0.r(r1);
    }

    public static final /* synthetic */ Object i(SelectImplementation r0) {
        return r0.f;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater j() {
        return g;
    }

    public static final /* synthetic */ Object k(SelectImplementation r0, a r1, Object r2, kotlin.coroutines.c r3) {
        return r0.u(r1, r2, r3);
    }

    public static final /* synthetic */ void l(SelectImplementation r0, Object r1) {
        r0.x(r1);
    }

    private final void m(Object r5) {
        List<SelectImplementation<R>.a> r0 = this.b;
        Intrinsics.e(r0);
        boolean r2 = false;
        if ((r0 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L6;
        if (((a) r1.next()).a != r5) goto L13;
        boolean r3 = true;
    L14:
        if (r3 == false) goto L9;
    L15:
        if (r2 == false) goto L18;
        return;
    L18:
        throw new IllegalStateException(("Cannot use select clauses on the same object: " + r5).toString());
    L13:
        r3 = false;
    L6:
        r2 = true;
        goto L15
    L5:
        if (r0.isEmpty() == false) goto L7;
        goto L6
    }

    private final void n(SelectImplementation<R>.a r3) {
        List<SelectImplementation<R>.a> r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<T> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L11;
        SelectImplementation<R>.a r2 = (a) r1.next();
        if (r2 == r3) goto L7;
        r2.b();
        goto L7
    L11:
        g.set(this, SelectKt.f());
        this.f = SelectKt.d();
        this.b = null;
    }

    private final Object o(kotlin.coroutines.c<? super R> r3) {
        Object r0 = g.get(this);
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        SelectImplementation<R>.a r1 = (a) r0;
        Object r2 = this.f;
        n(r1);
        return r1.c(r1.d(r2), r3);
    }

    @PublishedApi
    static /* synthetic */ <R> Object q(SelectImplementation<R> r1, kotlin.coroutines.c<? super R> r2) {
        if (r1.t() == false) goto L7;
        return r1.o(r2);
    L7:
        return r1.r(r2);
    }

    private final Object r(kotlin.coroutines.c<? super R> r6) {
        if ((r6 instanceof SelectImplementation$doSelectSuspend$1) == false) goto L7;
        SelectImplementation$doSelectSuspend$1 r0 = (SelectImplementation$doSelectSuspend$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L16;
        if (r3 == 1) goto L15;
        if (r3 != 2) goto L14;
        kotlin.n.b(r7);
    L23:
        return r7;
    L14:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L15:
        SelectImplementation r4 = (SelectImplementation) r0.L$0;
        kotlin.n.b(r7);
        SelectImplementation r5 = r4;
    L20:
        r0.L$0 = null;
        r0.label = 2;
        r7 = r5.o(r0);
        if (r7 != r2) goto L23;
        return r2;
    L16:
        kotlin.n.b(r7);
        r0.L$0 = this;
        r0.label = 1;
        if (A(r0) != r2) goto L19;
        return r2;
    L19:
        r5 = this;
    L7:
        r0 = new SelectImplementation$doSelectSuspend$1(this, r6);
        goto L8
    }

    private final SelectImplementation<R>.a s(Object r5) {
        List<SelectImplementation<R>.a> r0 = this.b;
        Object r1 = null;
        if (r0 != null) goto L5;
        return null;
    L5:
        Iterator<T> r2 = r0.iterator();
    L7:
        if (r2.hasNext() == false) goto L14;
        Object r3 = r2.next();
        if (((a) r3).a != r5) goto L11;
        boolean r4 = true;
    L12:
        if (r4 == false) goto L7;
        r1 = r3;
        goto L14
    L11:
        r4 = false;
    L14:
        SelectImplementation<R>.a r6 = (a) r1;
        if (r6 == null) goto L18;
        return r6;
    L18:
        throw new IllegalStateException(("Clause with object " + r5 + " is not found").toString());
    }

    private final boolean t() {
        return g.get(this) instanceof a;
    }

    private final Object u(SelectImplementation<R>.a r5, Object r6, kotlin.coroutines.c<? super R> r7) {
        if ((r7 instanceof SelectImplementation$processResultAndInvokeBlockRecoveringException$1) == false) goto L7;
        SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = (SelectImplementation$processResultAndInvokeBlockRecoveringException$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L17;
        if (r3 != 1) goto L16;
        kotlin.n.b(r8);     // Catch: Throwable -> L13
    L23:
        return r8;
    L16:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L17:
        kotlin.n.b(r8);
        Object r9 = r5.d(r6);     // Catch: Throwable -> L13
        r0.label = 1;     // Catch: Throwable -> L13
        r8 = r5.c(r9, r0);     // Catch: Throwable -> L13
        if (r8 != r2) goto L23;
        return r2;
    L13:
        th = move-exception;
        throw th;
    L7:
        r0 = new SelectImplementation$processResultAndInvokeBlockRecoveringException$1(this, r7);
        goto L8
    }

    public static /* synthetic */ void w(SelectImplementation r0, a r1, boolean r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L6;
        r2 = false;
    L6:
        r0.v(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
    }

    private final void x(Object r2) {
        SelectImplementation<R>.a r3 = s(r2);
        Intrinsics.e(r3);
        r3.g = null;
        r3.h = -1;
        v(r3, true);
    }

    private final int z(Object r6, Object r7) {
    L2:
        AtomicReferenceFieldUpdater r0 = g;
        Object r1 = r0.get(this);
        if ((r1 instanceof kotlinx.coroutines.l) == true) goto L4;
        if (Intrinsics.c(r1, SelectKt.f()) == false) goto L18;
        boolean r2 = true;
    L19:
        if (r2 == true) goto L20;
        if (Intrinsics.c(r1, SelectKt.e()) == true) goto L24;
        if (Intrinsics.c(r1, SelectKt.g()) == true) goto L28;
        if ((r1 instanceof List) == false) goto L36;
        if (androidx.concurrent.futures.a.a(r0, this, r1, r.B0((Collection) r1, r6)) == false) goto L2;
        return 1;
    L36:
        throw new IllegalStateException(("Unexpected state: " + r1).toString());
    L28:
        if (androidx.concurrent.futures.a.a(r0, this, r1, r.e(r6)) == false) goto L2;
        return 1;
    L24:
        return 2;
    L20:
        return 3;
    L18:
        r2 = r1 instanceof a;
        goto L19
    L4:
        SelectImplementation<R>.a r3 = s(r6);
        if (r3 == null) goto L2;
        Function1<Throwable, Unit> r4 = r3.a(this, r7);
        if (androidx.concurrent.futures.a.a(r0, this, r1, r3) == false) goto L2;
        this.f = r7;
        if (SelectKt.h((kotlinx.coroutines.l) r1, r4) == false) goto L13;
        return 0;
    L13:
        this.f = null;
        return 2;
    }

    @Override // kotlinx.coroutines.selects.b
    public void a(@NotNull d r10, @NotNull Function1<? super kotlin.coroutines.c<? super R>, ? extends Object> r11) {
        w(this, new a(this, r10.d(), r10.c(), r10.b(), SelectKt.i(), r11, r10.a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.m2
    public void b(@NotNull a0<?> r1, int r2) {
        this.c = r1;
        this.d = r2;
    }

    @Override // kotlinx.coroutines.selects.k
    public void c(@Nullable Object r1) {
        this.f = r1;
    }

    @Override // kotlinx.coroutines.selects.k
    public void d(@NotNull t0 r1) {
        this.c = r1;
    }

    @Override // kotlinx.coroutines.selects.k
    public boolean e(@NotNull Object r1, @Nullable Object r2) {
        if (z(r1, r2) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // kotlinx.coroutines.selects.b
    public <Q> void f(@NotNull f<? extends Q> r10, @NotNull Function2<? super Q, ? super kotlin.coroutines.c<? super R>, ? extends Object> r11) {
        w(this, new a(this, r10.d(), r10.c(), r10.b(), null, r11, r10.a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.k
    public void g(@Nullable Throwable r3) {
        AtomicReferenceFieldUpdater r4 = g;
    L3:
        Object r0 = r4.get(this);
        if (r0 == SelectKt.f()) goto L5;
        if (androidx.concurrent.futures.a.a(r4, this, r0, SelectKt.e()) == false) goto L3;
        List<SelectImplementation<R>.a> r5 = this.b;
        if (r5 != null) goto L11;
        return;
    L11:
        Iterator<T> r6 = r5.iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        ((a) r6.next()).b();
        goto L13
    L15:
        this.f = SelectKt.d();
        this.b = null;
        return;
    }

    @Override // kotlinx.coroutines.selects.k
    @NotNull
    public CoroutineContext getContext() {
        return this.a;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable r1) {
        g(r1);
        return Unit.a;
    }

    @PublishedApi
    @Nullable
    public Object p(@NotNull kotlin.coroutines.c<? super R> r1) {
        return q(this, r1);
    }

    @JvmName
    public final void v(@NotNull SelectImplementation<R>.a r3, boolean r4) {
        AtomicReferenceFieldUpdater r0 = g;
        if ((r0.get(this) instanceof a) == false) goto L5;
        return;
    L5:
        if (r4 == true) goto L8;
        m(r3.a);
    L8:
        if (r3.e(this) == false) goto L12;
        if (r4 == true) goto L11;
        List<SelectImplementation<R>.a> r5 = this.b;
        Intrinsics.e(r5);
        r5.add(r3);
    L11:
        r3.g = this.c;
        r3.h = this.d;
        this.c = null;
        this.d = -1;
        return;
    L12:
        r0.set(this, r3);
    }

    @NotNull
    public final TrySelectDetailedResult y(@NotNull Object r1, @Nullable Object r2) {
        return SelectKt.b(z(r1, r2));
    }
}
