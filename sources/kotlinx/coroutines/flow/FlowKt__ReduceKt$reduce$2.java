package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class FlowKt__ReduceKt$reduce$2<T> implements e {
    final /* synthetic */ Ref$ObjectRef<Object> a;
    final /* synthetic */ kotlin.jvm.functions.n<S, T, kotlin.coroutines.c<? super S>, Object> b;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ReduceKt$reduce$2(Ref$ObjectRef<Object> r1, kotlin.jvm.functions.n<? super S, ? super T, ? super kotlin.coroutines.c<? super S>, ? extends Object> r2) {
        this.a = r1;
        this.b = r2;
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
    public final Object emit(T r7, @NotNull kotlin.coroutines.c<? super Unit> r8) {
        if ((r8 instanceof FlowKt__ReduceKt$reduce$2$emit$1) == false) goto L7;
        FlowKt__ReduceKt$reduce$2$emit$1 r0 = (FlowKt__ReduceKt$reduce$2$emit$1) r8;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r9 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        Ref$ObjectRef<Object> r10 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r9);
    L20:
        Object r5 = r9;
        Ref$ObjectRef<Object> r11 = r10;
        r7 = (T) r5;
    L21:
        r11.element = r7;
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r9);
        r11 = this.a;
        Object r4 = r11.element;
        if (r4 == kotlinx.coroutines.flow.internal.n.a) goto L21;
        kotlin.jvm.functions.n<S, T, kotlin.coroutines.c<? super S>, Object> r6 = this.b;
        r0.L$0 = r11;
        r0.label = 1;
        Object r12 = r6.invoke((S) r4, r7, r0);
        if (r12 != r2) goto L19;
        return r2;
    L19:
        r9 = r12;
        r10 = r11;
    L7:
        r0 = new FlowKt__ReduceKt$reduce$2$emit$1(this, r8);
        goto L8
    }
}
