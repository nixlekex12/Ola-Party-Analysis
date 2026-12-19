package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1", f = "Delay.kt", l = {210}, m = "invokeSuspend")
final class FlowKt__DelayKt$debounceInternal$1$values$1 extends SuspendLambda implements Function2<kotlinx.coroutines.channels.m<? super Object>, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ d<Object> $this_debounceInternal;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1$values$1$1, reason: invalid class name */
    static final class AnonymousClass1<T> implements e {
        final /* synthetic */ kotlinx.coroutines.channels.m<Object> a;

        AnonymousClass1(kotlinx.coroutines.channels.m<Object> r1) {
            this.a = r1;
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
        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public final Object emit(T r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
            if ((r6 instanceof FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) == false) goto L7;
            FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1 r0 = (FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1) r6;
            int r1 = r0.label;
            if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
            r0.label = r1 - Integer.MIN_VALUE;
        L8:
            Object r7 = r0.result;
            Object r2 = kotlin.coroutines.intrinsics.a.d();
            int r3 = r0.label;
            if (r3 == 0) goto L14;
            if (r3 != 1) goto L13;
            kotlin.n.b(r7);
        L21:
            return Unit.a;
        L13:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        L14:
            kotlin.n.b(r7);
            kotlinx.coroutines.channels.m<Object> r8 = this.a;
            if (r5 != null) goto L17;
            r5 = (T) kotlinx.coroutines.flow.internal.n.a;
        L17:
            r0.label = 1;
            if (r8.G(r5, r0) != r2) goto L21;
            return r2;
        L7:
            r0 = new FlowKt__DelayKt$debounceInternal$1$values$1$1$emit$1(this, r6);
            goto L8
        }
    }

    FlowKt__DelayKt$debounceInternal$1$values$1(d<Object> r1, kotlin.coroutines.c<? super FlowKt__DelayKt$debounceInternal$1$values$1> r2) {
        this.$this_debounceInternal = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        FlowKt__DelayKt$debounceInternal$1$values$1 r0 = new FlowKt__DelayKt$debounceInternal$1$values$1(this.$this_debounceInternal, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(kotlinx.coroutines.channels.m<? super Object> r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke2(r1, r2);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull kotlinx.coroutines.channels.m<Object> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((FlowKt__DelayKt$debounceInternal$1$values$1) create(r1, r2)).invokeSuspend(Unit.a);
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
        kotlinx.coroutines.channels.m r6 = (kotlinx.coroutines.channels.m) this.L$0;
        d<Object> r2 = this.$this_debounceInternal;
        AnonymousClass1 r3 = new AnonymousClass1(r6);
        this.label = 1;
        if (r2.a(r3, this) != r0) goto L12;
        return r0;
    }
}
