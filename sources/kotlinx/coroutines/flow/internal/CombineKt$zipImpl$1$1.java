package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.v;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", l = {126}, m = "invokeSuspend")
final class CombineKt$zipImpl$1$1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ kotlinx.coroutines.flow.d<Object> $flow;
    final /* synthetic */ kotlinx.coroutines.flow.d<Object> $flow2;
    final /* synthetic */ kotlinx.coroutines.flow.e<Object> $this_unsafeFlow;
    final /* synthetic */ kotlin.jvm.functions.n<Object, Object, kotlin.coroutines.c<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2", f = "Combine.kt", l = {127}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Unit, kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ Object $cnt;
        final /* synthetic */ kotlinx.coroutines.flow.d<Object> $flow;
        final /* synthetic */ CoroutineContext $scopeContext;
        final /* synthetic */ ReceiveChannel<Object> $second;
        final /* synthetic */ kotlinx.coroutines.flow.e<Object> $this_unsafeFlow;
        final /* synthetic */ kotlin.jvm.functions.n<Object, Object, kotlin.coroutines.c<Object>, Object> $transform;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1, reason: invalid class name */
        static final class AnonymousClass1<T> implements kotlinx.coroutines.flow.e {
            final /* synthetic */ CoroutineContext a;
            final /* synthetic */ Object b;
            final /* synthetic */ ReceiveChannel<Object> c;
            final /* synthetic */ kotlinx.coroutines.flow.e<Object> d;
            final /* synthetic */ kotlin.jvm.functions.n<Object, Object, kotlin.coroutines.c<Object>, Object> f;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1, reason: invalid class name and collision with other inner class name */
            @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1$2$1$1", f = "Combine.kt", l = {129, 132, 132}, m = "invokeSuspend")
            @SourceDebugExtension
            static final class C28001 extends SuspendLambda implements Function2<Unit, kotlin.coroutines.c<? super Unit>, Object> {
                final /* synthetic */ ReceiveChannel<Object> $second;
                final /* synthetic */ kotlinx.coroutines.flow.e<Object> $this_unsafeFlow;
                final /* synthetic */ kotlin.jvm.functions.n<Object, Object, kotlin.coroutines.c<Object>, Object> $transform;
                final /* synthetic */ Object $value;
                Object L$0;
                int label;

                /* JADX WARN: Multi-variable type inference failed */
                C28001(ReceiveChannel<? extends Object> r1, kotlinx.coroutines.flow.e<Object> r2, kotlin.jvm.functions.n<Object, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r3, Object r4, kotlin.coroutines.c<? super C28001> r5) {
                    this.$second = r1;
                    this.$this_unsafeFlow = r2;
                    this.$transform = r3;
                    this.$value = r4;
                    super(2, r5);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final kotlin.coroutines.c<Unit> create(@Nullable Object r7, @NotNull kotlin.coroutines.c<?> r8) {
                    return new C28001(this.$second, this.$this_unsafeFlow, this.$transform, this.$value, r8);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Unit r1, kotlin.coroutines.c<? super Unit> r2) {
                    return invoke2(r1, r2);
                }

                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final Object invoke2(@NotNull Unit r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
                    return ((C28001) create(r1, r2)).invokeSuspend(Unit.a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object r9) {
                    Object r0 = kotlin.coroutines.intrinsics.a.d();
                    int r1 = this.label;
                    if (r1 == 0) goto L12;
                    if (r1 == 1) goto L11;
                    if (r1 == 2) goto L10;
                    if (r1 != 3) goto L9;
                    kotlin.n.b(r9);
                L31:
                    return Unit.a;
                L9:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                L10:
                    kotlinx.coroutines.flow.e<Object> r2 = (kotlinx.coroutines.flow.e) this.L$0;
                    kotlin.n.b(r9);
                L27:
                    this.L$0 = null;
                    this.label = 3;
                    if (r2.emit(r9, this) != r0) goto L31;
                    return r0;
                L11:
                    kotlin.n.b(r9);
                    Object r10 = ((kotlinx.coroutines.channels.g) r9).k();
                L15:
                    r2 = this.$this_unsafeFlow;
                    if ((r10 instanceof kotlinx.coroutines.channels.g.c) == false) goto L21;
                    Throwable r11 = kotlinx.coroutines.channels.g.e(r10);
                    if (r11 == null) goto L20;
                    throw r11;
                L20:
                    throw new AbortFlowException(r2);
                L21:
                    kotlin.jvm.functions.n<Object, Object, kotlin.coroutines.c<Object>, Object> r5 = this.$transform;
                    Object r6 = this.$value;
                    if (r10 != n.a) goto L24;
                    r10 = null;
                L24:
                    this.L$0 = r2;
                    this.label = 2;
                    r9 = r5.invoke(r6, r10, this);
                    if (r9 != r0) goto L27;
                    return r0;
                L12:
                    kotlin.n.b(r9);
                    ReceiveChannel<Object> r12 = this.$second;
                    this.label = 1;
                    r10 = r12.v(this);
                    if (r10 != r0) goto L15;
                    return r0;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(CoroutineContext r1, Object r2, ReceiveChannel<? extends Object> r3, kotlinx.coroutines.flow.e<Object> r4, kotlin.jvm.functions.n<Object, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r5) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.f = r5;
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public final Object emit(Object r13, @NotNull kotlin.coroutines.c<? super Unit> r14) {
                if ((r14 instanceof CombineKt$zipImpl$1$1$2$1$emit$1) == false) goto L7;
                CombineKt$zipImpl$1$1$2$1$emit$1 r0 = (CombineKt$zipImpl$1$1$2$1$emit$1) r14;
                int r1 = r0.label;
                if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                r0.label = r1 - Integer.MIN_VALUE;
            L8:
                Object r15 = r0.result;
                Object r2 = kotlin.coroutines.intrinsics.a.d();
                int r3 = r0.label;
                if (r3 == 0) goto L14;
                if (r3 != 1) goto L13;
                kotlin.n.b(r15);
            L18:
                return Unit.a;
            L13:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L14:
                kotlin.n.b(r15);
                CoroutineContext r16 = this.a;
                Unit r4 = Unit.a;
                Object r5 = this.b;
                C28001 r11 = new C28001(this.c, this.d, this.f, r13, null);
                r0.label = 1;
                if (d.c(r16, r4, r5, r11, r0) != r2) goto L18;
                return r2;
            L7:
                r0 = new CombineKt$zipImpl$1$1$2$1$emit$1(this, r14);
                goto L8
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(kotlinx.coroutines.flow.d<Object> r1, CoroutineContext r2, Object r3, ReceiveChannel<? extends Object> r4, kotlinx.coroutines.flow.e<Object> r5, kotlin.jvm.functions.n<Object, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r6, kotlin.coroutines.c<? super AnonymousClass2> r7) {
            this.$flow = r1;
            this.$scopeContext = r2;
            this.$cnt = r3;
            this.$second = r4;
            this.$this_unsafeFlow = r5;
            this.$transform = r6;
            super(2, r7);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r9, @NotNull kotlin.coroutines.c<?> r10) {
            return new AnonymousClass2(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, r10);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Unit r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull Unit r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((AnonymousClass2) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r10) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L8;
            if (r1 != 1) goto L7;
            kotlin.n.b(r10);
        L12:
            return Unit.a;
        L7:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L8:
            kotlin.n.b(r10);
            kotlinx.coroutines.flow.d<Object> r11 = this.$flow;
            AnonymousClass1 r2 = new AnonymousClass1(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform);
            this.label = 1;
            if (r11.a(r2, this) != r0) goto L12;
            return r0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    CombineKt$zipImpl$1$1(kotlinx.coroutines.flow.e<Object> r1, kotlinx.coroutines.flow.d<Object> r2, kotlinx.coroutines.flow.d<Object> r3, kotlin.jvm.functions.n<Object, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r4, kotlin.coroutines.c<? super CombineKt$zipImpl$1$1> r5) {
        this.$this_unsafeFlow = r1;
        this.$flow2 = r2;
        this.$flow = r3;
        this.$transform = r4;
        super(2, r5);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r8, @NotNull kotlin.coroutines.c<?> r9) {
        CombineKt$zipImpl$1$1 r6 = new CombineKt$zipImpl$1$1(this.$this_unsafeFlow, this.$flow2, this.$flow, this.$transform, r9);
        r6.L$0 = r8;
        return r6;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((CombineKt$zipImpl$1$1) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r20) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        ?? r1 = this.label;
        if (r1 == 0) goto L14;
        if (r1 != 1) goto L13;
        ReceiveChannel r2 = (ReceiveChannel) this.L$0;
        kotlin.n.b(r20);     // Catch: Throwable -> L8 AbortFlowException -> L10
        r1 = r2;
    L38:
    L21:
        ReceiveChannel.DefaultImpls.a(r1, null, 1, null);
        return Unit.a;
    L10:
        e = e;
    L32:
        j.a(e, this.$this_unsafeFlow);     // Catch: Throwable -> L8
        r1 = r2;
        goto L38
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r20);
        g0 r3 = (g0) this.L$0;
        ReceiveChannel r7 = ProduceKt.d(r3, null, 0, new CombineKt$zipImpl$1$1$second$1(this.$flow2, null), 3, null);
        final v r4 = o1.b(null, 1, null);
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>");
        final kotlinx.coroutines.flow.e<Object> r5 = this.$this_unsafeFlow;
        ((kotlinx.coroutines.channels.o) r7).q(new AnonymousClass1(r4, r5));
        CoroutineContext r13 = r3.F();     // Catch: Throwable -> L26 AbortFlowException -> L29
        Object r14 = ThreadContextKt.b(r13);     // Catch: Throwable -> L26 AbortFlowException -> L29
        CoroutineContext r6 = r3.F().plus(r4);     // Catch: Throwable -> L26 AbortFlowException -> L29
        Unit r8 = Unit.a;     // Catch: Throwable -> L26 AbortFlowException -> L29
        AnonymousClass2 r9 = new AnonymousClass2(this.$flow, r13, r14, r7, this.$this_unsafeFlow, this.$transform, null);     // Catch: Throwable -> L26 AbortFlowException -> L29
        this.L$0 = r7;     // Catch: Throwable -> L26 AbortFlowException -> L29
        this.label = 1;     // Catch: Throwable -> L26 AbortFlowException -> L29
        ReceiveChannel r12 = r7;
        if (d.d(r6, r8, null, r9, this, 4, null) != r0) goto L20;
        return r0;
    L20:
        r1 = r12;
        goto L21
    L24:
        e = e;
    L31:
        r2 = r12;
    L22:
        th = th;
    L28:
        r1 = r12;
    L36:
        ReceiveChannel.DefaultImpls.a(r1, null, 1, null);
        throw th;
    L29:
        e = e;
        r12 = r7;
    L26:
        th = th;
        r12 = r7;
    L8:
        th = th;
        goto L36
    }
}
