package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final class StateFlowImpl<T> extends kotlinx.coroutines.flow.internal.a<s1> implements h1<T>, d, kotlinx.coroutines.flow.internal.k<T> {

    @NotNull
    private static final AtomicReferenceFieldUpdater g = null;

    @Volatile
    @Nullable
    private volatile Object _state;
    private int f;

    static {
        g = AtomicReferenceFieldUpdater.newUpdater(StateFlowImpl.class, Object.class, "_state");
    }

    public StateFlowImpl(@NotNull Object r1) {
        this._state = r1;
    }

    private final boolean p(Object r7, Object r8) {
        monitor-enter(this);
        AtomicReferenceFieldUpdater r0 = g;     // Catch: Throwable -> L42
        Object r1 = r0.get(this);     // Catch: Throwable -> L42
        if (r7 == null) goto L11;
        if (Intrinsics.c(r1, r7) == true) goto L11;
        monitor-exit(this);
        return false;
    L11:
        if (Intrinsics.c(r1, r8) == false) goto L14;
        monitor-exit(this);
        return true;
    L14:
        r0.set(this, r8);     // Catch: Throwable -> L42
        int r9 = this.f;     // Catch: Throwable -> L42
        if ((r9 & 1) != 0) goto L39;
        int r10 = r9 + 1;     // Catch: Throwable -> L42
        this.f = r10;     // Catch: Throwable -> L42
        s1[] r11 = m();     // Catch: Throwable -> L42
        Unit r2 = Unit.a;     // Catch: Throwable -> L42
        monitor-exit(this);
    L18:
        s1[] r12 = r11;
        if (r12 == null) goto L26;
        int r3 = r12.length;
        int r4 = 0;
    L21:
        if (r4 >= r3) goto L26;
        s1 r5 = r12[r4];
        if (r5 == null) goto L25;
        r5.g();
    L25:
        r4 = r4 + 1;
    L26:
        monitor-enter(this);
        int r13 = this.f;     // Catch: Throwable -> L35
        if (r13 == r10) goto L29;
        s1[] r14 = m();     // Catch: Throwable -> L35
        Unit r6 = Unit.a;     // Catch: Throwable -> L35
        monitor-exit(this);
        r11 = r14;
        r10 = r13;
        goto L18
    L29:
        this.f = r10 + 1;     // Catch: Throwable -> L35
        monitor-exit(this);
        return true;
    L35:
        th = move-exception;
        throw th;
    L39:
        this.f = r9 + 2;     // Catch: Throwable -> L42
        monitor-exit(this);
        return true;
    L42:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlinx.coroutines.flow.internal.c] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, kotlinx.coroutines.flow.s1] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, kotlinx.coroutines.flow.e] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00d8 -> B:34:0x00a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00ea -> B:34:0x00a6). Please report as a decompilation issue!!! */
    @Override // kotlinx.coroutines.flow.k1, kotlinx.coroutines.flow.d
    @Nullable
    public Object a(@NotNull e<? super T> r11, @NotNull kotlin.coroutines.c<?> r12) {
        if ((r12 instanceof StateFlowImpl$collect$1) == false) goto L7;
        StateFlowImpl$collect$1 r0 = (StateFlowImpl$collect$1) r12;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r13 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        ?? r6 = 1;
        if (r3 == 0) goto L26;
        if (r3 == 1) goto L21;
        if (r3 == 2) goto L18;
        if (r3 != 3) goto L17;
        Object r14 = r0.L$4;
        kotlinx.coroutines.l1 r4 = (kotlinx.coroutines.l1) r0.L$3;
        s1 r7 = (s1) r0.L$2;
        e r8 = (e) r0.L$1;
        StateFlowImpl<T> r9 = (StateFlowImpl) r0.L$0;
        kotlin.n.b(r13);     // Catch: Throwable -> L24
        r6 = r7;
        ?? r10 = r8;
    L34:
        Object r15 = g.get(r9);     // Catch: Throwable -> L24
        if (r4 == null) goto L37;
        kotlinx.coroutines.o1.g(r4);     // Catch: Throwable -> L24
    L37:
        if (r14 == null) goto L41;
        ?? r16 = r6;
        ?? r17 = r10;
        if (Intrinsics.c(r14, r15) == false) goto L41;
    L48:
        boolean r18 = r16.h();     // Catch: Throwable -> L24
        r6 = r16;
        r10 = r17;
        if (r18 == true) goto L34;
        r0.L$0 = r9;     // Catch: Throwable -> L24
        r0.L$1 = r17;     // Catch: Throwable -> L24
        r0.L$2 = r16;     // Catch: Throwable -> L24
        r0.L$3 = r4;     // Catch: Throwable -> L24
        r0.L$4 = r14;     // Catch: Throwable -> L24
        r0.label = 3;     // Catch: Throwable -> L24
        Object r19 = r16.e(r0);     // Catch: Throwable -> L24
        r6 = r16;
        r10 = r17;
        if (r19 != r2) goto L34;
        return r2;
    L41:
        if (r15 != kotlinx.coroutines.flow.internal.n.a) goto L43;
        Object r110 = null;
    L44:
        r0.L$0 = r9;     // Catch: Throwable -> L24
        r0.L$1 = r10;     // Catch: Throwable -> L24
        r0.L$2 = r6;     // Catch: Throwable -> L24
        r0.L$3 = r4;     // Catch: Throwable -> L24
        r0.L$4 = r15;     // Catch: Throwable -> L24
        r0.label = 2;     // Catch: Throwable -> L24
        if (r10.emit(r110, r0) != r2) goto L47;
        return r2;
    L47:
        r14 = r15;
        r16 = r6;
        r17 = r10;
        goto L48
    L43:
        r110 = r15;
        goto L44
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        r14 = r0.L$4;
        r4 = (kotlinx.coroutines.l1) r0.L$3;
        s1 r20 = (s1) r0.L$2;
        e r21 = (e) r0.L$1;
        r9 = (StateFlowImpl) r0.L$0;
        kotlin.n.b(r13);     // Catch: Throwable -> L24
        r16 = r20;
        r17 = r21;
        goto L48
    L21:
        s1 r22 = (s1) r0.L$2;
        r11 = (e) r0.L$1;
        r9 = (StateFlowImpl) r0.L$0;
        kotlin.n.b(r13);     // Catch: Throwable -> L24
        s1 r23 = r22;
    L33:
        r10 = r11;
        r4 = (kotlinx.coroutines.l1) r0.getContext().get(kotlinx.coroutines.l1.d8);     // Catch: Throwable -> L24
        r14 = null;
        r6 = r23;
        goto L34
    L26:
        kotlin.n.b(r13);
        s1 r111 = h();
    L53:
        th = th;
        r9 = this;
        r6 = r111;
    L55:
        r9.k(r6);
        throw th;
    L28:
        if ((r11 instanceof SubscribedFlowCollector) == false) goto L32;
        r0.L$0 = this;     // Catch: Throwable -> L53
        r0.L$1 = r11;     // Catch: Throwable -> L53
        r0.L$2 = r111;     // Catch: Throwable -> L53
        r0.label = 1;     // Catch: Throwable -> L53
        if (((SubscribedFlowCollector) r11).a(r0) != r2) goto L32;
        return r2;
    L32:
        r9 = this;
        r23 = r111;
    L24:
        th = th;
    L7:
        r0 = new StateFlowImpl$collect$1(this, r12);
        goto L8
    }

    @Override // kotlinx.coroutines.flow.g1
    public void b() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.g1
    public boolean c(T r1) {
        setValue(r1);
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.k
    @NotNull
    public d<T> e(@NotNull CoroutineContext r1, int r2, @NotNull BufferOverflow r3) {
        return r1.d(this, r1, r2, r3);
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
        setValue(r1);
        return Unit.a;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public /* bridge */ /* synthetic */ kotlinx.coroutines.flow.internal.c i() {
        return n();
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public /* bridge */ /* synthetic */ kotlinx.coroutines.flow.internal.c[] j(int r1) {
        return o(r1);
    }

    @NotNull
    protected s1 n() {
        return new s1();
    }

    @NotNull
    protected s1[] o(int r1) {
        return new s1[r1];
    }

    @Override // kotlinx.coroutines.flow.h1
    public void setValue(T r2) {
        if (r2 != null) goto L4;
        r2 = (T) kotlinx.coroutines.flow.internal.n.a;
    L4:
        p(null, r2);
    }
}
