package kotlinx.coroutines.flow.internal;

import com.huawei.hms.adapter.internal.AvailableCode;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {AvailableCode.USER_IGNORE_PREVIOUS_POPUP}, m = "invokeSuspend")
final class ChannelFlowTransformLatest$flowCollect$3 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ kotlinx.coroutines.flow.e<R> $collector;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements kotlinx.coroutines.flow.e {
        final /* synthetic */ Ref$ObjectRef<l1> a;
        final /* synthetic */ g0 b;
        final /* synthetic */ ChannelFlowTransformLatest<T, R> c;
        final /* synthetic */ kotlinx.coroutines.flow.e<R> d;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2, reason: invalid class name */
        @DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {34}, m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
            final /* synthetic */ kotlinx.coroutines.flow.e<R> $collector;
            final /* synthetic */ T $value;
            int label;
            final /* synthetic */ ChannelFlowTransformLatest<T, R> this$0;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass2(ChannelFlowTransformLatest<T, R> r1, kotlinx.coroutines.flow.e<? super R> r2, T r3, kotlin.coroutines.c<? super AnonymousClass2> r4) {
                this.this$0 = r1;
                this.$collector = r2;
                this.$value = r3;
                super(2, r4);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
                return new AnonymousClass2(this.this$0, this.$collector, this.$value, r5);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
                return invoke2(r1, r2);
            }

            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
                return ((AnonymousClass2) create(r1, r2)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object r5) {
                Object r0 = kotlin.coroutines.intrinsics.a.d();
                int r1 = this.label;
                if (r1 == 0) goto L8;
                if (r1 != 1) goto L7;
                kotlin.n.b(r5);
            L12:
                return Unit.a;
            L7:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L8:
                kotlin.n.b(r5);
                kotlin.jvm.functions.n r6 = ChannelFlowTransformLatest.q(this.this$0);
                Object r2 = this.$collector;
                T r3 = this.$value;
                this.label = 1;
                if (r6.invoke(r2, r3, this) != r0) goto L12;
                return r0;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Ref$ObjectRef<l1> r1, g0 r2, ChannelFlowTransformLatest<T, R> r3, kotlinx.coroutines.flow.e<? super R> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r8, @NotNull kotlin.coroutines.c<? super Unit> r9) {
            if ((r9 instanceof ChannelFlowTransformLatest$flowCollect$3$1$emit$1) == false) goto L7;
            ChannelFlowTransformLatest$flowCollect$3$1$emit$1 r0 = (ChannelFlowTransformLatest$flowCollect$3$1$emit$1) r9;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r10 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            l1 r11 = (l1) r0.L$2;
            r8 = (T) r0.L$1;
            AnonymousClass1<T> r4 = (AnonymousClass1) r0.L$0;
            kotlin.n.b(r10);
        L20:
            Ref$ObjectRef<l1> r12 = r4.a;
            r12.element = (T) kotlinx.coroutines.g.d(r4.b, null, CoroutineStart.UNDISPATCHED, new AnonymousClass2(r4.c, r4.d, r8, null), 1, null);
            return Unit.a;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            kotlin.n.b(r10);
            l1 r13 = this.a.element;
            if (r13 == null) goto L19;
            r13.b(new ChildCancelledException());
            r0.L$0 = this;
            r0.L$1 = r8;
            r0.L$2 = r13;
            r0.label = 1;
            if (r13.V(r0) != r2) goto L19;
            return r2;
        L19:
            r4 = this;
        L7:
            r0 = new ChannelFlowTransformLatest$flowCollect$3$1$emit$1(this, r9);
            goto L8
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    ChannelFlowTransformLatest$flowCollect$3(ChannelFlowTransformLatest<T, R> r1, kotlinx.coroutines.flow.e<? super R> r2, kotlin.coroutines.c<? super ChannelFlowTransformLatest$flowCollect$3> r3) {
        this.this$0 = r1;
        this.$collector = r2;
        super(2, r3);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r4, @NotNull kotlin.coroutines.c<?> r5) {
        ChannelFlowTransformLatest$flowCollect$3 r0 = new ChannelFlowTransformLatest$flowCollect$3(this.this$0, this.$collector, r5);
        r0.L$0 = r4;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ChannelFlowTransformLatest$flowCollect$3) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.c to kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3 for r7v1 'this'  kotlin.coroutines.c
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = r7.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L6;
        kotlin.n.b(r8);
    L11:
        kotlin.Unit r8 = kotlin.Unit.a;
        return r8;
    L6:
        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw r8;
    L8:
        kotlin.n.b(r8);
        java.lang.Object r8 = r7.L$0;
        kotlinx.coroutines.g0 r8 = (kotlinx.coroutines.g0) r8;
        kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef();
        kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest<T, R> r3 = r7.this$0;
        kotlinx.coroutines.flow.d<S> r4 = r3.d;
        kotlinx.coroutines.flow.e<R> r6 = r7.$collector;
        kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3.AnonymousClass1 r5 = new kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3.AnonymousClass1(r1, r8, r3, r6);
        r7.label = 1;
        kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3.AnonymousClass1 r5 = r5;
        kotlin.coroutines.c r7 = (kotlin.coroutines.c<? super kotlin.Unit>) r7;
        java.lang.Object r8 = r4.a(r5, r7);
        if (r8 != r0) goto L11;
        return r0;
    }
}
