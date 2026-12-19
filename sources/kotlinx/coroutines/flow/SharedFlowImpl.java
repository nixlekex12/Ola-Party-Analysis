package kotlinx.coroutines.flow;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class SharedFlowImpl<T> extends kotlinx.coroutines.flow.internal.a<m1> implements g1<T>, d, kotlinx.coroutines.flow.internal.k<T> {
    private final int f;
    private final int g;

    @NotNull
    private final BufferOverflow h;

    @Nullable
    private Object[] i;
    private long j;
    private long k;
    private int l;
    private int m;

    private static final class a implements kotlinx.coroutines.t0 {

        @JvmField
        @NotNull
        public final SharedFlowImpl<?> a;

        @JvmField
        public long b;

        @JvmField
        @Nullable
        public final Object c;

        @JvmField
        @NotNull
        public final kotlin.coroutines.c<Unit> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull SharedFlowImpl<?> r1, long r2, @Nullable Object r4, @NotNull kotlin.coroutines.c<? super Unit> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
            this.d = r5;
        }

        @Override // kotlinx.coroutines.t0
        public void dispose() {
            SharedFlowImpl.n(this.a, this);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[BufferOverflow.values().length];
            r0[BufferOverflow.SUSPEND.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r0[BufferOverflow.DROP_LATEST.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r0[BufferOverflow.DROP_OLDEST.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            a = r0;
        }
    }

    public SharedFlowImpl(int r1, int r2, @NotNull BufferOverflow r3) {
        this.f = r1;
        this.g = r2;
        this.h = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ <T> Object A(SharedFlowImpl<T> r8, e<? super T> r9, kotlin.coroutines.c<?> r10) {
        if ((r10 instanceof SharedFlowImpl$collect$1) == false) goto L7;
        SharedFlowImpl$collect$1 r0 = (SharedFlowImpl$collect$1) r10;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r11 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L21;
        if (r3 == 2) goto L16;
        if (r3 != 3) goto L15;
        kotlinx.coroutines.l1 r12 = (kotlinx.coroutines.l1) r0.L$3;
        m1 r13 = (m1) r0.L$2;
        e r4 = (e) r0.L$1;
        SharedFlowImpl<T> r5 = (SharedFlowImpl) r0.L$0;
    L56:
        kotlin.n.b(r11);     // Catch: Throwable -> L19
        e r14 = r4;
        kotlinx.coroutines.l1 r6 = r12;
        r8 = r5;
    L34:
        Object r7 = r8.U(r13);     // Catch: Throwable -> L44
        if (r7 == l1.a) goto L36;
        if (r6 == null) goto L41;
        kotlinx.coroutines.o1.g(r6);     // Catch: Throwable -> L44
    L41:
        r0.L$0 = r8;     // Catch: Throwable -> L44
        r0.L$1 = r14;     // Catch: Throwable -> L44
        r0.L$2 = r13;     // Catch: Throwable -> L44
        r0.L$3 = r6;     // Catch: Throwable -> L44
        r0.label = 3;     // Catch: Throwable -> L44
        if (r14.emit(r7, r0) != r2) goto L34;
        return r2;
    L36:
        r0.L$0 = r8;     // Catch: Throwable -> L44
        r0.L$1 = r14;     // Catch: Throwable -> L44
        r0.L$2 = r13;     // Catch: Throwable -> L44
        r0.L$3 = r6;     // Catch: Throwable -> L44
        r0.label = 2;     // Catch: Throwable -> L44
        if (r8.x(r13, r0) != r2) goto L34;
        return r2;
    L44:
        th = move-exception;
        r5 = r8;
        Throwable th = th;
    L48:
        r5.k(r13);
        throw th;
    L19:
        th = th;
        goto L48
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r12 = (kotlinx.coroutines.l1) r0.L$3;
        r13 = (m1) r0.L$2;
        r4 = (e) r0.L$1;
        r5 = (SharedFlowImpl) r0.L$0;
        goto L56
    L21:
        r13 = (m1) r0.L$2;
        e<? super T> r15 = (e) r0.L$1;
        SharedFlowImpl<T> r16 = (SharedFlowImpl) r0.L$0;
        kotlin.n.b(r11);     // Catch: Throwable -> L24
        e<? super T> r17 = r15;
        r8 = r16;
    L52:
        r6 = (kotlinx.coroutines.l1) r0.getContext().get(kotlinx.coroutines.l1.d8);     // Catch: Throwable -> L44
        r14 = r17;
    L24:
        th = th;
        r5 = r16;
        goto L48
    L26:
        kotlin.n.b(r11);
        m1 r18 = r8.h();
    L46:
        th = move-exception;
        r5 = r8;
        th = th;
        r13 = r18;
        goto L48
    L28:
        if ((r9 instanceof SubscribedFlowCollector) == false) goto L32;
        r0.L$0 = r8;     // Catch: Throwable -> L46
        r0.L$1 = r9;     // Catch: Throwable -> L46
        r0.L$2 = r18;     // Catch: Throwable -> L46
        r0.label = 1;     // Catch: Throwable -> L46
        if (((SubscribedFlowCollector) r9).a(r0) != r2) goto L32;
        return r2;
    L32:
        r17 = r9;
        r13 = r18;
    L7:
        r0 = new SharedFlowImpl$collect$1(r8, r10);
        goto L8
    }

    private final void B(long r10) {
        if (kotlinx.coroutines.flow.internal.a.f(this) == 0) goto L16;
        kotlinx.coroutines.flow.internal.c[] r0 = kotlinx.coroutines.flow.internal.a.g(this);
        if (r0 == null) goto L16;
        int r1 = 0;
        int r2 = r0.length;
    L7:
        if (r1 >= r2) goto L16;
        kotlinx.coroutines.flow.internal.c r3 = r0[r1];
        if (r3 == null) goto L15;
        m1 r4 = (m1) r3;
        long r5 = r4.a;
        if (r5 < 0) goto L15;
        if (r5 >= r10) goto L15;
        r4.a = r10;
    L15:
        r1 = r1 + 1;
    L16:
        this.k = r10;
    }

    private final void E() {
        Object[] r0 = this.i;
        Intrinsics.e(r0);
        l1.b(r0, K(), null);
        this.l--;
        long r1 = K() + 1;
        if (this.j >= r1) goto L6;
        this.j = r1;
    L6:
        if (this.k >= r1) goto L9;
        B(r1);
        return;
    }

    static /* synthetic */ <T> Object F(SharedFlowImpl<T> r1, T r2, kotlin.coroutines.c<? super Unit> r3) {
        if (r1.c(r2) == true) goto L5;
        Object r4 = r1.G(r2, r3);
        if (r4 != kotlin.coroutines.intrinsics.a.d()) goto L10;
        return r4;
    L10:
        return Unit.a;
    L5:
        return Unit.a;
    }

    private final Object G(T r11, kotlin.coroutines.c<? super Unit> r12) {
        kotlinx.coroutines.m r6 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r12), 1);
        r6.B();
        kotlin.coroutines.c<Unit>[] r8 = kotlinx.coroutines.flow.internal.b.a;
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L5:
        if (v(this, r11) == false) goto L7;
        Result.a r13 = Result.Companion;     // Catch: Throwable -> L28
        r6.resumeWith(Result.m826constructorimpl(Unit.a));     // Catch: Throwable -> L28
        kotlin.coroutines.c<Unit>[] r14 = p(this, r8);     // Catch: Throwable -> L28
        a r0 = null;
    L11:
        monitor-exit(this);
        if (r0 == null) goto L14;
        kotlinx.coroutines.o.a(r6, r0);
    L14:
        int r1 = 0;
        int r2 = r14.length;
    L15:
        if (r1 >= r2) goto L20;
        kotlin.coroutines.c<Unit> r3 = r14[r1];
        if (r3 == null) goto L19;
        Result.a r4 = Result.Companion;
        r3.resumeWith(Result.m826constructorimpl(Unit.a));
    L19:
        r1 = r1 + 1;
        goto L15
    L20:
        Object r15 = r6.v();
        if (r15 != kotlin.coroutines.intrinsics.a.d()) goto L24;
        kotlin.coroutines.jvm.internal.e.c(r12);
    L24:
        if (r15 != kotlin.coroutines.intrinsics.a.d()) goto L27;
        return r15;
    L27:
        return Unit.a;
    L7:
        long r5 = r(this);     // Catch: Throwable -> L28
        a r9 = new a(this, ((long) t(this)) + r5, r11, r6);     // Catch: Throwable -> L28
        o(this, r9);     // Catch: Throwable -> L28
        u(this, s(this) + 1);     // Catch: Throwable -> L28
        if (q(this) != 0) goto L10;
        r8 = p(this, r8);     // Catch: Throwable -> L28
    L10:
        r14 = r8;
        r0 = r9;
        goto L11
    }

    private final void H(Object r7) {
        int r0 = P();
        Object[] r1 = this.i;
        if (r1 != null) goto L6;
        r1 = Q(null, 0, 2);
    L8:
        l1.b(r1, K() + ((long) r0), r7);
        return;
    L6:
        if (r0 < r1.length) goto L8;
        r1 = Q(r1, r0, r1.length * 2);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.coroutines.c<kotlin.Unit>[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    private final kotlin.coroutines.c<Unit>[] I(kotlin.coroutines.c<Unit>[] r12) {
        int r0 = r12.length;
        if (kotlinx.coroutines.flow.internal.a.f(this) == 0) goto L21;
        kotlinx.coroutines.flow.internal.c[] r1 = kotlinx.coroutines.flow.internal.a.g(this);
        if (r1 == null) goto L21;
        int r2 = 0;
        int r3 = r1.length;
        r12 = r12;
    L7:
        if (r2 >= r3) goto L21;
        kotlinx.coroutines.flow.internal.c r4 = r1[r2];
        if (r4 == null) goto L19;
        m1 r5 = (m1) r4;
        kotlin.coroutines.c<? super Unit> r6 = r5.b;
        if (r6 == null) goto L19;
        if (T(r5) < 0) goto L19;
        int r7 = r12.length;
        r12 = r12;
        if (r0 < r7) goto L18;
        Object[] r13 = Arrays.copyOf(r12, Math.max(2, r12.length * 2));
        Intrinsics.checkNotNullExpressionValue(r13, "copyOf(this, newSize)");
        r12 = r13;
    L18:
        ((kotlin.coroutines.c[]) r12)[r0] = r6;
        r5.b = null;
        r0 = r0 + 1;
    L19:
        r2 = r2 + 1;
        r12 = r12;
    L21:
        return (kotlin.coroutines.c[]) r12;
    }

    private final long J() {
        return K() + ((long) this.l);
    }

    private final long K() {
        return Math.min(this.k, this.j);
    }

    private final Object M(long r2) {
        Object[] r0 = this.i;
        Intrinsics.e(r0);
        Object r3 = l1.a(r0, r2);
        if ((r3 instanceof a) == true) goto L5;
        return r3;
    L5:
        return ((a) r3).c;
    }

    private final long N() {
        return (K() + ((long) this.l)) + ((long) this.m);
    }

    private final int O() {
        return (int) ((K() + ((long) this.l)) - this.j);
    }

    private final int P() {
        return this.l + this.m;
    }

    private final Object[] Q(Object[] r7, int r8, int r9) {
        int r0 = 0;
        if (r9 <= 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L15;
        Object[] r10 = new Object[r9];
        this.i = r10;
        if (r7 != null) goto L10;
        return r10;
    L10:
        long r2 = K();
    L11:
        if (r0 >= r8) goto L13;
        long r3 = ((long) r0) + r2;
        l1.b(r10, r3, l1.a(r7, r3));
        r0 = r0 + 1;
        goto L11
    L13:
        return r10;
    L15:
        throw new IllegalStateException("Buffer size overflow".toString());
    L5:
        r1 = false;
        goto L6
    }

    private final boolean R(T r15) {
        if (l() != 0) goto L7;
        return S(r15);
    L7:
        if (this.l >= this.g) goto L9;
    L18:
        H(r15);
        int r16 = this.l + 1;
        this.l = r16;
        if (r16 <= this.g) goto L22;
        E();
    L22:
        if (O() <= this.f) goto L24;
        V(this.j + 1, this.k, J(), N());
    L24:
        return true;
    L9:
        if (this.k > this.j) goto L18;
        BufferOverflow r0 = this.h;
        int r1 = b.a[r0.ordinal()];
        if (r1 != 1) goto L13;
        return false;
    L13:
        if (r1 != 2) goto L18;
        return true;
    }

    private final boolean S(T r7) {
        if (this.f != 0) goto L5;
        return true;
    L5:
        H(r7);
        int r8 = this.l + 1;
        this.l = r8;
        if (r8 <= this.f) goto L8;
        E();
    L8:
        this.k = K() + ((long) this.l);
        return true;
    }

    private final long T(m1 r7) {
        long r0 = r7.a;
        if (r0 >= J()) goto L6;
        return r0;
    L6:
        if (this.g <= 0) goto L9;
        return -1;
    L9:
        if (r0 <= K()) goto L12;
        return -1;
    L12:
        if (this.m != 0) goto L14;
        return -1;
    L14:
        return r0;
    }

    private final Object U(m1 r9) {
        kotlin.coroutines.c<Unit>[] r0 = kotlinx.coroutines.flow.internal.b.a;
        monitor-enter(this);
        long r1 = T(r9);     // Catch: Throwable -> L17
        if (r1 >= 0) goto L7;
        Object r10 = l1.a;     // Catch: Throwable -> L17
    L9:
        monitor-exit(this);
        int r2 = 0;
        int r3 = r0.length;
    L11:
        if (r2 >= r3) goto L16;
        kotlin.coroutines.c<Unit> r4 = r0[r2];
        if (r4 == null) goto L15;
        Result.a r5 = Result.Companion;
        r4.resumeWith(Result.m826constructorimpl(Unit.a));
    L15:
        r2 = r2 + 1;
        goto L11
    L16:
        return r10;
    L7:
        long r6 = r9.a;     // Catch: Throwable -> L17
        Object r7 = M(r1);     // Catch: Throwable -> L17
        r9.a = r1 + 1;     // Catch: Throwable -> L17
        r0 = W(r6);     // Catch: Throwable -> L17
        r10 = r7;
    L17:
        th = move-exception;
        throw th;
    }

    private final void V(long r7, long r9, long r11, long r13) {
        long r0 = Math.min(r9, r7);
        long r2 = K();
    L4:
        if (r2 >= r0) goto L6;
        Object[] r4 = this.i;
        Intrinsics.e(r4);
        l1.b(r4, r2, null);
        r2 = r2 + 1;
        goto L4
    L6:
        this.j = r7;
        this.k = r9;
        this.l = (int) (r11 - r0);
        this.m = (int) (r13 - r11);
    }

    public static final /* synthetic */ void n(SharedFlowImpl r0, a r1) {
        r0.y(r1);
    }

    public static final /* synthetic */ void o(SharedFlowImpl r0, Object r1) {
        r0.H(r1);
    }

    public static final /* synthetic */ kotlin.coroutines.c[] p(SharedFlowImpl r0, kotlin.coroutines.c[] r1) {
        return r0.I(r1);
    }

    public static final /* synthetic */ int q(SharedFlowImpl r0) {
        return r0.g;
    }

    public static final /* synthetic */ long r(SharedFlowImpl r2) {
        return r2.K();
    }

    public static final /* synthetic */ int s(SharedFlowImpl r0) {
        return r0.m;
    }

    public static final /* synthetic */ int t(SharedFlowImpl r0) {
        return r0.P();
    }

    public static final /* synthetic */ void u(SharedFlowImpl r0, int r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ boolean v(SharedFlowImpl r0, Object r1) {
        return r0.R(r1);
    }

    public static final /* synthetic */ long w(SharedFlowImpl r0, m1 r1) {
        return r0.T(r1);
    }

    private final Object x(m1 r7, kotlin.coroutines.c<? super Unit> r8) {
        kotlinx.coroutines.m r0 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r8), 1);
        r0.B();
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (w(this, r7) >= 0) goto L7;
        r7.b = r0;     // Catch: Throwable -> L18
    L8:
        Unit r9 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(this);
        Object r10 = r0.v();
        if (r10 != kotlin.coroutines.intrinsics.a.d()) goto L14;
        kotlin.coroutines.jvm.internal.e.c(r8);
    L14:
        if (r10 != kotlin.coroutines.intrinsics.a.d()) goto L17;
        return r10;
    L17:
        return Unit.a;
    L7:
        Result.a r11 = Result.Companion;     // Catch: Throwable -> L18
        r0.resumeWith(Result.m826constructorimpl(Unit.a));     // Catch: Throwable -> L18
        goto L8
    }

    private final void y(a r6) {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r6.b >= K()) goto L8;
        monitor-exit(this);
        return;
    L8:
        Object[] r0 = this.i;     // Catch: Throwable -> L15
        Intrinsics.e(r0);     // Catch: Throwable -> L15
        if (l1.a(r0, r6.b) == r6) goto L12;
        monitor-exit(this);
        return;
    L12:
        l1.b(r0, r6.b, l1.a);     // Catch: Throwable -> L15
        z();     // Catch: Throwable -> L15
        Unit r7 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(this);
    }

    private final void z() {
        if (this.g == 0) goto L5;
    L7:
        Object[] r0 = this.i;
        Intrinsics.e(r0);
    L9:
        if (this.m <= 0) goto L13;
        if (l1.a(r0, (K() + ((long) P())) - 1) != l1.a) goto L16;
        this.m--;
        l1.b(r0, K() + ((long) P()), null);
        goto L9
    L16:
        return;
    L13:
        return;
    L5:
        if (this.m > 1) goto L7;
    }

    @NotNull
    protected m1 C() {
        return new m1();
    }

    @NotNull
    protected m1[] D(int r1) {
        return new m1[r1];
    }

    protected final T L() {
        Object[] r0 = this.i;
        Intrinsics.e(r0);
        return (T) l1.a(r0, (this.j + ((long) O())) - 1);
    }

    @NotNull
    public final kotlin.coroutines.c<Unit>[] W(long r22) {
        if (r22 > this.k) goto L5;
        long r0 = K();
        long r2 = ((long) this.l) + r0;
        if (this.g != 0) goto L12;
        if (this.m <= 0) goto L12;
        r2 = r2 + 1;
    L12:
        if (kotlinx.coroutines.flow.internal.a.f(this) == 0) goto L26;
        kotlinx.coroutines.flow.internal.c[] r4 = kotlinx.coroutines.flow.internal.a.g(this);
        if (r4 == null) goto L26;
        int r7 = r4.length;
        int r8 = 0;
    L16:
        if (r8 >= r7) goto L26;
        kotlinx.coroutines.flow.internal.c r11 = r4[r8];
        if (r11 == null) goto L24;
        long r12 = ((m1) r11).a;
        if (r12 < 0) goto L24;
        if (r12 >= r2) goto L24;
        r2 = r12;
    L24:
        r8 = r8 + 1;
    L26:
        if (r2 <= this.k) goto L28;
        long r9 = J();
        if (l() <= 0) goto L32;
        int r5 = Math.min(this.m, this.g - ((int) (r9 - r2)));
    L33:
        kotlin.coroutines.c<Unit>[] r13 = kotlinx.coroutines.flow.internal.b.a;
        long r14 = ((long) this.m) + r9;
        if (r5 <= 0) goto L47;
        r13 = new kotlin.coroutines.c[r5];
        Object[] r15 = this.i;
        Intrinsics.e(r15);
        long r6 = r9;
        int r16 = 0;
    L37:
        if (r9 >= r14) goto L45;
        Object r10 = l1.a(r15, r9);
        long r17 = r2;
        kotlinx.coroutines.internal.d0 r3 = l1.a;
        if (r10 == r3) goto L43;
        Intrinsics.f(r10, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
        a r18 = (a) r10;
        int r19 = r16 + 1;
        long r110 = r14;
        r13[r16] = r18.d;
        l1.b(r15, r9, r3);
        l1.b(r15, r6, r18.c);
        long r111 = 1;
        r6 = r6 + 1;
        if (r19 >= r5) goto L46;
        r16 = r19;
    L44:
        r9 = r9 + r111;
        r2 = r17;
        r14 = r110;
    L46:
        r9 = r6;
    L48:
        int r1 = (int) (r9 - r0);
        if (l() != 0) goto L51;
        long r20 = r9;
    L52:
        long r21 = Math.max(this.j, r9 - ((long) Math.min(this.f, r1)));
        if (this.g == 0) goto L55;
    L59:
        V(r21, r20, r9, r110);
        z();
        if (r13.length != 0) goto L62;
        boolean r112 = true;
    L64:
        if ((!r112) == true) goto L66;
        return r13;
    L66:
        return I(r13);
    L62:
        r112 = false;
        goto L64
    L55:
        if (r21 >= r110) goto L59;
        Object[] r23 = this.i;
        Intrinsics.e(r23);
        if (Intrinsics.c(l1.a(r23, r21), l1.a) == false) goto L59;
        r9 = r9 + 1;
        r21 = r21 + 1;
        goto L59
    L51:
        r20 = r17;
        goto L52
    L43:
        r110 = r14;
        r111 = 1;
        goto L44
    L45:
        r17 = r2;
        r110 = r14;
        goto L46
    L47:
        r17 = r2;
        r110 = r14;
        goto L48
    L32:
        r5 = this.m;
        goto L33
    L28:
        return kotlinx.coroutines.flow.internal.b.a;
    L5:
        return kotlinx.coroutines.flow.internal.b.a;
    }

    public final long X() {
        long r0 = this.j;
        if (r0 >= this.k) goto L5;
        this.k = r0;
    L5:
        return r0;
    }

    @Override // kotlinx.coroutines.flow.k1, kotlinx.coroutines.flow.d
    @Nullable
    public Object a(@NotNull e<? super T> r1, @NotNull kotlin.coroutines.c<?> r2) {
        return A(this, r1, r2);
    }

    @Override // kotlinx.coroutines.flow.g1
    public void b() {
        monitor-enter(this);
        V(J(), this.k, J(), N());     // Catch: Throwable -> L6
        Unit r0 = Unit.a;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // kotlinx.coroutines.flow.g1
    public boolean c(T r6) {
        kotlin.coroutines.c<Unit>[] r0 = kotlinx.coroutines.flow.internal.b.a;
        monitor-enter(this);
        int r1 = 0;
        if (R(r6) == false) goto L8;
        r0 = I(r0);     // Catch: Throwable -> L17
        boolean r7 = true;
    L9:
        monitor-exit(this);
        int r2 = r0.length;
    L11:
        if (r1 >= r2) goto L16;
        kotlin.coroutines.c<Unit> r3 = r0[r1];
        if (r3 == null) goto L15;
        Result.a r4 = Result.Companion;
        r3.resumeWith(Result.m826constructorimpl(Unit.a));
    L15:
        r1 = r1 + 1;
        goto L11
    L16:
        return r7;
    L8:
        r7 = false;
    L17:
        th = move-exception;
        throw th;
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public d<T> e(@NotNull CoroutineContext r1, int r2, @NotNull BufferOverflow r3) {
        return l1.c(this, r1, r2, r3);
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        return F(this, r1, r2);
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public /* bridge */ /* synthetic */ kotlinx.coroutines.flow.internal.c i() {
        return C();
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public /* bridge */ /* synthetic */ kotlinx.coroutines.flow.internal.c[] j(int r1) {
        return D(r1);
    }
}
