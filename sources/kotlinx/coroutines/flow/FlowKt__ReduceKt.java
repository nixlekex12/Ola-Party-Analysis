package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class FlowKt__ReduceKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class a<T> implements kotlinx.coroutines.flow.e<T> {
        final /* synthetic */ Ref$ObjectRef a;

        public a(Ref$ObjectRef r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
            this.a.element = r1;
            throw new AbortFlowException(this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class b<T> implements kotlinx.coroutines.flow.e<T> {
        final /* synthetic */ Ref$ObjectRef a;

        public b(Ref$ObjectRef r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
            this.a.element = r1;
            throw new AbortFlowException(this);
        }
    }

    static final class c<T> implements kotlinx.coroutines.flow.e {
        final /* synthetic */ Ref$ObjectRef<Object> a;

        c(Ref$ObjectRef<Object> r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
            this.a.element = r1;
            return Unit.a;
        }
    }

    static final class d<T> implements kotlinx.coroutines.flow.e {
        final /* synthetic */ Ref$ObjectRef<T> a;

        d(Ref$ObjectRef<T> r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r1, @NotNull kotlin.coroutines.c<? super Unit> r2) {
            this.a.element = r1;
            return Unit.a;
        }
    }

    @SourceDebugExtension
    static final class e<T> implements kotlinx.coroutines.flow.e {
        final /* synthetic */ Ref$ObjectRef<Object> a;

        e(Ref$ObjectRef<Object> r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r3, @NotNull kotlin.coroutines.c<? super Unit> r4) {
            Ref$ObjectRef<Object> r5 = this.a;
            if (r5.element != kotlinx.coroutines.flow.internal.n.a) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L10;
            r5.element = r3;
            return Unit.a;
        L10:
            throw new IllegalArgumentException("Flow has more than one element".toString());
        L5:
            r0 = false;
            goto L6
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @SourceDebugExtension
    public static final class f<T> implements kotlinx.coroutines.flow.e<T> {
        final /* synthetic */ Ref$ObjectRef a;

        public f(Ref$ObjectRef r1) {
            this.a = r1;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object emit(T r3, @NotNull kotlin.coroutines.c<? super Unit> r4) {
            Ref$ObjectRef r5 = this.a;
            T r0 = r5.element;
            T r1 = (T) kotlinx.coroutines.flow.internal.n.a;
            if (r0 != r1) goto L5;
            r5.element = r3;
            boolean r6 = true;
        L6:
            if (r6 == false) goto L10;
            return Unit.a;
        L10:
            throw new AbortFlowException(this);
        L5:
            r5.element = r1;
            r6 = false;
            goto L6
        }
    }

    @Nullable
    public static final <T> Object a(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull kotlin.coroutines.c<? super T> r5) {
        if ((r5 instanceof FlowKt__ReduceKt$first$1) == false) goto L7;
        FlowKt__ReduceKt$first$1 r0 = (FlowKt__ReduceKt$first$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        kotlinx.coroutines.flow.e<? super Object> r7 = (a) r0.L$1;
        Ref$ObjectRef r8 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r6);     // Catch: AbortFlowException -> L14
    L26:
        T r9 = r8.element;
        if (r9 == kotlinx.coroutines.flow.internal.n.a) goto L30;
        return r9;
    L30:
        throw new NoSuchElementException("Expected at least one element");
    L14:
        AbortFlowException e2 = e;
    L25:
        kotlinx.coroutines.flow.internal.j.a(e2, r7);
        goto L26
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r6);
        Ref$ObjectRef r10 = new Ref$ObjectRef();
        r10.element = (T) kotlinx.coroutines.flow.internal.n.a;
        kotlinx.coroutines.flow.e<? super Object> r11 = new a(r10);
        r0.L$0 = r10;     // Catch: AbortFlowException -> L23
        r0.L$1 = r11;     // Catch: AbortFlowException -> L23
        r0.label = 1;     // Catch: AbortFlowException -> L23
        if (r4.a(r11, r0) != r2) goto L22;
        return r2;
    L22:
        r8 = r10;
    L23:
        e = move-exception;
        r8 = r10;
        e2 = e;
        r7 = r11;
    L7:
        r0 = new FlowKt__ReduceKt$first$1(r5);
        goto L8
    }

    @Nullable
    public static final <T> Object b(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r5, @NotNull kotlin.coroutines.c<? super T> r6) {
        if ((r6 instanceof FlowKt__ReduceKt$first$3) == false) goto L7;
        FlowKt__ReduceKt$first$3 r0 = (FlowKt__ReduceKt$first$3) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        kotlinx.coroutines.flow.e<? super Object> r8 = (FlowKt__ReduceKt$first$$inlined$collectWhile$2) r0.L$2;
        Ref$ObjectRef r9 = (Ref$ObjectRef) r0.L$1;
        Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r10 = (Function2) r0.L$0;
        kotlin.n.b(r7);     // Catch: AbortFlowException -> L14
    L26:
        T r11 = r9.element;
        if (r11 == kotlinx.coroutines.flow.internal.n.a) goto L30;
        return r11;
    L30:
        throw new NoSuchElementException("Expected at least one element matching the predicate " + r10);
    L14:
        AbortFlowException e2 = e;
    L25:
        kotlinx.coroutines.flow.internal.j.a(e2, r8);
        goto L26
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        Ref$ObjectRef r12 = new Ref$ObjectRef();
        r12.element = (T) kotlinx.coroutines.flow.internal.n.a;
        kotlinx.coroutines.flow.e<? super Object> r13 = new FlowKt__ReduceKt$first$$inlined$collectWhile$2(r5, r12);
        r0.L$0 = r5;     // Catch: AbortFlowException -> L23
        r0.L$1 = r12;     // Catch: AbortFlowException -> L23
        r0.L$2 = r13;     // Catch: AbortFlowException -> L23
        r0.label = 1;     // Catch: AbortFlowException -> L23
        if (r4.a(r13, r0) != r2) goto L22;
        return r2;
    L22:
        r10 = r5;
        r9 = r12;
    L23:
        e = move-exception;
        r10 = r5;
        r9 = r12;
        e2 = e;
        r8 = r13;
    L7:
        r0 = new FlowKt__ReduceKt$first$3(r6);
        goto L8
    }

    @Nullable
    public static final <T> Object c(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull kotlin.coroutines.c<? super T> r5) {
        if ((r5 instanceof FlowKt__ReduceKt$firstOrNull$1) == false) goto L7;
        FlowKt__ReduceKt$firstOrNull$1 r0 = (FlowKt__ReduceKt$firstOrNull$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        kotlinx.coroutines.flow.e<? super Object> r7 = (b) r0.L$1;
        Ref$ObjectRef r8 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r6);     // Catch: AbortFlowException -> L14
    L27:
        return r8.element;
    L14:
        AbortFlowException e2 = e;
    L25:
        kotlinx.coroutines.flow.internal.j.a(e2, r7);
        goto L27
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r6);
        Ref$ObjectRef r9 = new Ref$ObjectRef();
        kotlinx.coroutines.flow.e<? super Object> r10 = new b(r9);
        r0.L$0 = r9;     // Catch: AbortFlowException -> L23
        r0.L$1 = r10;     // Catch: AbortFlowException -> L23
        r0.label = 1;     // Catch: AbortFlowException -> L23
        if (r4.a(r10, r0) != r2) goto L22;
        return r2;
    L22:
        r8 = r9;
    L23:
        e = move-exception;
        r8 = r9;
        e2 = e;
        r7 = r10;
    L7:
        r0 = new FlowKt__ReduceKt$firstOrNull$1(r5);
        goto L8
    }

    @Nullable
    public static final <T> Object d(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull Function2<? super T, ? super kotlin.coroutines.c<? super Boolean>, ? extends Object> r5, @NotNull kotlin.coroutines.c<? super T> r6) {
        if ((r6 instanceof FlowKt__ReduceKt$firstOrNull$3) == false) goto L7;
        FlowKt__ReduceKt$firstOrNull$3 r0 = (FlowKt__ReduceKt$firstOrNull$3) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        kotlinx.coroutines.flow.e<? super Object> r8 = (FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2) r0.L$1;
        Ref$ObjectRef r9 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r7);     // Catch: AbortFlowException -> L14
    L27:
        return r9.element;
    L14:
        AbortFlowException e2 = e;
    L25:
        kotlinx.coroutines.flow.internal.j.a(e2, r8);
        goto L27
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        Ref$ObjectRef r10 = new Ref$ObjectRef();
        kotlinx.coroutines.flow.e<? super Object> r11 = new FlowKt__ReduceKt$firstOrNull$$inlined$collectWhile$2(r5, r10);
        r0.L$0 = r10;     // Catch: AbortFlowException -> L23
        r0.L$1 = r11;     // Catch: AbortFlowException -> L23
        r0.label = 1;     // Catch: AbortFlowException -> L23
        if (r4.a(r11, r0) != r2) goto L22;
        return r2;
    L22:
        r9 = r10;
    L23:
        e = move-exception;
        r9 = r10;
        e2 = e;
        r8 = r11;
    L7:
        r0 = new FlowKt__ReduceKt$firstOrNull$3(r6);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final <T, R> Object e(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, R r5, @NotNull kotlin.jvm.functions.n<? super R, ? super T, ? super kotlin.coroutines.c<? super R>, ? extends Object> r6, @NotNull kotlin.coroutines.c<? super R> r7) {
        if ((r7 instanceof FlowKt__ReduceKt$fold$1) == false) goto L7;
        FlowKt__ReduceKt$fold$1 r0 = (FlowKt__ReduceKt$fold$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$ObjectRef r9 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r8);
    L19:
        return r9.element;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r8);
        Ref$ObjectRef r10 = new Ref$ObjectRef();
        r10.element = r5;
        kotlinx.coroutines.flow.e<? super Object> r11 = new FlowKt__ReduceKt$fold$2(r10, r6);
        r0.L$0 = r10;
        r0.label = 1;
        if (r4.a(r11, r0) != r2) goto L17;
        return r2;
    L17:
        r9 = r10;
    L7:
        r0 = new FlowKt__ReduceKt$fold$1(r7);
        goto L8
    }

    @Nullable
    public static final <T> Object f(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull kotlin.coroutines.c<? super T> r5) {
        if ((r5 instanceof FlowKt__ReduceKt$last$1) == false) goto L7;
        FlowKt__ReduceKt$last$1 r0 = (FlowKt__ReduceKt$last$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$ObjectRef r7 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r6);
    L18:
        T r8 = r7.element;
        if (r8 == kotlinx.coroutines.flow.internal.n.a) goto L22;
        return r8;
    L22:
        throw new NoSuchElementException("Expected at least one element");
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r6);
        Ref$ObjectRef r9 = new Ref$ObjectRef();
        r9.element = (T) kotlinx.coroutines.flow.internal.n.a;
        kotlinx.coroutines.flow.e<? super Object> r10 = new c(r9);
        r0.L$0 = r9;
        r0.label = 1;
        if (r4.a(r10, r0) != r2) goto L17;
        return r2;
    L17:
        r7 = r9;
    L7:
        r0 = new FlowKt__ReduceKt$last$1(r5);
        goto L8
    }

    @Nullable
    public static final <T> Object g(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull kotlin.coroutines.c<? super T> r5) {
        if ((r5 instanceof FlowKt__ReduceKt$lastOrNull$1) == false) goto L7;
        FlowKt__ReduceKt$lastOrNull$1 r0 = (FlowKt__ReduceKt$lastOrNull$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$ObjectRef r7 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r6);
    L19:
        return r7.element;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r6);
        Ref$ObjectRef r8 = new Ref$ObjectRef();
        kotlinx.coroutines.flow.e<? super Object> r9 = new d(r8);
        r0.L$0 = r8;
        r0.label = 1;
        if (r4.a(r9, r0) != r2) goto L17;
        return r2;
    L17:
        r7 = r8;
    L7:
        r0 = new FlowKt__ReduceKt$lastOrNull$1(r5);
        goto L8
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlinx.coroutines.internal.d0] */
    @Nullable
    public static final <S, T extends S> Object h(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull kotlin.jvm.functions.n<? super S, ? super T, ? super kotlin.coroutines.c<? super S>, ? extends Object> r5, @NotNull kotlin.coroutines.c<? super S> r6) {
        if ((r6 instanceof FlowKt__ReduceKt$reduce$1) == false) goto L7;
        FlowKt__ReduceKt$reduce$1 r0 = (FlowKt__ReduceKt$reduce$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$ObjectRef r8 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r7);
    L18:
        T r9 = r8.element;
        if (r9 == kotlinx.coroutines.flow.internal.n.a) goto L22;
        return r9;
    L22:
        throw new NoSuchElementException("Empty flow can't be reduced");
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r7);
        Ref$ObjectRef r10 = new Ref$ObjectRef();
        r10.element = kotlinx.coroutines.flow.internal.n.a;
        kotlinx.coroutines.flow.e<? super Object> r11 = new FlowKt__ReduceKt$reduce$2(r10, r5);
        r0.L$0 = r10;
        r0.label = 1;
        if (r4.a(r11, r0) != r2) goto L17;
        return r2;
    L17:
        r8 = r10;
    L7:
        r0 = new FlowKt__ReduceKt$reduce$1(r6);
        goto L8
    }

    @Nullable
    public static final <T> Object i(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull kotlin.coroutines.c<? super T> r5) {
        if ((r5 instanceof FlowKt__ReduceKt$single$1) == false) goto L7;
        FlowKt__ReduceKt$single$1 r0 = (FlowKt__ReduceKt$single$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$ObjectRef r7 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r6);
    L18:
        T r8 = r7.element;
        if (r8 == kotlinx.coroutines.flow.internal.n.a) goto L22;
        return r8;
    L22:
        throw new NoSuchElementException("Flow is empty");
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r6);
        Ref$ObjectRef r9 = new Ref$ObjectRef();
        r9.element = (T) kotlinx.coroutines.flow.internal.n.a;
        kotlinx.coroutines.flow.e<? super Object> r10 = new e(r9);
        r0.L$0 = r9;
        r0.label = 1;
        if (r4.a(r10, r0) != r2) goto L17;
        return r2;
    L17:
        r7 = r9;
    L7:
        r0 = new FlowKt__ReduceKt$single$1(r5);
        goto L8
    }

    @Nullable
    public static final <T> Object j(@NotNull kotlinx.coroutines.flow.d<? extends T> r4, @NotNull kotlin.coroutines.c<? super T> r5) {
        if ((r5 instanceof FlowKt__ReduceKt$singleOrNull$1) == false) goto L7;
        FlowKt__ReduceKt$singleOrNull$1 r0 = (FlowKt__ReduceKt$singleOrNull$1) r5;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r6 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        kotlinx.coroutines.flow.e<? super Object> r7 = (f) r0.L$1;
        Ref$ObjectRef r8 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r6);     // Catch: AbortFlowException -> L14
    L26:
        T r9 = r8.element;
        if (r9 != kotlinx.coroutines.flow.internal.n.a) goto L34;
        return null;
    L34:
        return r9;
    L14:
        AbortFlowException e2 = e;
    L25:
        kotlinx.coroutines.flow.internal.j.a(e2, r7);
        goto L26
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r6);
        Ref$ObjectRef r10 = new Ref$ObjectRef();
        r10.element = (T) kotlinx.coroutines.flow.internal.n.a;
        kotlinx.coroutines.flow.e<? super Object> r11 = new f(r10);
        r0.L$0 = r10;     // Catch: AbortFlowException -> L23
        r0.L$1 = r11;     // Catch: AbortFlowException -> L23
        r0.label = 1;     // Catch: AbortFlowException -> L23
        if (r4.a(r11, r0) != r2) goto L22;
        return r2;
    L22:
        r8 = r10;
    L23:
        e = move-exception;
        r8 = r10;
        e2 = e;
        r7 = r11;
    L7:
        r0 = new FlowKt__ReduceKt$singleOrNull$1(r5);
        goto L8
    }
}
