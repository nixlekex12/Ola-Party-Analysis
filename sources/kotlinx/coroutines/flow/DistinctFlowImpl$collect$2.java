package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class DistinctFlowImpl$collect$2<T> implements e {
    final /* synthetic */ DistinctFlowImpl<T> a;
    final /* synthetic */ Ref$ObjectRef<Object> b;
    final /* synthetic */ e<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    DistinctFlowImpl$collect$2(DistinctFlowImpl<T> r1, Ref$ObjectRef<Object> r2, e<? super T> r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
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
    public final Object emit(T r6, @NotNull kotlin.coroutines.c<? super Unit> r7) {
        if ((r7 instanceof DistinctFlowImpl$collect$2$emit$1) == false) goto L7;
        DistinctFlowImpl$collect$2$emit$1 r0 = (DistinctFlowImpl$collect$2$emit$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        kotlin.n.b(r8);
    L25:
        return Unit.a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r8);
        T r9 = (T) this.a.b.invoke(r6);
        Object r4 = this.b.element;
        if (r4 != kotlinx.coroutines.flow.internal.n.a) goto L17;
    L21:
        this.b.element = r9;
        e<T> r10 = this.c;
        r0.label = 1;
        if (r10.emit(r6, r0) != r2) goto L25;
        return r2;
    L17:
        if (this.a.c.invoke(r4, r9).booleanValue() == false) goto L21;
        return Unit.a;
    L7:
        r0 = new DistinctFlowImpl$collect$2$emit$1(this, r7);
        goto L8
    }
}
