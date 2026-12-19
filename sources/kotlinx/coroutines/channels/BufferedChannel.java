package kotlinx.coroutines.channels;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.JvmField;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.UndeliveredElementException;
import kotlinx.coroutines.internal.a0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.internal.c0;
import kotlinx.coroutines.internal.d0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.selects.SelectImplementation;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class BufferedChannel<E> implements d<E> {

    @NotNull
    private static final AtomicLongFieldUpdater d = null;

    @NotNull
    private static final AtomicLongFieldUpdater f = null;

    @NotNull
    private static final AtomicLongFieldUpdater g = null;

    @NotNull
    private static final AtomicLongFieldUpdater h = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater i = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater j = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater k = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater l = null;

    @NotNull
    private static final AtomicReferenceFieldUpdater m = null;

    @Volatile
    @Nullable
    private volatile Object _closeCause;
    private final int a;

    @JvmField
    @Nullable
    public final Function1<E, Unit> b;

    @Volatile
    private volatile long bufferEnd;

    @Volatile
    @Nullable
    private volatile Object bufferEndSegment;

    @Nullable
    private final kotlin.jvm.functions.n<kotlinx.coroutines.selects.k<?>, Object, Object, Function1<Throwable, Unit>> c;

    @Volatile
    @Nullable
    private volatile Object closeHandler;

    @Volatile
    private volatile long completedExpandBuffersAndPauseFlag;

    @Volatile
    @Nullable
    private volatile Object receiveSegment;

    @Volatile
    private volatile long receivers;

    @Volatile
    @Nullable
    private volatile Object sendSegment;

    @Volatile
    private volatile long sendersAndCloseStatus;

    @SourceDebugExtension
    private final class a implements ChannelIterator<E>, m2 {

        @Nullable
        private Object a;

        @Nullable
        private kotlinx.coroutines.m<? super Boolean> b;
        final /* synthetic */ BufferedChannel<E> c;

        public a(BufferedChannel r1) {
            this.c = r1;
            this.a = BufferedChannelKt.m();
        }

        public static final /* synthetic */ void c(a r0) {
            r0.h();
        }

        public static final /* synthetic */ void d(a r0, kotlinx.coroutines.m r1) {
            r0.b = r1;
        }

        public static final /* synthetic */ void e(a r0, Object r1) {
            r0.a = r1;
        }

        private final Object f(i<E> r11, int r12, long r13, kotlin.coroutines.c<? super Boolean> r15) {
            BufferedChannel<E> r6 = this.c;
            kotlinx.coroutines.m r7 = kotlinx.coroutines.o.b(kotlin.coroutines.intrinsics.a.c(r15));
            d(this, r7);     // Catch: Throwable -> L45
            Object r0 = BufferedChannel.B(r6, r11, r12, r13, this);     // Catch: Throwable -> L45
            if (r0 != BufferedChannelKt.r()) goto L6;
            BufferedChannel.n(r6, this, r11, r12);     // Catch: Throwable -> L45
        L41:
            Object r14 = r7.v();
            if (r14 != kotlin.coroutines.intrinsics.a.d()) goto L44;
            kotlin.coroutines.jvm.internal.e.c(r15);
        L44:
            return r14;
        L6:
            Function1<Throwable, Unit> r9 = null;
            if (r0 == BufferedChannelKt.h()) goto L9;
            r11.b();     // Catch: Throwable -> L45
            e(this, r0);     // Catch: Throwable -> L45
            d(this, null);     // Catch: Throwable -> L45
            Boolean r16 = kotlin.coroutines.jvm.internal.a.a(true);     // Catch: Throwable -> L45
            Function1<E, Unit> r17 = r6.b;     // Catch: Throwable -> L45
            if (r17 != null) goto L39;
        L34:
            r7.o(r16, r9);     // Catch: Throwable -> L45
            goto L41
        L39:
            r9 = OnUndeliveredElementKt.a(r17, r0, r7.getContext());     // Catch: Throwable -> L45
            goto L34
        L9:
            if (r13 >= r6.X()) goto L11;
            r11.b();     // Catch: Throwable -> L45
        L11:
            i r18 = (i) BufferedChannel.e().get(r6);     // Catch: Throwable -> L45
        L13:
            if (r6.e0() == true) goto L14;
            long r19 = BufferedChannel.f().getAndIncrement(r6);     // Catch: Throwable -> L45
            int r110 = BufferedChannelKt.b;     // Catch: Throwable -> L45
            long r1 = r19 / ((long) r110);     // Catch: Throwable -> L45
            int r111 = (int) (r19 % ((long) r110));     // Catch: Throwable -> L45
            if (r18.c == r1) goto L21;
            i r2 = BufferedChannel.a(r6, r1, r18);     // Catch: Throwable -> L45
            if (r2 == null) goto L13;
            r18 = r2;
        L21:
            Object r3 = BufferedChannel.B(r6, r18, r111, r19, this);     // Catch: Throwable -> L45
            if (r3 == BufferedChannelKt.r()) goto L23;
            if (r3 != BufferedChannelKt.h()) goto L30;
            if (r19 >= r6.X()) goto L13;
            r18.b();     // Catch: Throwable -> L45
            goto L13
        L30:
            if (r3 == BufferedChannelKt.s()) goto L36;
            r18.b();     // Catch: Throwable -> L45
            e(this, r3);     // Catch: Throwable -> L45
            d(this, null);     // Catch: Throwable -> L45
            r16 = kotlin.coroutines.jvm.internal.a.a(true);     // Catch: Throwable -> L45
            Function1<E, Unit> r112 = r6.b;     // Catch: Throwable -> L45
            if (r112 == null) goto L34;
            r9 = OnUndeliveredElementKt.a(r112, r3, r7.getContext());     // Catch: Throwable -> L45
            goto L34
        L36:
            throw new IllegalStateException("unexpected".toString());     // Catch: Throwable -> L45
        L23:
            BufferedChannel.n(r6, this, r18, r111);     // Catch: Throwable -> L45
            goto L41
        L14:
            c(this);     // Catch: Throwable -> L45
        L45:
            th = move-exception;
            r7.L();
            throw th;
        }

        private final boolean g() {
            this.a = BufferedChannelKt.z();
            Throwable r0 = this.c.T();
            if (r0 != null) goto L7;
            return false;
        L7:
            throw c0.a(r0);
        }

        private final void h() {
            kotlinx.coroutines.m<? super Boolean> r0 = this.b;
            Intrinsics.e(r0);
            this.b = null;
            this.a = BufferedChannelKt.z();
            Throwable r1 = this.c.T();
            if (r1 != null) goto L6;
            Result.a r2 = Result.Companion;
            Object r3 = Boolean.FALSE;
        L5:
            r0.resumeWith(Result.m826constructorimpl(r3));
            return;
        L6:
            Result.a r4 = Result.Companion;
            r3 = kotlin.n.a(r1);
            goto L5
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        @Nullable
        public Object a(@NotNull kotlin.coroutines.c<? super Boolean> r14) {
            BufferedChannel<E> r6 = this.c;
            i<E> r0 = (i) BufferedChannel.e().get(r6);
        L4:
            if (r6.e0() == true) goto L5;
            long r10 = BufferedChannel.f().getAndIncrement(r6);
            int r1 = BufferedChannelKt.b;
            long r2 = r10 / ((long) r1);
            int r9 = (int) (r10 % ((long) r1));
            if (r0.c == r2) goto L13;
            i<E> r3 = BufferedChannel.a(r6, r2, r0);
            if (r3 == null) goto L4;
            i<E> r8 = r3;
        L14:
            Object r4 = BufferedChannel.B(r6, r8, r9, r10, null);
            if (r4 == BufferedChannelKt.r()) goto L29;
            if (r4 != BufferedChannelKt.h()) goto L23;
            if (r10 >= r6.X()) goto L21;
            r8.b();
        L21:
            r0 = r8;
            goto L4
        L23:
            if (r4 == BufferedChannelKt.s()) goto L25;
            r8.b();
            this.a = r4;
            boolean r15 = true;
        L27:
            return kotlin.coroutines.jvm.internal.a.a(r15);
        L25:
            return f(r8, r9, r10, r14);
        L29:
            throw new IllegalStateException("unreachable".toString());
        L13:
            r8 = r0;
            goto L14
        L5:
            r15 = g();
            goto L27
        }

        @Override // kotlinx.coroutines.m2
        public void b(@NotNull a0<?> r2, int r3) {
            kotlinx.coroutines.m<? super Boolean> r0 = this.b;
            if (r0 == null) goto L6;
            r0.b(r2, r3);
            return;
        }

        public final boolean i(E r5) {
            kotlinx.coroutines.m<? super Boolean> r0 = this.b;
            Intrinsics.e(r0);
            Function1<Throwable, Unit> r1 = null;
            this.b = null;
            this.a = r5;
            Boolean r2 = Boolean.TRUE;
            Function1<E, Unit> r3 = this.c.b;
            if (r3 == null) goto L6;
            r1 = OnUndeliveredElementKt.a(r3, r5, r0.getContext());
        L6:
            return BufferedChannelKt.u(r0, r2, r1);
        }

        public final void j() {
            kotlinx.coroutines.m<? super Boolean> r0 = this.b;
            Intrinsics.e(r0);
            this.b = null;
            this.a = BufferedChannelKt.z();
            Throwable r1 = this.c.T();
            if (r1 != null) goto L6;
            Result.a r2 = Result.Companion;
            Object r3 = Boolean.FALSE;
        L5:
            r0.resumeWith(Result.m826constructorimpl(r3));
            return;
        L6:
            Result.a r4 = Result.Companion;
            r3 = kotlin.n.a(r1);
            goto L5
        }

        @Override // kotlinx.coroutines.channels.ChannelIterator
        public E next() {
            E r0 = (E) this.a;
            if (r0 == BufferedChannelKt.m()) goto L5;
            boolean r1 = true;
        L6:
            if (r1 == false) goto L13;
            this.a = BufferedChannelKt.m();
            if (r0 == BufferedChannelKt.z()) goto L11;
            return r0;
        L11:
            throw c0.a(BufferedChannel.d(this.c));
        L13:
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        L5:
            r1 = false;
            goto L6
        }
    }

    private static final class b implements m2 {

        @NotNull
        private final kotlinx.coroutines.l<Boolean> a;
        private final /* synthetic */ kotlinx.coroutines.m<Boolean> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(@NotNull kotlinx.coroutines.l<? super Boolean> r2) {
            this.a = r2;
            Intrinsics.f(r2, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlin.Boolean>");
            this.b = (kotlinx.coroutines.m) r2;
        }

        @NotNull
        public final kotlinx.coroutines.l<Boolean> a() {
            return this.a;
        }

        @Override // kotlinx.coroutines.m2
        public void b(@NotNull a0<?> r2, int r3) {
            this.b.b(r2, r3);
        }
    }

    static {
        d = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "sendersAndCloseStatus");
        f = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "receivers");
        g = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "bufferEnd");
        h = AtomicLongFieldUpdater.newUpdater(BufferedChannel.class, "completedExpandBuffersAndPauseFlag");
        i = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "sendSegment");
        j = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "receiveSegment");
        k = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "bufferEndSegment");
        l = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "_closeCause");
        m = AtomicReferenceFieldUpdater.newUpdater(BufferedChannel.class, Object.class, "closeHandler");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlin.jvm.functions.Function1<? super E, kotlin.Unit>, kotlin.jvm.functions.Function1<E, kotlin.Unit>] */
    public BufferedChannel(int r9, @Nullable Function1<? super E, Unit> r10) {
        this.a = r9;
        this.b = r10;
        if (r9 < 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L17;
        this.bufferEnd = BufferedChannelKt.t(r9);
        this.completedExpandBuffersAndPauseFlag = S();
        i r11 = new i(0, null, this, 3);
        this.sendSegment = r11;
        this.receiveSegment = r11;
        if (j0() == false) goto L10;
        r11 = BufferedChannelKt.n();
        Intrinsics.f(r11, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
    L10:
        this.bufferEndSegment = r11;
        if (r10 == 0) goto L13;
        kotlin.jvm.functions.n r12 = new BufferedChannel$onUndeliveredElementReceiveCancellationConstructor$1$1(this);
    L14:
        this.c = r12;
        this._closeCause = BufferedChannelKt.l();
        return;
    L13:
        r12 = null;
        goto L14
    L17:
        throw new IllegalArgumentException(("Invalid channel capacity: " + r9 + ", should be >=0").toString());
    L5:
        r0 = false;
        goto L6
    }

    public /* synthetic */ BufferedChannel(int r1, Function1 r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static final /* synthetic */ void A(BufferedChannel r0, kotlinx.coroutines.selects.k r1, Object r2) {
        r0.F0(r1, r2);
    }

    private final Object A0(Object r1, Object r2) {
        if (r2 != BufferedChannelKt.z()) goto L5;
        Object r3 = g.b.a(T());
    L7:
        return g.b(r3);
    L5:
        r3 = g.b.c(r2);
        goto L7
    }

    public static final /* synthetic */ Object B(BufferedChannel r0, i r1, int r2, long r3, Object r5) {
        return r0.V0(r1, r2, r3, r5);
    }

    private final Object B0(Object r1, Object r2) {
        if (r2 == BufferedChannelKt.z()) goto L5;
        return r2;
    L5:
        if (T() != null) goto L8;
        return null;
    L8:
        throw U();
    }

    public static final /* synthetic */ int C(BufferedChannel r0, i r1, int r2, Object r3, long r4, Object r6, boolean r7) {
        return r0.X0(r1, r2, r3, r4, r6, r7);
    }

    private final Object C0(Object r1, Object r2) {
        if (r2 == BufferedChannelKt.z()) goto L6;
        return this;
    L6:
        throw W();
    }

    private final boolean D(long r5) {
        if (r5 >= S()) goto L5;
    L8:
        return true;
    L5:
        if (r5 < (V() + ((long) this.a))) goto L8;
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ <E> Object D0(BufferedChannel<E> r14, kotlin.coroutines.c<? super g<? extends E>> r15) {
        if ((r15 instanceof BufferedChannel$receiveCatching$1) == false) goto L7;
        BufferedChannel$receiveCatching$1 r0 = (BufferedChannel$receiveCatching$1) r15;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        BufferedChannel$receiveCatching$1 r6 = r0;
        Object r16 = r6.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r6.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        kotlin.n.b(r16);
        return ((g) r16).k();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r16);
        i<E> r4 = (i) e().get(r14);
    L16:
        if (r14.e0() == true) goto L51;
        long r5 = f().getAndIncrement(r14);
        int r7 = BufferedChannelKt.b;
        long r8 = r5 / ((long) r7);
        int r9 = (int) (r5 % ((long) r7));
        if (r4.c == r8) goto L24;
        i<E> r10 = a(r14, r8, r4);
        if (r10 == null) goto L16;
        i<E> r13 = r10;
    L25:
        Object r11 = B(r14, r13, r9, r5, null);
        if (r11 == BufferedChannelKt.r()) goto L41;
        if (r11 != BufferedChannelKt.h()) goto L34;
        if (r5 >= r14.X()) goto L32;
        r13.b();
    L32:
        r4 = r13;
        goto L16
    L34:
        if (r11 != BufferedChannelKt.s()) goto L38;
        r6.label = 1;
        Object r17 = r14.E0(r13, r9, r5, r6);
        if (r17 != r2) goto L52;
        return r2;
    L52:
        return r17;
    L38:
        r13.b();
        return g.b.c(r11);
    L41:
        throw new IllegalStateException("unexpected".toString());
    L24:
        r13 = r4;
        goto L25
    L51:
        return g.b.a(r14.T());
    L7:
        r0 = new BufferedChannel$receiveCatching$1(r14, r15);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object E0(i<E> r11, int r12, long r13, kotlin.coroutines.c<? super g<? extends E>> r15) {
        if ((r15 instanceof BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) == false) goto L7;
        BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 r0 = (BufferedChannel$receiveCatchingOnNoWaiterSuspend$1) r15;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r16 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        i r14 = (i) r0.L$1;
        BufferedChannel r17 = (BufferedChannel) r0.L$0;
        kotlin.n.b(r16);
    L59:
        return ((g) r16).k();
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r16);
        r0.L$0 = this;
        r0.L$1 = r11;
        r0.I$0 = r12;
        r0.J$0 = r13;
        r0.label = 1;
        kotlinx.coroutines.m r18 = kotlinx.coroutines.o.b(kotlin.coroutines.intrinsics.a.c(r0));
        Intrinsics.f(r18, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuationImpl<kotlinx.coroutines.channels.ChannelResult<E of kotlinx.coroutines.channels.BufferedChannel.receiveCatchingOnNoWaiterSuspend_GKJJFZk$lambda$35>>");     // Catch: Throwable -> L60
        n r8 = new n(r18);     // Catch: Throwable -> L60
        Object r4 = B(this, r11, r12, r13, r8);     // Catch: Throwable -> L60
        if (r4 != BufferedChannelKt.r()) goto L18;
        n(this, r8, r11, r12);     // Catch: Throwable -> L60
    L53:
        r16 = r18.v();
        if (r16 != kotlin.coroutines.intrinsics.a.d()) goto L56;
        kotlin.coroutines.jvm.internal.e.c(r0);
    L56:
        if (r16 != r2) goto L59;
        return r2;
    L18:
        Function1<Throwable, Unit> r9 = null;
        if (r4 == BufferedChannelKt.h()) goto L21;
        r11.b();     // Catch: Throwable -> L60
        g r19 = g.b(g.b.c(r4));     // Catch: Throwable -> L60
        Function1<E, Unit> r110 = this.b;     // Catch: Throwable -> L60
        if (r110 != null) goto L51;
    L46:
        r18.o(r19, r9);     // Catch: Throwable -> L60
        goto L53
    L51:
        r9 = OnUndeliveredElementKt.a(r110, r4, r18.getContext());     // Catch: Throwable -> L60
        goto L46
    L21:
        if (r13 >= X()) goto L23;
        r11.b();     // Catch: Throwable -> L60
    L23:
        i r111 = (i) e().get(this);     // Catch: Throwable -> L60
    L25:
        if (e0() == true) goto L26;
        long r112 = f().getAndIncrement(this);     // Catch: Throwable -> L60
        int r113 = BufferedChannelKt.b;     // Catch: Throwable -> L60
        long r5 = r112 / ((long) r113);     // Catch: Throwable -> L60
        int r114 = (int) (r112 % ((long) r113));     // Catch: Throwable -> L60
        if (r111.c == r5) goto L33;
        i r6 = a(this, r5, r111);     // Catch: Throwable -> L60
        if (r6 == null) goto L25;
        r111 = r6;
    L33:
        Object r7 = B(this, r111, r114, r112, r8);     // Catch: Throwable -> L60
        if (r7 == BufferedChannelKt.r()) goto L35;
        if (r7 != BufferedChannelKt.h()) goto L42;
        if (r112 >= X()) goto L25;
        r111.b();     // Catch: Throwable -> L60
        goto L25
    L42:
        if (r7 == BufferedChannelKt.s()) goto L48;
        r111.b();     // Catch: Throwable -> L60
        r19 = g.b(g.b.c(r7));     // Catch: Throwable -> L60
        Function1<E, Unit> r115 = this.b;     // Catch: Throwable -> L60
        if (r115 == null) goto L46;
        r9 = OnUndeliveredElementKt.a(r115, r7, r18.getContext());     // Catch: Throwable -> L60
        goto L46
    L48:
        throw new IllegalStateException("unexpected".toString());     // Catch: Throwable -> L60
    L35:
        n(this, r8, r111, r114);     // Catch: Throwable -> L60
        goto L53
    L26:
        k(this, r18);     // Catch: Throwable -> L60
    L60:
        th = move-exception;
        r18.L();
        throw th;
    L7:
        r0 = new BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(this, r15);
        goto L8
    }

    private final void F0(kotlinx.coroutines.selects.k<?> r10, Object r11) {
        i r12 = (i) e().get(this);
    L4:
        if (e0() == true) goto L5;
        long r7 = f().getAndIncrement(this);
        int r0 = BufferedChannelKt.b;
        long r1 = r7 / ((long) r0);
        int r2 = (int) (r7 % ((long) r0));
        if (r12.c == r1) goto L12;
        i r3 = a(this, r1, r12);
        if (r3 == null) goto L4;
        r12 = r3;
    L12:
        Object r4 = B(this, r12, r2, r7, r10);
        if (r4 == BufferedChannelKt.r()) goto L15;
        if (r4 != BufferedChannelKt.h()) goto L26;
        if (r7 >= X()) goto L4;
        r12.b();
        goto L4
    L26:
        if (r4 == BufferedChannelKt.s()) goto L30;
        r12.b();
        r10.c(r4);
        return;
    L30:
        throw new IllegalStateException("unexpected".toString());
    L15:
        if ((r10 instanceof m2) == false) goto L17;
        m2 r13 = (m2) r10;
    L18:
        if (r13 == null) goto L42;
        n(this, r13, r12, r2);
        return;
    L42:
        return;
    L17:
        r13 = null;
        goto L18
    L5:
        r0(r10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void H(i<E> r9, long r10) {
        Object r0 = kotlinx.coroutines.internal.l.b(null, 1, null);
    L4:
        if (r9 == null) goto L30;
        int r3 = BufferedChannelKt.b - 1;
    L6:
        if ((-1) >= r3) goto L29;
        if (((r9.c * ((long) BufferedChannelKt.b)) + ((long) r3)) < r10) goto L30;
    L9:
        Object r4 = r9.w(r3);
        if (r4 == null) goto L26;
        if (r4 == BufferedChannelKt.k()) goto L26;
        if ((r4 instanceof p) == true) goto L17;
        if ((r4 instanceof m2) == false) goto L28;
        if (r9.r(r3, r4, BufferedChannelKt.z()) == false) goto L9;
    L19:
        r0 = kotlinx.coroutines.internal.l.c(r0, r4);
        r9.x(r3, true);
    L28:
        r3 = r3 - 1;
        goto L6
    L17:
        if (r9.r(r3, r4, BufferedChannelKt.z()) == false) goto L9;
        r4 = ((p) r4).a;
    L26:
        if (r9.r(r3, r4, BufferedChannelKt.z()) == false) goto L9;
        r9.p();
        goto L28
    L29:
        r9 = (i) r9.g();
    L30:
        if (r0 != null) goto L32;
        return;
    L32:
        if ((r0 instanceof ArrayList) == true) goto L34;
        I0((m2) r0);
        return;
    L34:
        Intrinsics.f(r0, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
        ArrayList r1 = (ArrayList) r0;
        int r11 = r1.size() - 1;
    L35:
        if ((-1) >= r11) goto L58;
        I0((m2) r1.get(r11));
        r11 = r11 - 1;
        goto L35
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void H0(i<E> r13) {
        Function1<E, Unit> r0 = this.b;
        UndeliveredElementException r1 = null;
        Object r3 = kotlinx.coroutines.internal.l.b(null, 1, null);
    L3:
        int r4 = BufferedChannelKt.b - 1;
    L5:
        if ((-1) >= r4) goto L51;
        long r6 = (r13.c * ((long) BufferedChannelKt.b)) + ((long) r4);
    L7:
        Object r8 = r13.w(r4);
        if (r8 == BufferedChannelKt.f()) goto L53;
        if (r8 == BufferedChannelKt.d) goto L12;
        if (r8 == BufferedChannelKt.k()) goto L48;
        if (r8 == null) goto L48;
        if ((r8 instanceof m2) == true) goto L37;
        if ((r8 instanceof p) == true) goto L37;
        if (r8 == BufferedChannelKt.p()) goto L53;
        if (r8 == BufferedChannelKt.q()) goto L53;
        if (r8 == BufferedChannelKt.p()) goto L7;
    L50:
        r4 = r4 - 1;
    L37:
        if (r6 < V()) goto L53;
        if ((r8 instanceof p) == false) goto L41;
        m2 r9 = ((p) r8).a;
    L43:
        if (r13.r(r4, r8, BufferedChannelKt.z()) == false) goto L7;
        if (r0 == null) goto L46;
        r1 = OnUndeliveredElementKt.c(r0, r13.v(r4), r1);
    L46:
        r3 = kotlinx.coroutines.internal.l.c(r3, r9);
    L17:
        r13.s(r4);
    L18:
        r13.p();
        goto L50
    L41:
        r9 = (m2) r8;
    L48:
        if (r13.r(r4, r8, BufferedChannelKt.z()) == false) goto L7;
    L12:
        if (r6 < V()) goto L53;
        if (r13.r(r4, r8, BufferedChannelKt.z()) == false) goto L7;
        if (r0 == null) goto L17;
        r1 = OnUndeliveredElementKt.c(r0, r13.v(r4), r1);
    L53:
        if (r3 != null) goto L55;
    L60:
        if (r1 != null) goto L62;
        return;
    L62:
        throw r1;
    L55:
        if ((r3 instanceof ArrayList) == true) goto L57;
        J0((m2) r3);
        goto L60
    L57:
        Intrinsics.f(r3, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
        ArrayList r5 = (ArrayList) r3;
        int r14 = r5.size() - 1;
    L58:
        if ((-1) >= r14) goto L60;
        J0((m2) r5.get(r14));
        r14 = r14 - 1;
        goto L58
    L51:
        r13 = (i) r13.g();
        if (r13 != null) goto L3;
        goto L53
    }

    private final i<E> I() {
        Object r0 = k.get(this);
        i r1 = (i) i.get(this);
        if (r1.c <= ((i) r0).c) goto L5;
        r0 = r1;
    L5:
        i r2 = (i) j.get(this);
        if (r2.c <= ((i) r0).c) goto L9;
        r0 = r2;
    L9:
        return (i) kotlinx.coroutines.internal.c.b((kotlinx.coroutines.internal.d) r0);
    }

    private final void I0(m2 r2) {
        K0(r2, true);
    }

    private final void J0(m2 r2) {
        K0(r2, false);
    }

    private final void K(long r1) {
        H0(L(r1));
    }

    private final void K0(m2 r3, boolean r4) {
        if ((r3 instanceof b) == false) goto L7;
        kotlin.coroutines.c r5 = ((b) r3).a();
        Result.a r6 = Result.Companion;
        Object r7 = Boolean.FALSE;
    L5:
        r5.resumeWith(Result.m826constructorimpl(r7));
        return;
    L7:
        if ((r3 instanceof kotlinx.coroutines.l) == false) goto L14;
        r5 = (kotlin.coroutines.c) r3;
        Result.a r0 = Result.Companion;
        if (r4 == false) goto L11;
        Throwable r8 = U();
    L12:
        r7 = kotlin.n.a(r8);
        goto L5
    L11:
        r8 = W();
        goto L12
    L14:
        if ((r3 instanceof n) == false) goto L17;
        r5 = ((n) r3).a;
        Result.a r9 = Result.Companion;
        r7 = g.b(g.b.a(T()));
        goto L5
    L17:
        if ((r3 instanceof a) == false) goto L20;
        ((a) r3).j();
        return;
    L20:
        if ((r3 instanceof kotlinx.coroutines.selects.k) == false) goto L24;
        ((kotlinx.coroutines.selects.k) r3).e(this, BufferedChannelKt.z());
        return;
    L24:
        throw new IllegalStateException(("Unexpected waiter: " + r3).toString());
    }

    private final i<E> L(long r7) {
        i<E> r0 = I();
        if (i0() == false) goto L7;
        long r1 = k0(r0);
        if (r1 == (-1)) goto L7;
        N(r1);
    L7:
        H(r0, r7);
        return r0;
    }

    static /* synthetic */ <E> Object L0(BufferedChannel<E> r13, E r14, kotlin.coroutines.c<? super Unit> r15) {
        i<E> r0 = (i) g().get(r13);
    L3:
        long r1 = h().getAndIncrement(r13);
        long r3 = 1152921504606846975L & r1;
        boolean r2 = j(r13, r1);
        int r4 = BufferedChannelKt.b;
        long r5 = r3 / ((long) r4);
        int r6 = (int) (r3 % ((long) r4));
        if (r0.c == r5) goto L12;
        i<E> r7 = c(r13, r5, r0);
        if (r7 == null) goto L7;
        r0 = r7;
        goto L12
    L7:
        if (r2 == false) goto L3;
        Object r16 = r13.t0(r14, r15);
        if (r16 != kotlin.coroutines.intrinsics.a.d()) goto L41;
        return r16;
    L41:
        return Unit.a;
    L12:
        int r8 = C(r13, r0, r6, r14, r3, null, r2);
        if (r8 == 0) goto L39;
        if (r8 == 1) goto L41;
        if (r8 == 2) goto L35;
        if (r8 == 3) goto L32;
        if (r8 == 4) goto L27;
        if (r8 != 5) goto L3;
        r0.b();
        goto L3
    L27:
        if (r3 >= r13.V()) goto L29;
        r0.b();
    L29:
        Object r17 = r13.t0(r14, r15);
        if (r17 != kotlin.coroutines.intrinsics.a.d()) goto L41;
        return r17;
    L32:
        Object r18 = r13.O0(r0, r6, r14, r3, r15);
        if (r18 != kotlin.coroutines.intrinsics.a.d()) goto L41;
        return r18;
    L35:
        if (r2 == false) goto L41;
        r0.p();
        Object r19 = r13.t0(r14, r15);
        if (r19 != kotlin.coroutines.intrinsics.a.d()) goto L41;
        return r19;
    L39:
        r0.b();
        goto L41
    }

    private final void M() {
        g0();
    }

    static /* synthetic */ <E> Object N0(BufferedChannel<E> r18, E r19, kotlin.coroutines.c<? super Boolean> r20) {
        kotlinx.coroutines.m r9 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r20), 1);
        r9.B();
        if (r18.b != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L47;
        b r12 = new b(r9);
        i r1 = (i) g().get(r18);
    L8:
        long r2 = h().getAndIncrement(r18);
        long r13 = r2 & 1152921504606846975L;
        boolean r15 = j(r18, r2);
        int r3 = BufferedChannelKt.b;
        long r4 = r13 / ((long) r3);
        int r7 = (int) (r13 % ((long) r3));
        if (r1.c == r4) goto L15;
        i r5 = c(r18, r4, r1);
        if (r5 == null) goto L12;
        i r6 = r5;
    L16:
        i r16 = r6;
        int r8 = C(r18, r6, r7, r19, r13, r12, r15);
        if (r8 == 0) goto L39;
        if (r8 == 1) goto L40;
        if (r8 == 2) goto L35;
        if (r8 == 3) goto L34;
        if (r8 == 4) goto L31;
        if (r8 != 5) goto L29;
        r16.b();
    L29:
        r1 = r16;
        goto L8
    L31:
        if (r13 >= r18.V()) goto L37;
        r16.b();
    L37:
        Result.a r10 = Result.Companion;
        Boolean r11 = kotlin.coroutines.jvm.internal.a.a(false);
    L41:
        r9.resumeWith(Result.m826constructorimpl(r11));
    L42:
        Object r14 = r9.v();
        if (r14 != kotlin.coroutines.intrinsics.a.d()) goto L45;
        kotlin.coroutines.jvm.internal.e.c(r20);
    L45:
        return r14;
    L34:
        throw new IllegalStateException("unexpected".toString());
    L35:
        if (r15 == false) goto L38;
        r16.p();
        goto L37
    L38:
        o(r18, r12, r16, r7);
    L40:
        Result.a r17 = Result.Companion;
        r11 = kotlin.coroutines.jvm.internal.a.a(true);
        goto L41
    L39:
        r16.b();
        goto L40
    L12:
        if (r15 == false) goto L8;
    L15:
        r6 = r1;
        goto L16
    L47:
        throw new IllegalStateException("the `onUndeliveredElement` feature is unsupported for `sendBroadcast(e)`".toString());
    L5:
        r0 = false;
        goto L6
    }

    private final void O() {
        if (j0() == false) goto L5;
        return;
    L5:
        i<E> r0 = (i) k.get(this);
    L6:
        long r7 = g.getAndIncrement(this);
        int r9 = BufferedChannelKt.b;
        long r2 = r7 / ((long) r9);
        long r4 = X();
        long r5 = r0.c;
        if (r4 <= r7) goto L9;
        if (r5 == r2) goto L21;
        i<E> r1 = P(r2, r0, r7);
        if (r1 == null) goto L6;
        r0 = r1;
    L21:
        boolean r3 = T0(r0, (int) (r7 % ((long) r9)), r7);
        a0(this, 0, 1, null);
        if (r3 == false) goto L6;
        return;
    L9:
        if (r5 < r2) goto L11;
    L13:
        a0(this, 0, 1, null);
        return;
    L11:
        if (r0.e() == 0) goto L13;
        o0(r2, r0);
        goto L13
    }

    private final Object O0(i<E> r21, int r22, E r23, long r24, kotlin.coroutines.c<? super Unit> r26) {
        kotlinx.coroutines.m r10 = kotlinx.coroutines.o.b(kotlin.coroutines.intrinsics.a.c(r26));
        int r1 = C(this, r21, r22, r23, r24, r10, false);     // Catch: Throwable -> L66
        if (r1 != 0) goto L6;
        r21.b();     // Catch: Throwable -> L66
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L66
        Object r2 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L66
    L47:
        r10.resumeWith(r2);     // Catch: Throwable -> L66
    L58:
        Object r3 = r10.v();
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L62;
        kotlin.coroutines.jvm.internal.e.c(r26);
    L62:
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L65;
        return r3;
    L65:
        return Unit.a;
    L6:
        if (r1 != 1) goto L8;
        Result.a r4 = Result.Companion;     // Catch: Throwable -> L66
        r2 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L66
        goto L47
    L8:
        if (r1 != 2) goto L10;
        o(this, r10, r21, r22);     // Catch: Throwable -> L66
        goto L58
    L10:
        if (r1 == 4) goto L52;
        if (r1 != 5) goto L50;
        r21.b();     // Catch: Throwable -> L66
        i r5 = (i) g().get(this);     // Catch: Throwable -> L66
    L14:
        long r6 = h().getAndIncrement(this);     // Catch: Throwable -> L66
        long r16 = r6 & 1152921504606846975L;     // Catch: Throwable -> L66
        boolean r18 = j(this, r6);     // Catch: Throwable -> L66
        int r7 = BufferedChannelKt.b;     // Catch: Throwable -> L66
        long r8 = r16 / ((long) r7);     // Catch: Throwable -> L66
        int r9 = (int) (r16 % ((long) r7));     // Catch: Throwable -> L66
        if (r5.c == r8) goto L21;
        i r11 = c(this, r8, r5);     // Catch: Throwable -> L66
        if (r11 == null) goto L18;
        i r12 = r11;
    L22:
        i r25 = r12;
        int r13 = C(this, r12, r9, r23, r16, r10, r18);     // Catch: Throwable -> L66
        if (r13 == 0) goto L48;
        if (r13 == 1) goto L46;
        if (r13 == 2) goto L38;
        if (r13 == 3) goto L37;
        if (r13 == 4) goto L34;
        if (r13 != 5) goto L32;
        r25.b();     // Catch: Throwable -> L66
    L32:
        r5 = r25;
        goto L14
    L34:
        if (r16 < V()) goto L35;
    L19:
        m(this, r23, r10);     // Catch: Throwable -> L66
        goto L58
    L35:
        r25.b();     // Catch: Throwable -> L66
        goto L19
    L37:
        throw new IllegalStateException("unexpected".toString());     // Catch: Throwable -> L66
    L38:
        if (r18 == false) goto L41;
        r25.p();     // Catch: Throwable -> L66
        goto L19
    L41:
        if ((r10 instanceof m2) == false) goto L43;
        kotlinx.coroutines.m r14 = r10;
    L44:
        if (r14 == null) goto L58;
        o(this, r14, r25, r9);     // Catch: Throwable -> L66
        goto L58
    L43:
        r14 = null;
        goto L44
    L46:
        Result.a r15 = Result.Companion;     // Catch: Throwable -> L66
        r2 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L66
        goto L47
    L48:
        r25.b();     // Catch: Throwable -> L66
        Result.a r17 = Result.Companion;     // Catch: Throwable -> L66
        r2 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L66
        goto L47
    L18:
        if (r18 == false) goto L14;
    L21:
        r12 = r5;
        goto L22
    L50:
        throw new IllegalStateException("unexpected".toString());     // Catch: Throwable -> L66
    L52:
        if (r24 >= V()) goto L19;
        r21.b();     // Catch: Throwable -> L66
    L66:
        th = move-exception;
        r10.L();
        throw th;
    }

    private final i<E> P(long r16, i<E> r18, long r19) {
        AtomicReferenceFieldUpdater r2 = k;
        Function2 r3 = (Function2) BufferedChannelKt.y();
    L3:
        Object r5 = kotlinx.coroutines.internal.c.c(r18, r16, r3);
        if (b0.c(r5) == true) goto L23;
        a0 r7 = b0.b(r5);
    L6:
        a0 r9 = (a0) r2.get(this);
        if (r9.c >= r7.c) goto L8;
        if (r7.q() == false) goto L11;
        if (androidx.concurrent.futures.a.a(r2, this, r9, r7) == true) goto L15;
        if (r7.m() == false) goto L6;
        r7.k();
        goto L6
    L15:
        if (r9.m() == false) goto L8;
        r9.k();
        goto L8
    L11:
        boolean r8 = false;
    L17:
        if (r8 == false) goto L3;
    L8:
        r8 = true;
    L23:
        if (b0.c(r5) == false) goto L26;
        M();
        o0(r16, r18);
    L25:
        a0(this, 0, 1, null);
        return null;
    L26:
        i<E> r11 = (i) b0.b(r5);
        long r4 = r11.c;
        if (r4 <= r16) goto L32;
        int r12 = BufferedChannelKt.b;
        if (g.compareAndSet(this, r19 + 1, ((long) r12) * r4) == false) goto L25;
        Z((r11.c * ((long) r12)) - r19);
        return null;
    L32:
        return r11;
    }

    private final boolean P0(long r3) {
        if (h0(r3) == false) goto L7;
        return false;
    L7:
        return !D(r3 & 1152921504606846975L);
    }

    private final i<E> Q(long r12, i<E> r14) {
        AtomicReferenceFieldUpdater r0 = j;
        Function2 r1 = (Function2) BufferedChannelKt.y();
    L3:
        Object r2 = kotlinx.coroutines.internal.c.c(r14, r12, r1);
        if (b0.c(r2) == true) goto L23;
        a0 r3 = b0.b(r2);
    L6:
        a0 r4 = (a0) r0.get(this);
        boolean r9 = true;
        if (r4.c >= r3.c) goto L17;
        if (r3.q() == false) goto L11;
        if (androidx.concurrent.futures.a.a(r0, this, r4, r3) == true) goto L15;
        if (r3.m() == false) goto L6;
        r3.k();
        goto L6
    L15:
        if (r4.m() == false) goto L17;
        r4.k();
        goto L17
    L11:
        r9 = false;
    L17:
        if (r9 == false) goto L3;
    L23:
        if (b0.c(r2) == false) goto L27;
        M();
        if ((r14.c * ((long) BufferedChannelKt.b)) >= X()) goto L71;
    L26:
        r14.b();
        return null;
    L71:
        return null;
    L27:
        r14 = (i) b0.b(r2);
        if (j0() == false) goto L30;
    L44:
        long r5 = r14.c;
        if (r5 <= r12) goto L50;
        int r13 = BufferedChannelKt.b;
        Z0(r5 * ((long) r13));
        if ((r14.c * ((long) r13)) < X()) goto L26;
        return null;
    L50:
        return r14;
    L30:
        if (r12 > (S() / ((long) BufferedChannelKt.b))) goto L44;
        AtomicReferenceFieldUpdater r6 = k;
    L32:
        a0 r7 = (a0) r6.get(this);
        if (r7.c >= r14.c) goto L44;
        if (r14.q() == false) goto L44;
        if (androidx.concurrent.futures.a.a(r6, this, r7, r14) == true) goto L39;
        if (r14.m() == false) goto L32;
        r14.k();
        goto L32
    L39:
        if (r7.m() == false) goto L44;
        r7.k();
        goto L44
    }

    private final i<E> R(long r12, i<E> r14) {
        AtomicReferenceFieldUpdater r0 = i;
        Function2 r1 = (Function2) BufferedChannelKt.y();
    L3:
        Object r2 = kotlinx.coroutines.internal.c.c(r14, r12, r1);
        if (b0.c(r2) == true) goto L23;
        a0 r3 = b0.b(r2);
    L6:
        a0 r4 = (a0) r0.get(this);
        boolean r9 = true;
        if (r4.c >= r3.c) goto L17;
        if (r3.q() == false) goto L11;
        if (androidx.concurrent.futures.a.a(r0, this, r4, r3) == true) goto L15;
        if (r3.m() == false) goto L6;
        r3.k();
        goto L6
    L15:
        if (r4.m() == false) goto L17;
        r4.k();
        goto L17
    L11:
        r9 = false;
    L17:
        if (r9 == false) goto L3;
    L23:
        if (b0.c(r2) == false) goto L27;
        M();
        if ((r14.c * ((long) BufferedChannelKt.b)) >= V()) goto L47;
    L26:
        r14.b();
        return null;
    L47:
        return null;
    L27:
        r14 = (i) b0.b(r2);
        long r5 = r14.c;
        if (r5 <= r12) goto L33;
        int r13 = BufferedChannelKt.b;
        a1(r5 * ((long) r13));
        if ((r14.c * ((long) r13)) < V()) goto L26;
        return null;
    L33:
        return r14;
    }

    private final boolean R0(Object r5, E r6) {
        if ((r5 instanceof kotlinx.coroutines.selects.k) == true) goto L23;
        Function1<Throwable, Unit> r1 = null;
        if ((r5 instanceof n) == false) goto L12;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
        n r7 = (n) r5;
        kotlinx.coroutines.m<g<? extends E>> r0 = r7.a;
        g r2 = g.b(g.b.c(r6));
        Function1<E, Unit> r3 = this.b;
        if (r3 == null) goto L24;
        r1 = OnUndeliveredElementKt.a(r3, r6, r7.a.getContext());
    L24:
        return BufferedChannelKt.u(r0, r2, r1);
    L12:
        if ((r5 instanceof a) == false) goto L15;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        return ((a) r5).i(r6);
    L15:
        if ((r5 instanceof kotlinx.coroutines.l) == false) goto L22;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
        kotlinx.coroutines.l r8 = (kotlinx.coroutines.l) r5;
        Function1<E, Unit> r4 = this.b;
        if (r4 == null) goto L20;
        r1 = OnUndeliveredElementKt.a(r4, r6, r8.getContext());
    L20:
        return BufferedChannelKt.u(r8, r6, r1);
    L22:
        throw new IllegalStateException(("Unexpected receiver type: " + r5).toString());
    L23:
        return ((kotlinx.coroutines.selects.k) r5).e(this, r6);
    }

    private final long S() {
        return g.get(this);
    }

    private final boolean S0(Object r4, i<E> r5, int r6) {
        if ((r4 instanceof kotlinx.coroutines.l) == false) goto L7;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        kotlinx.coroutines.l<Boolean> r7 = (kotlinx.coroutines.l) r4;
        Object r8 = Unit.a;
    L18:
        return BufferedChannelKt.C(r7, r8, null, 2, null);
    L7:
        if ((r4 instanceof kotlinx.coroutines.selects.k) == false) goto L16;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        TrySelectDetailedResult r9 = ((SelectImplementation) r4).y(this, Unit.a);
        if (r9 != TrySelectDetailedResult.REREGISTER) goto L12;
        r5.s(r6);
    L12:
        if (r9 != TrySelectDetailedResult.SUCCESSFUL) goto L14;
        return true;
    L14:
        return false;
    L16:
        if ((r4 instanceof b) == false) goto L20;
        r7 = ((b) r4).a();
        r8 = Boolean.TRUE;
        goto L18
    L20:
        throw new IllegalStateException(("Unexpected waiter: " + r4).toString());
    }

    private final boolean T0(i<E> r5, int r6, long r7) {
        Object r0 = r5.w(r6);
        if ((r0 instanceof m2) == false) goto L14;
        if (r7 < f.get(this)) goto L14;
        if (r5.r(r6, r0, BufferedChannelKt.p()) == false) goto L14;
        if (S0(r0, r5, r6) == false) goto L11;
        r5.A(r6, BufferedChannelKt.d);
        return true;
    L11:
        r5.A(r6, BufferedChannelKt.j());
        r5.x(r6, false);
        return false;
    L14:
        return U0(r5, r6, r7);
    }

    private final Throwable U() {
        Throwable r0 = T();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ClosedReceiveChannelException("Channel was closed");
    }

    private final boolean U0(i<E> r7, int r8, long r9) {
    L2:
        Object r0 = r7.w(r8);
        if ((r0 instanceof m2) == true) goto L5;
        if (r0 == BufferedChannelKt.j()) goto L18;
        if (r0 == null) goto L21;
        if (r0 == BufferedChannelKt.d) goto L25;
        if (r0 == BufferedChannelKt.o()) goto L41;
        if (r0 == BufferedChannelKt.f()) goto L41;
        if (r0 == BufferedChannelKt.i()) goto L41;
        if (r0 == BufferedChannelKt.z()) goto L35;
        if (r0 == BufferedChannelKt.q()) goto L2;
        throw new IllegalStateException(("Unexpected cell state: " + r0).toString());
    L35:
        return true;
    L41:
        return true;
    L25:
        return true;
    L21:
        if (r7.r(r8, r0, BufferedChannelKt.k()) == false) goto L2;
        return true;
    L18:
        return false;
    L5:
        if (r9 < f.get(this)) goto L7;
        if (r7.r(r8, r0, BufferedChannelKt.p()) == false) goto L2;
        if (S0(r0, r7, r8) == false) goto L14;
        r7.A(r8, BufferedChannelKt.d);
        return true;
    L14:
        r7.A(r8, BufferedChannelKt.j());
        r7.x(r8, false);
        return false;
    L7:
        if (r7.r(r8, r0, new p((m2) r0)) == false) goto L2;
        return true;
    }

    private final Object V0(i<E> r6, int r7, long r8, Object r10) {
        Object r0 = r6.w(r7);
        if (r0 != null) goto L14;
        if (r8 < (d.get(this) & 1152921504606846975L)) goto L20;
        if (r10 != null) goto L10;
        return BufferedChannelKt.s();
    L10:
        if (r6.r(r7, r0, r10) == false) goto L20;
        O();
        return BufferedChannelKt.r();
    L20:
        return W0(r6, r7, r8, r10);
    L14:
        if (r0 != BufferedChannelKt.d) goto L20;
        if (r6.r(r7, r0, BufferedChannelKt.f()) == false) goto L20;
        O();
        return r6.y(r7);
    }

    private final Object W0(i<E> r6, int r7, long r8, Object r10) {
    L2:
        Object r0 = r6.w(r7);
        if (r0 == null) goto L41;
        if (r0 == BufferedChannelKt.k()) goto L41;
        if (r0 == BufferedChannelKt.d) goto L10;
        if (r0 == BufferedChannelKt.j()) goto L16;
        if (r0 == BufferedChannelKt.o()) goto L20;
        if (r0 == BufferedChannelKt.z()) goto L23;
        if (r0 == BufferedChannelKt.p()) goto L2;
        if (r6.r(r7, r0, BufferedChannelKt.q()) == false) goto L2;
        boolean r9 = r0 instanceof p;
        if (r9 == false) goto L33;
        r0 = ((p) r0).a;
    L33:
        if (S0(r0, r6, r7) == false) goto L35;
        r6.A(r7, BufferedChannelKt.f());
        O();
        return r6.y(r7);
    L35:
        r6.A(r7, BufferedChannelKt.j());
        r6.x(r7, false);
        if (r9 == false) goto L39;
        O();
    L39:
        return BufferedChannelKt.h();
    L23:
        O();
        return BufferedChannelKt.h();
    L20:
        return BufferedChannelKt.h();
    L16:
        return BufferedChannelKt.h();
    L10:
        if (r6.r(r7, r0, BufferedChannelKt.f()) == false) goto L2;
        O();
        return r6.y(r7);
    L41:
        if (r8 < (d.get(this) & 1152921504606846975L)) goto L43;
        if (r10 == null) goto L48;
        if (r6.r(r7, r0, r10) == false) goto L2;
        O();
        return BufferedChannelKt.r();
    L48:
        return BufferedChannelKt.s();
    L43:
        if (r6.r(r7, r0, BufferedChannelKt.o()) == false) goto L2;
        O();
        return BufferedChannelKt.h();
    }

    private final int X0(i<E> r4, int r5, E r6, long r7, Object r9, boolean r10) {
        r4.B(r5, r6);
        if (r10 == true) goto L5;
        Object r0 = r4.w(r5);
        if (r0 != null) goto L21;
        if (D(r7) == true) goto L11;
        if (r9 != null) goto L17;
        return 3;
    L17:
        if (r4.r(r5, null, r9) == false) goto L31;
        return 2;
    L31:
        return Y0(r4, r5, r6, r7, r9, r10);
    L11:
        if (r4.r(r5, null, BufferedChannelKt.d) == false) goto L31;
        return 1;
    L21:
        if ((r0 instanceof m2) == false) goto L31;
        r4.s(r5);
        if (R0(r0, r6) == false) goto L26;
        r4.A(r5, BufferedChannelKt.f());
        v0();
        return 0;
    L26:
        if (r4.t(r5, BufferedChannelKt.i()) == BufferedChannelKt.i()) goto L28;
        r4.x(r5, true);
    L28:
        return 5;
    L5:
        return Y0(r4, r5, r6, r7, r9, r10);
    }

    private final int Y0(i<E> r6, int r7, E r8, long r9, Object r11, boolean r12) {
    L2:
        Object r0 = r6.w(r7);
        if (r0 == null) goto L5;
        if (r0 != BufferedChannelKt.k()) goto L28;
        if (r6.r(r7, r0, BufferedChannelKt.d) == false) goto L2;
        return 1;
    L28:
        if (r0 != BufferedChannelKt.i()) goto L32;
        r6.s(r7);
        return 5;
    L32:
        if (r0 != BufferedChannelKt.o()) goto L35;
        r6.s(r7);
        return 5;
    L35:
        d0 r10 = BufferedChannelKt.z();
        r6.s(r7);
        if (r0 != r10) goto L40;
        M();
        return 4;
    L40:
        if ((r0 instanceof p) == false) goto L43;
        r0 = ((p) r0).a;
    L43:
        if (R0(r0, r8) == false) goto L46;
        r6.A(r7, BufferedChannelKt.f());
        v0();
        return 0;
    L46:
        if (r6.t(r7, BufferedChannelKt.i()) == BufferedChannelKt.i()) goto L48;
        r6.x(r7, true);
    L48:
        return 5;
    L5:
        if (D(r9) == false) goto L10;
        if (r12 == true) goto L10;
        if (r6.r(r7, null, BufferedChannelKt.d) == false) goto L2;
        return 1;
    L10:
        if (r12 == true) goto L12;
        if (r11 == null) goto L16;
        if (r6.r(r7, null, r11) == false) goto L2;
        return 2;
    L16:
        return 3;
    L12:
        if (r6.r(r7, null, BufferedChannelKt.j()) == false) goto L2;
        r6.x(r7, false);
        return 4;
    }

    private final void Z(long r8) {
        if ((h.addAndGet(this, r8) & 4611686018427387904L) == 0) goto L5;
        boolean r9 = true;
    L6:
        if (r9 == true) goto L8;
        return;
    L8:
        if ((h.get(this) & 4611686018427387904L) == 0) goto L10;
        boolean r10 = true;
    L11:
        if (r10 == true) goto L8;
        return;
    L10:
        r10 = false;
        goto L11
    L5:
        r9 = false;
        goto L6
    }

    private final void Z0(long r8) {
        AtomicLongFieldUpdater r0 = f;
    L3:
        long r3 = r0.get(this);
        if (r3 >= r8) goto L5;
        if (f.compareAndSet(this, r3, r8) == false) goto L3;
        return;
    }

    public static final /* synthetic */ i a(BufferedChannel r0, long r1, i r3) {
        return r0.Q(r1, r3);
    }

    static /* synthetic */ void a0(BufferedChannel r0, long r1, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L6;
        r1 = 1;
    L6:
        r0.Z(r1);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
    }

    private final void a1(long r8) {
        AtomicLongFieldUpdater r0 = d;
    L3:
        long r3 = r0.get(this);
        long r1 = 1152921504606846975L & r3;
        if (r1 >= r8) goto L5;
        long r5 = BufferedChannelKt.b(r1, (int) (r3 >> 60));
        if (d.compareAndSet(this, r3, r5) == false) goto L3;
        return;
    }

    private final void b0() {
        AtomicReferenceFieldUpdater r0 = m;
    L3:
        Object r1 = r0.get(this);
        if (r1 != null) goto L6;
        d0 r2 = BufferedChannelKt.d();
    L8:
        if (androidx.concurrent.futures.a.a(r0, this, r1, r2) == false) goto L3;
        if (r1 != null) goto L11;
        return;
    L11:
        Function1 r3 = (Function1) e0.f(r1, 1);
        ((Function1) r1).invoke(T());
        return;
    L6:
        r2 = BufferedChannelKt.e();
        goto L8
    }

    public static final /* synthetic */ i c(BufferedChannel r0, long r1, i r3) {
        return r0.R(r1, r3);
    }

    private final boolean c0(i<E> r5, int r6, long r7) {
    L2:
        Object r0 = r5.w(r6);
        if (r0 == null) goto L33;
        if (r0 == BufferedChannelKt.k()) goto L33;
        if (r0 != BufferedChannelKt.d) goto L11;
        return true;
    L11:
        if (r0 != BufferedChannelKt.j()) goto L14;
        return false;
    L14:
        if (r0 != BufferedChannelKt.z()) goto L17;
        return false;
    L17:
        if (r0 != BufferedChannelKt.f()) goto L20;
        return false;
    L20:
        if (r0 != BufferedChannelKt.o()) goto L23;
        return false;
    L23:
        if (r0 != BufferedChannelKt.p()) goto L26;
        return true;
    L26:
        if (r0 != BufferedChannelKt.q()) goto L29;
        return false;
    L29:
        if (r7 != V()) goto L39;
        return true;
    L39:
        return false;
    L33:
        if (r5.r(r6, r0, BufferedChannelKt.o()) == false) goto L2;
        O();
        return false;
    }

    public static final /* synthetic */ Throwable d(BufferedChannel r0) {
        return r0.U();
    }

    private final boolean d0(long r7, boolean r9) {
        int r1 = (int) (r7 >> 60);
        if (r1 == 0) goto L18;
        if (r1 != 1) goto L6;
        return false;
    L6:
        if (r1 != 2) goto L8;
        L(r7 & 1152921504606846975L);
        if (r9 == true) goto L16;
    L10:
        return true;
    L16:
        if (Y() == false) goto L10;
        return false;
    L8:
        if (r1 != 3) goto L12;
        K(r7 & 1152921504606846975L);
        goto L10
    L12:
        throw new IllegalStateException(("unexpected close status: " + r1).toString());
    L18:
        return false;
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater e() {
        return j;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater f() {
        return f;
    }

    private final boolean f0(long r2) {
        return d0(r2, true);
    }

    public static final /* synthetic */ AtomicReferenceFieldUpdater g() {
        return i;
    }

    public static final /* synthetic */ AtomicLongFieldUpdater h() {
        return d;
    }

    private final boolean h0(long r2) {
        return d0(r2, false);
    }

    public static final /* synthetic */ boolean j(BufferedChannel r0, long r1) {
        return r0.h0(r1);
    }

    private final boolean j0() {
        long r0 = S();
        if (r0 != 0) goto L5;
    L8:
        return true;
    L5:
        if (r0 == Long.MAX_VALUE) goto L8;
        return false;
    }

    public static final /* synthetic */ void k(BufferedChannel r0, kotlinx.coroutines.l r1) {
        r0.q0(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long k0(i<E> r9) {
    L2:
        int r0 = BufferedChannelKt.b;
    L3:
        r0 = r0 - 1;
        if ((-1) >= r0) goto L20;
        long r3 = (r9.c * ((long) BufferedChannelKt.b)) + ((long) r0);
        if (r3 < V()) goto L7;
    L8:
        Object r1 = r9.w(r0);
        if (r1 == null) goto L17;
        if (r1 == BufferedChannelKt.k()) goto L17;
        if (r1 != BufferedChannelKt.d) goto L3;
        return r3;
    L17:
        if (r9.r(r0, r1, BufferedChannelKt.z()) == false) goto L8;
        r9.p();
        goto L3
    L7:
        return -1;
    L20:
        r9 = (i) r9.g();
        if (r9 != null) goto L2;
        return -1;
    }

    private final void l0() {
        AtomicLongFieldUpdater r6 = d;
    L3:
        long r2 = r6.get(this);
        if (((int) (r2 >> 60)) != 0) goto L7;
        if (r6.compareAndSet(this, r2, BufferedChannelKt.b(1152921504606846975L & r2, 1)) == false) goto L3;
        return;
    }

    public static final /* synthetic */ void m(BufferedChannel r0, Object r1, kotlinx.coroutines.l r2) {
        r0.u0(r1, r2);
    }

    private final void m0() {
        AtomicLongFieldUpdater r6 = d;
    L3:
        long r2 = r6.get(this);
        if (r6.compareAndSet(this, r2, BufferedChannelKt.b(1152921504606846975L & r2, 3)) == false) goto L3;
    }

    public static final /* synthetic */ void n(BufferedChannel r0, m2 r1, i r2, int r3) {
        r0.x0(r1, r2, r3);
    }

    private final void n0() {
        AtomicLongFieldUpdater r6 = d;
    L3:
        long r2 = r6.get(this);
        int r1 = (int) (r2 >> 60);
        if (r1 != 0) goto L6;
        long r0 = r2 & 1152921504606846975L;
        int r4 = 2;
    L11:
        if (r6.compareAndSet(this, r2, BufferedChannelKt.b(r0, r4)) == false) goto L3;
        return;
    L6:
        if (r1 != 1) goto L7;
        r0 = r2 & 1152921504606846975L;
        r4 = 3;
        goto L11
    }

    public static final /* synthetic */ void o(BufferedChannel r0, m2 r1, i r2, int r3) {
        r0.y0(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o0(long r7, i<E> r9) {
    L3:
        if (r9.c >= r7) goto L9;
        i<E> r0 = (i) r9.e();
        if (r0 == null) goto L9;
        r9 = r0;
    L9:
        if (r9.h() == false) goto L14;
        i<E> r8 = (i) r9.e();
        if (r8 == null) goto L14;
        r9 = r8;
    L14:
        AtomicReferenceFieldUpdater r10 = k;
    L15:
        a0 r11 = (a0) r10.get(this);
        boolean r4 = true;
        if (r11.c >= r9.c) goto L26;
        if (r9.q() == false) goto L20;
        if (androidx.concurrent.futures.a.a(r10, this, r11, r9) == true) goto L24;
        if (r9.m() == false) goto L15;
        r9.k();
        goto L15
    L24:
        if (r11.m() == false) goto L26;
        r11.k();
        goto L26
    L20:
        r4 = false;
    L26:
        if (r4 == false) goto L9;
    }

    public static final /* synthetic */ Object p(BufferedChannel r0, Object r1, Object r2) {
        return r0.z0(r1, r2);
    }

    private final void q0(kotlinx.coroutines.l<? super g<? extends E>> r3) {
        Result.a r0 = Result.Companion;
        r3.resumeWith(Result.m826constructorimpl(g.b(g.b.a(T()))));
    }

    private final void r0(kotlinx.coroutines.selects.k<?> r2) {
        r2.c(BufferedChannelKt.z());
    }

    public static final /* synthetic */ Object s(BufferedChannel r0, Object r1, Object r2) {
        return r0.A0(r1, r2);
    }

    private final void s0(E r3, kotlinx.coroutines.selects.k<?> r4) {
        Function1<E, Unit> r0 = this.b;
        if (r0 == null) goto L5;
        OnUndeliveredElementKt.b(r0, r3, r4.getContext());
    L5:
        r4.c(BufferedChannelKt.z());
    }

    private final Object t0(E r5, kotlin.coroutines.c<? super Unit> r6) {
        kotlinx.coroutines.m r0 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r6), 1);
        r0.B();
        Function1<E, Unit> r1 = this.b;
        if (r1 == null) goto L7;
        Throwable r7 = OnUndeliveredElementKt.d(r1, r5, null, 2, null);
        if (r7 == null) goto L7;
        kotlin.e.a(r7, W());
    L8:
        Result.a r2 = Result.Companion;
        r0.resumeWith(Result.m826constructorimpl(kotlin.n.a(r7)));
        Object r8 = r0.v();
        if (r8 != kotlin.coroutines.intrinsics.a.d()) goto L12;
        kotlin.coroutines.jvm.internal.e.c(r6);
    L12:
        if (r8 != kotlin.coroutines.intrinsics.a.d()) goto L15;
        return r8;
    L15:
        return Unit.a;
    L7:
        r7 = W();
        goto L8
    }

    private final void u0(E r3, kotlinx.coroutines.l<? super Unit> r4) {
        Function1<E, Unit> r0 = this.b;
        if (r0 == null) goto L5;
        OnUndeliveredElementKt.b(r0, r3, r4.getContext());
    L5:
        Throwable r5 = W();
        Result.a r1 = Result.Companion;
        r4.resumeWith(Result.m826constructorimpl(kotlin.n.a(r5)));
    }

    public static final /* synthetic */ Object w(BufferedChannel r0, Object r1, Object r2) {
        return r0.B0(r1, r2);
    }

    public static final /* synthetic */ Object x(BufferedChannel r0, Object r1, Object r2) {
        return r0.C0(r1, r2);
    }

    private final void x0(m2 r1, i<E> r2, int r3) {
        w0();
        r1.b(r2, r3);
    }

    public static final /* synthetic */ Object y(BufferedChannel r0, i r1, int r2, long r3, kotlin.coroutines.c r5) {
        return r0.E0(r1, r2, r3, r5);
    }

    private final void y0(m2 r2, i<E> r3, int r4) {
        r2.b(r3, r4 + BufferedChannelKt.b);
    }

    private final Object z0(Object r1, Object r2) {
        if (r2 == BufferedChannelKt.z()) goto L6;
        return r2;
    L6:
        throw U();
    }

    @Override // kotlinx.coroutines.channels.o
    public boolean E(@Nullable Throwable r2) {
        return J(r2, false);
    }

    public boolean F(@Nullable Throwable r2) {
        if (r2 != null) goto L5;
        r2 = new CancellationException("Channel was cancelled");
    L5:
        return J(r2, true);
    }

    @Override // kotlinx.coroutines.channels.o
    @Nullable
    public Object G(E r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return L0(this, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void G0(@NotNull kotlinx.coroutines.selects.k<?> r14, @Nullable Object r15) {
        i r0 = (i) g().get(this);
    L3:
        long r1 = h().getAndIncrement(this);
        long r3 = 1152921504606846975L & r1;
        boolean r2 = j(this, r1);
        int r4 = BufferedChannelKt.b;
        long r5 = r3 / ((long) r4);
        int r6 = (int) (r3 % ((long) r4));
        if (r0.c == r5) goto L10;
        i r7 = c(this, r5, r0);
        if (r7 == null) goto L7;
        r0 = r7;
        goto L10
    L7:
        if (r2 == false) goto L3;
    L31:
        s0(r15, r14);
        return;
    L10:
        int r8 = C(this, r0, r6, r15, r3, r14, r2);
        if (r8 == 0) goto L38;
        if (r8 == 1) goto L39;
        if (r8 == 2) goto L29;
        if (r8 == 3) goto L28;
        if (r8 == 4) goto L25;
        if (r8 != 5) goto L3;
        r0.b();
        goto L3
    L25:
        if (r3 >= V()) goto L31;
        r0.b();
        goto L31
    L28:
        throw new IllegalStateException("unexpected".toString());
    L29:
        if (r2 == false) goto L33;
        r0.p();
        goto L31
    L33:
        if ((r14 instanceof m2) == false) goto L35;
        m2 r16 = (m2) r14;
    L36:
        if (r16 == null) goto L56;
        o(this, r16, r0, r6);
        return;
    L56:
        return;
    L35:
        r16 = null;
    L39:
        r14.c(Unit.a);
        return;
    L38:
        r0.b();
        goto L39
    }

    protected boolean J(@Nullable Throwable r3, boolean r4) {
        if (r4 == false) goto L4;
        l0();
    L4:
        boolean r5 = androidx.concurrent.futures.a.a(l, this, BufferedChannelKt.l(), r3);
        if (r4 == false) goto L7;
        m0();
    L8:
        M();
        p0();
        if (r5 == false) goto L11;
        b0();
    L11:
        return r5;
    L7:
        n0();
        goto L8
    }

    @Nullable
    public Object M0(E r1, @NotNull kotlin.coroutines.c<? super Boolean> r2) {
        return N0(this, r1, r2);
    }

    protected final void N(long r11) {
        i<E> r0 = (i) j.get(this);
    L3:
        AtomicLongFieldUpdater r1 = f;
        long r8 = r1.get(this);
        if (r11 < Math.max(((long) this.a) + r8, S())) goto L5;
        if (r1.compareAndSet(this, r8, r8 + 1) == false) goto L3;
        int r2 = BufferedChannelKt.b;
        long r3 = r8 / ((long) r2);
        int r4 = (int) (r8 % ((long) r2));
        if (r0.c == r3) goto L14;
        i<E> r5 = Q(r3, r0);
        if (r5 == null) goto L3;
        r0 = r5;
    L14:
        Object r6 = V0(r0, r4, r8, null);
        if (r6 == BufferedChannelKt.h()) goto L17;
        r0.b();
        Function1<E, Unit> r7 = this.b;
        if (r7 == null) goto L3;
        UndeliveredElementException r9 = OnUndeliveredElementKt.d(r7, r6, null, 2, null);
        if (r9 == null) goto L3;
        throw r9;
    L17:
        if (r8 >= X()) goto L3;
        r0.b();
        goto L3
    }

    public boolean Q0() {
        return P0(d.get(this));
    }

    @Nullable
    protected final Throwable T() {
        return (Throwable) l.get(this);
    }

    public final long V() {
        return f.get(this);
    }

    @NotNull
    protected final Throwable W() {
        Throwable r0 = T();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ClosedSendChannelException("Channel was closed");
    }

    public final long X() {
        return d.get(this) & 1152921504606846975L;
    }

    public final boolean Y() {
    L2:
        AtomicReferenceFieldUpdater r0 = j;
        i<E> r1 = (i) r0.get(this);
        long r4 = V();
        if (X() <= r4) goto L4;
        int r2 = BufferedChannelKt.b;
        long r7 = r4 / ((long) r2);
        if (r1.c == r7) goto L12;
        r1 = Q(r7, r1);
        if (r1 != null) goto L12;
        if (((i) r0.get(this)).c >= r7) goto L2;
        return false;
    L12:
        r1.b();
        if (c0(r1, (int) (r4 % ((long) r2)), r4) == true) goto L14;
        f.compareAndSet(this, r4, r4 + 1);
        goto L2
    L14:
        return true;
    L4:
        return false;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public final void b(@Nullable CancellationException r1) {
        F(r1);
    }

    public final void b1(long r18) {
        if (j0() == false) goto L6;
        return;
    L6:
        if (S() <= r18) goto L6;
        int r0 = BufferedChannelKt.g();
        int r1 = 0;
    L9:
        if (r1 >= r0) goto L16;
        long r2 = S();
        if (r2 != (h.get(this) & 4611686018427387903L)) goto L15;
        if (r2 != S()) goto L15;
        return;
    L15:
        r1 = r1 + 1;
        goto L9
    L16:
        AtomicLongFieldUpdater r10 = h;
    L17:
        long r3 = r10.get(this);
        if (r10.compareAndSet(this, r3, BufferedChannelKt.a(r3 & 4611686018427387903L, true)) == false) goto L17;
    L19:
        long r4 = S();
        AtomicLongFieldUpdater r11 = h;
        long r5 = r11.get(this);
        long r6 = r5 & 4611686018427387903L;
        if ((4611686018427387904L & r5) == 0) goto L22;
        boolean r12 = true;
    L24:
        if (r4 == r6) goto L26;
    L30:
        if (r12 == true) goto L19;
        r11.compareAndSet(this, r5, BufferedChannelKt.a(r6, true));
        goto L19
    L26:
        if (r4 != S()) goto L30;
    L27:
        long r7 = r11.get(this);
        if (r11.compareAndSet(this, r7, BufferedChannelKt.a(r7 & 4611686018427387903L, false)) == false) goto L27;
        return;
    L22:
        r12 = false;
        goto L24
    }

    public boolean e0() {
        return f0(d.get(this));
    }

    public boolean g0() {
        return h0(d.get(this));
    }

    @Override // kotlinx.coroutines.channels.o
    @NotNull
    public kotlinx.coroutines.selects.h<E, BufferedChannel<E>> i() {
        BufferedChannel$onSend$1 r0 = BufferedChannel$onSend$1.INSTANCE;
        Intrinsics.f(r0, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        kotlin.jvm.functions.n r2 = (kotlin.jvm.functions.n) e0.f(r0, 3);
        BufferedChannel$onSend$2 r1 = BufferedChannel$onSend$2.INSTANCE;
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new kotlinx.coroutines.selects.i(this, r2, (kotlin.jvm.functions.n) e0.f(r1, 3), null, 8, null);
    }

    protected boolean i0() {
        return false;
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public ChannelIterator<E> iterator() {
        return new a(this);
    }

    protected void p0() {
    }

    @Override // kotlinx.coroutines.channels.o
    public void q(@NotNull Function1<? super Throwable, Unit> r5) {
        AtomicReferenceFieldUpdater r0 = m;
        if (androidx.concurrent.futures.a.a(r0, this, null, r5) == false) goto L5;
        return;
    L5:
        Object r1 = r0.get(this);
        if (r1 != BufferedChannelKt.d()) goto L12;
        if (androidx.concurrent.futures.a.a(m, this, BufferedChannelKt.d(), BufferedChannelKt.e()) == false) goto L5;
        r5.invoke(T());
        return;
    L12:
        if (r1 != BufferedChannelKt.e()) goto L16;
        throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
    L16:
        throw new IllegalStateException(("Another handler is already registered: " + r1).toString());
    }

    @Override // kotlinx.coroutines.channels.o
    @NotNull
    public Object r(E r15) {
        if (P0(d.get(this)) == true) goto L5;
        Object r8 = BufferedChannelKt.j();
        i r0 = (i) g().get(this);
    L7:
        long r1 = h().getAndIncrement(this);
        long r9 = r1 & 1152921504606846975L;
        boolean r11 = j(this, r1);
        int r2 = BufferedChannelKt.b;
        long r3 = r9 / ((long) r2);
        int r12 = (int) (r9 % ((long) r2));
        if (r0.c == r3) goto L14;
        i r4 = c(this, r3, r0);
        if (r4 == null) goto L11;
        i r13 = r4;
    L15:
        int r5 = C(this, r13, r12, r15, r9, r8, r11);
        if (r5 == 0) goto L45;
        if (r5 == 1) goto L47;
        if (r5 == 2) goto L35;
        if (r5 == 3) goto L34;
        if (r5 == 4) goto L31;
        if (r5 != 5) goto L29;
        r13.b();
    L29:
        r0 = r13;
        goto L7
    L31:
        if (r9 >= V()) goto L60;
        r13.b();
    L60:
        return g.b.a(W());
    L34:
        throw new IllegalStateException("unexpected".toString());
    L35:
        if (r11 == false) goto L39;
        r13.p();
        goto L60
    L39:
        if ((r8 instanceof m2) == false) goto L41;
        m2 r10 = (m2) r8;
    L42:
        if (r10 == null) goto L44;
        o(this, r10, r13, r12);
    L44:
        r13.p();
        return g.b.b();
    L41:
        r10 = null;
    L47:
        return g.b.c(Unit.a);
    L45:
        r13.b();
        goto L47
    L11:
        if (r11 == false) goto L7;
    L14:
        r13 = r0;
        goto L15
    L5:
        return g.b.b();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.f<g<E>> t() {
        BufferedChannel$onReceiveCatching$1 r1 = BufferedChannel$onReceiveCatching$1.INSTANCE;
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        kotlin.jvm.functions.n r2 = (kotlin.jvm.functions.n) e0.f(r1, 3);
        BufferedChannel$onReceiveCatching$2 r3 = BufferedChannel$onReceiveCatching$2.INSTANCE;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new kotlinx.coroutines.selects.g(this, r2, (kotlin.jvm.functions.n) e0.f(r3, 3), this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public String toString() {
        StringBuilder r1 = new StringBuilder();
        int r3 = (int) (d.get(this) >> 60);
        if (r3 == 2) goto L7;
        if (r3 != 3) goto L9;
        String r4 = "cancelled,";
    L8:
        r1.append(r4);
    L9:
        r1.append("capacity=" + this.a + ',');
        r1.append("data=[");
        List r2 = r.p(new i[]{j.get(this), i.get(this), k.get(this)});
        ArrayList r5 = new ArrayList();
        Iterator r6 = r2.iterator();
    L11:
        if (r6.hasNext() == false) goto L18;
        Object r7 = r6.next();
        if (((i) r7) == BufferedChannelKt.n()) goto L15;
        boolean r8 = true;
    L16:
        if (r8 == false) goto L11;
        r5.add(r7);
        goto L11
    L15:
        r8 = false;
        goto L16
    L18:
        Iterator r9 = r5.iterator();
        if (r9.hasNext() == false) goto L105;
        Object r10 = r9.next();
        if (r9.hasNext() == false) goto L29;
        long r11 = ((i) r10).c;
    L24:
        Object r12 = r9.next();
        long r13 = ((i) r12).c;
        if (r11 <= r13) goto L28;
        r10 = r12;
        r11 = r13;
    L28:
        if (r9.hasNext() == true) goto L24;
    L29:
        i r14 = (i) r10;
        long r15 = V();
        long r16 = X();
    L30:
        int r17 = BufferedChannelKt.b;
        int r18 = 0;
    L31:
        if (r18 >= r17) goto L96;
        long r19 = (r14.c * ((long) BufferedChannelKt.b)) + ((long) r18);
        if (r19 >= r16) goto L35;
    L36:
        Object r110 = r14.w(r18);
        Object r20 = r14.v(r18);
        if ((r110 instanceof kotlinx.coroutines.l) == false) goto L47;
        if (r19 >= r15) goto L42;
        if (r19 < r16) goto L42;
        String r21 = "receive";
    L91:
        if (r20 == null) goto L93;
        String r22 = '(' + r21 + ',' + r20 + "),";
    L94:
        r1.append(r22);
    L95:
        r18 = r18 + 1;
        goto L31
    L93:
        r22 = r21 + ',';
    L42:
        if (r19 >= r16) goto L45;
        if (r19 < r15) goto L45;
        r21 = "send";
    L45:
        r21 = "cont";
        goto L91
    L47:
        if ((r110 instanceof kotlinx.coroutines.selects.k) == false) goto L57;
        if (r19 >= r15) goto L52;
        if (r19 < r16) goto L52;
        r21 = "onReceive";
    L52:
        if (r19 >= r16) goto L55;
        if (r19 < r15) goto L55;
        r21 = "onSend";
    L55:
        r21 = "select";
        goto L91
    L57:
        if ((r110 instanceof n) == false) goto L60;
        r21 = "receiveCatching";
        goto L91
    L60:
        if ((r110 instanceof b) == false) goto L63;
        r21 = "sendBroadcast";
        goto L91
    L63:
        if ((r110 instanceof p) == false) goto L66;
        r21 = "EB(" + r110 + ')';
        goto L91
    L66:
        if (Intrinsics.c(r110, BufferedChannelKt.q()) == false) goto L68;
        boolean r23 = true;
    L69:
        if (r23 == false) goto L71;
        r21 = "resuming_sender";
        goto L91
    L71:
        if (r110 != null) goto L73;
        boolean r24 = true;
    L74:
        if (r24 == false) goto L76;
        boolean r25 = true;
    L77:
        if (r25 == false) goto L79;
        boolean r26 = true;
    L80:
        if (r26 == false) goto L82;
        boolean r27 = true;
    L83:
        if (r27 == false) goto L85;
        boolean r28 = true;
    L86:
        if (r28 == false) goto L88;
        boolean r29 = true;
    L89:
        if (r29 == true) goto L95;
        r21 = r110.toString();
        goto L91
    L88:
        r29 = Intrinsics.c(r110, BufferedChannelKt.z());
        goto L89
    L85:
        r28 = Intrinsics.c(r110, BufferedChannelKt.j());
        goto L86
    L82:
        r27 = Intrinsics.c(r110, BufferedChannelKt.i());
        goto L83
    L79:
        r26 = Intrinsics.c(r110, BufferedChannelKt.o());
        goto L80
    L76:
        r25 = Intrinsics.c(r110, BufferedChannelKt.f());
        goto L77
    L73:
        r24 = Intrinsics.c(r110, BufferedChannelKt.k());
        goto L74
    L68:
        r23 = Intrinsics.c(r110, BufferedChannelKt.p());
        goto L69
    L35:
        if (r19 < r15) goto L36;
    L99:
        if (kotlin.text.h.p1(r1) != ',') goto L101;
        Intrinsics.checkNotNullExpressionValue(r1.deleteCharAt(r1.length() - 1), "this.deleteCharAt(index)");
    L101:
        r1.append("]");
        return r1.toString();
    L96:
        r14 = (i) r14.e();
        if (r14 != null) goto L30;
    L105:
        throw new NoSuchElementException();
    L7:
        r4 = "closed,";
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public Object u() {
        long r0 = f.get(this);
        long r2 = d.get(this);
        if (f0(r2) == false) goto L7;
        return g.b.a(T());
    L7:
        if (r0 >= (r2 & 1152921504606846975L)) goto L9;
        Object r1 = BufferedChannelKt.i();
        i r3 = (i) e().get(this);
    L12:
        if (e0() == true) goto L50;
        long r7 = f().getAndIncrement(this);
        int r4 = BufferedChannelKt.b;
        long r5 = r7 / ((long) r4);
        int r9 = (int) (r7 % ((long) r4));
        if (r3.c == r5) goto L20;
        i r6 = a(this, r5, r3);
        if (r6 == null) goto L12;
        i r10 = r6;
    L21:
        Object r8 = B(this, r10, r9, r7, r1);
        if (r8 == BufferedChannelKt.r()) goto L24;
        if (r8 != BufferedChannelKt.h()) goto L37;
        if (r7 >= X()) goto L35;
        r10.b();
    L35:
        r3 = r10;
        goto L12
    L37:
        if (r8 == BufferedChannelKt.s()) goto L41;
        r10.b();
        return g.b.c(r8);
    L41:
        throw new IllegalStateException("unexpected".toString());
    L24:
        if ((r1 instanceof m2) == false) goto L26;
        m2 r11 = (m2) r1;
    L27:
        if (r11 == null) goto L29;
        n(this, r11, r10, r9);
    L29:
        b1(r7);
        r10.p();
        return g.b.b();
    L26:
        r11 = null;
        goto L27
    L20:
        r10 = r3;
        goto L21
    L50:
        return g.b.a(T());
    L9:
        return g.b.b();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @Nullable
    public Object v(@NotNull kotlin.coroutines.c<? super g<? extends E>> r1) {
        return D0(this, r1);
    }

    protected void v0() {
    }

    protected void w0() {
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    @NotNull
    public kotlinx.coroutines.selects.f<E> z() {
        BufferedChannel$onReceive$1 r1 = BufferedChannel$onReceive$1.INSTANCE;
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'select')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = 'param')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        kotlin.jvm.functions.n r2 = (kotlin.jvm.functions.n) e0.f(r1, 3);
        BufferedChannel$onReceive$2 r3 = BufferedChannel$onReceive$2.INSTANCE;
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = 'clauseObject')] kotlin.Any, @[ParameterName(name = 'param')] kotlin.Any?, @[ParameterName(name = 'clauseResult')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new kotlinx.coroutines.selects.g(this, r2, (kotlin.jvm.functions.n) e0.f(r3, 3), this.c);
    }
}
