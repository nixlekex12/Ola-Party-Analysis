package kotlinx.coroutines.flow.internal;

import com.huawei.hms.adapter.internal.AvailableCode;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.o2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {54, 76, 79}, m = "invokeSuspend")
final class CombineKt$combineInternal$2 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function0<T[]> $arrayFactory;
    final /* synthetic */ kotlinx.coroutines.flow.d<T>[] $flows;
    final /* synthetic */ kotlinx.coroutines.flow.e<R> $this_combineInternal;
    final /* synthetic */ kotlin.jvm.functions.n<kotlinx.coroutines.flow.e<? super R>, T[], kotlin.coroutines.c<? super Unit>, Object> $transform;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2<g0, kotlin.coroutines.c<? super Unit>, Object> {
        final /* synthetic */ kotlinx.coroutines.flow.d<T>[] $flows;
        final /* synthetic */ int $i;
        final /* synthetic */ AtomicInteger $nonClosed;
        final /* synthetic */ kotlinx.coroutines.channels.d<IndexedValue<Object>> $resultChannel;
        int label;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1, reason: invalid class name and collision with other inner class name */
        static final class C27991<T> implements kotlinx.coroutines.flow.e {
            final /* synthetic */ kotlinx.coroutines.channels.d<IndexedValue<Object>> a;
            final /* synthetic */ int b;

            C27991(kotlinx.coroutines.channels.d<IndexedValue<Object>> r1, int r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // kotlinx.coroutines.flow.e
            @Nullable
            public final Object emit(T r7, @NotNull kotlin.coroutines.c<? super Unit> r8) {
                if ((r8 instanceof CombineKt$combineInternal$2$1$1$emit$1) == false) goto L7;
                CombineKt$combineInternal$2$1$1$emit$1 r0 = (CombineKt$combineInternal$2$1$1$emit$1) r8;
                int r1 = r0.label;
                if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
                r0.label = r1 - Integer.MIN_VALUE;
            L8:
                Object r9 = r0.result;
                Object r2 = kotlin.coroutines.intrinsics.a.d();
                int r3 = r0.label;
                if (r3 == 0) goto L16;
                if (r3 == 1) goto L15;
                if (r3 != 2) goto L14;
                kotlin.n.b(r9);
            L23:
                return Unit.a;
            L14:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            L15:
                kotlin.n.b(r9);
            L19:
                r0.label = 2;
                if (o2.a(r0) != r2) goto L23;
                return r2;
            L16:
                kotlin.n.b(r9);
                kotlinx.coroutines.channels.d<IndexedValue<Object>> r10 = this.a;
                IndexedValue<Object> r4 = new IndexedValue(this.b, r7);
                r0.label = 1;
                if (r10.G(r4, r0) != r2) goto L19;
                return r2;
            L7:
                r0 = new CombineKt$combineInternal$2$1$1$emit$1(this, r8);
                goto L8
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(kotlinx.coroutines.flow.d<? extends T>[] r1, int r2, AtomicInteger r3, kotlinx.coroutines.channels.d<IndexedValue<Object>> r4, kotlin.coroutines.c<? super AnonymousClass1> r5) {
            this.$flows = r1;
            this.$i = r2;
            this.$nonClosed = r3;
            this.$resultChannel = r4;
            super(2, r5);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final kotlin.coroutines.c<Unit> create(@Nullable Object r7, @NotNull kotlin.coroutines.c<?> r8) {
            return new AnonymousClass1(this.$flows, this.$i, this.$nonClosed, this.$resultChannel, r8);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(g0 r1, kotlin.coroutines.c<? super Unit> r2) {
            return invoke2(r1, r2);
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull g0 r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
            return ((AnonymousClass1) create(r1, r2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r7) {
            Object r0 = kotlin.coroutines.intrinsics.a.d();
            int r1 = this.label;
            if (r1 == 0) goto L11;
            if (r1 != 1) goto L10;
            kotlin.n.b(r7);     // Catch: Throwable -> L7
        L15:
            if (this.$nonClosed.decrementAndGet() != 0) goto L19;
            kotlinx.coroutines.channels.o.a.a(this.$resultChannel, null, 1, null);
        L19:
            return Unit.a;
        L10:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L11:
            kotlin.n.b(r7);
            kotlinx.coroutines.flow.d[] r8 = this.$flows;     // Catch: Throwable -> L7
            int r2 = this.$i;     // Catch: Throwable -> L7
            kotlinx.coroutines.flow.d r9 = r8[r2];     // Catch: Throwable -> L7
            C27991 r4 = new C27991(this.$resultChannel, r2);     // Catch: Throwable -> L7
            this.label = 1;     // Catch: Throwable -> L7
            if (r9.a(r4, this) != r0) goto L15;
            return r0;
        L7:
            th = move-exception;
            if (this.$nonClosed.decrementAndGet() != 0) goto L23;
            kotlinx.coroutines.channels.o.a.a(this.$resultChannel, null, 1, null);
        L23:
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    CombineKt$combineInternal$2(kotlinx.coroutines.flow.d<? extends T>[] r1, Function0<T[]> r2, kotlin.jvm.functions.n<? super kotlinx.coroutines.flow.e<? super R>, ? super T[], ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r3, kotlinx.coroutines.flow.e<? super R> r4, kotlin.coroutines.c<? super CombineKt$combineInternal$2> r5) {
        this.$flows = r1;
        this.$arrayFactory = r2;
        this.$transform = r3;
        this.$this_combineInternal = r4;
        super(2, r5);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r8, @NotNull kotlin.coroutines.c<?> r9) {
        CombineKt$combineInternal$2 r6 = new CombineKt$combineInternal$2(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, r9);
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
        return ((CombineKt$combineInternal$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0134 -> B:20:0x00c7). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r24) {
        Object r1 = kotlin.coroutines.intrinsics.a.d();
        int r2 = this.label;
        int r3 = 0;
        int r5 = 2;
        if (r2 == 0) goto L12;
        if (r2 == 1) goto L11;
        if (r2 == 2) goto L10;
        if (r2 != 3) goto L9;
        int r4 = this.I$1;
        int r6 = this.I$0;
        byte[] r7 = (byte[]) this.L$2;
        kotlinx.coroutines.channels.d r8 = (kotlinx.coroutines.channels.d) this.L$1;
        Object[] r9 = (Object[]) this.L$0;
        kotlin.n.b(r24);
        int r13 = r6;
        Object[] r14 = r9;
        r3 = r4;
        byte[] r10 = r7;
        kotlinx.coroutines.channels.d r11 = r8;
        CombineKt$combineInternal$2 r12 = this;
    L45:
        r5 = 2;
    L20:
        byte r15 = (byte) (r3 + 1);
        r12.L$0 = r14;
        r12.L$1 = r11;
        r12.L$2 = r10;
        r12.I$0 = r13;
        r12.I$1 = r15;
        r12.label = 1;
        Object r16 = r11.v(r12);
        if (r16 != r1) goto L23;
        return r1;
    L23:
        CombineKt$combineInternal$2 r17 = r12;
        Object[] r18 = r14;
        kotlinx.coroutines.channels.d r19 = r11;
        int r20 = r15;
        int r21 = r13;
    L24:
        IndexedValue r110 = (IndexedValue) kotlinx.coroutines.channels.g.f(r16);
        if (r110 == null) goto L27;
    L28:
        int r111 = r110.a();
        Object r112 = r18[r111];
        r18[r111] = r110.b();
        if (r112 != n.b) goto L32;
        r21 = r21 - 1;
    L32:
        if (r10[r111] == r20) goto L35;
        r10[r111] = (byte) r20;
        r110 = (IndexedValue) kotlinx.coroutines.channels.g.f(r19.u());
        if (r110 != null) goto L28;
    L35:
        if (r21 != 0) goto L48;
        Object[] r113 = (Object[]) r17.$arrayFactory.invoke();
        if (r113 != null) goto L42;
        kotlin.jvm.functions.n<kotlinx.coroutines.flow.e<? super R>, T[], kotlin.coroutines.c<? super Unit>, Object> r114 = r17.$transform;
        Object r115 = r17.$this_combineInternal;
        r17.L$0 = r18;
        r17.L$1 = r19;
        r17.L$2 = r10;
        r17.I$0 = r21;
        r17.I$1 = r20;
        r17.label = r5;
        if (r114.invoke(r115, r18, r17) != r1) goto L41;
        return r1;
    L41:
        r13 = r21;
        r3 = r20;
        r11 = r19;
        r12 = r17;
        r14 = r18;
        goto L20
    L42:
        Object[] r22 = r18;
        kotlin.collections.j.j(r18, r113, 0, 0, 0, 14, null);
        kotlin.jvm.functions.n<kotlinx.coroutines.flow.e<? super R>, T[], kotlin.coroutines.c<? super Unit>, Object> r116 = r17.$transform;
        Object r117 = r17.$this_combineInternal;
        r17.L$0 = r22;
        r17.L$1 = r19;
        r17.L$2 = r10;
        r17.I$0 = r21;
        r17.I$1 = r20;
        r17.label = 3;
        if (r116.invoke(r117, r113, r17) != r1) goto L47;
        return r1;
    L47:
        r13 = r21;
        r14 = r22;
        r3 = r20;
        r11 = r19;
        r12 = r17;
        goto L45
    L48:
        r13 = r21;
        r14 = r18;
        r3 = r20;
        r11 = r19;
        r12 = r17;
        goto L45
    L27:
        return Unit.a;
    L9:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L10:
        int r23 = this.I$1;
        int r25 = this.I$0;
        byte[] r26 = (byte[]) this.L$2;
        kotlinx.coroutines.channels.d r27 = (kotlinx.coroutines.channels.d) this.L$1;
        Object[] r28 = (Object[]) this.L$0;
        kotlin.n.b(r24);
        r13 = r25;
        r14 = r28;
        r3 = r23;
        r10 = r26;
        r11 = r27;
        r12 = this;
        goto L20
    L11:
        int r29 = this.I$1;
        r21 = this.I$0;
        byte[] r30 = (byte[]) this.L$2;
        r19 = (kotlinx.coroutines.channels.d) this.L$1;
        Object[] r31 = (Object[]) this.L$0;
        kotlin.n.b(r24);
        r16 = ((kotlinx.coroutines.channels.g) r24).k();
        r18 = r31;
        r17 = this;
        r20 = r29;
        r10 = r30;
        goto L24
    L12:
        kotlin.n.b(r24);
        g0 r32 = (g0) this.L$0;
        r13 = this.$flows.length;
        if (r13 == 0) goto L15;
        r14 = new Object[r13];
        kotlin.collections.j.q(r14, n.b, 0, 0, 6, null);
        kotlinx.coroutines.channels.d r210 = kotlinx.coroutines.channels.f.b(r13, null, null, 6, null);
        AtomicInteger r118 = new AtomicInteger(r13);
        int r119 = 0;
    L17:
        if (r119 >= r13) goto L19;
        int r120 = r119;
        kotlinx.coroutines.g.d(r32, null, null, new AnonymousClass1(this.$flows, r120, r118, r210, null), 3, null);
        r119 = r120 + 1;
        r118 = r118;
        goto L17
    L19:
        r10 = new byte[r13];
        r12 = this;
        r11 = r210;
        goto L20
    L15:
        return Unit.a;
    }
}
