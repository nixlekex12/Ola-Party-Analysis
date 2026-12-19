package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", l = {152}, m = "invokeSuspend")
final class ChannelFlowOperator$collectWithContextUndispatched$2<T> extends SuspendLambda implements Function2<kotlinx.coroutines.flow.e<? super T>, kotlin.coroutines.c<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ChannelFlowOperator<S, T> this$0;

    ChannelFlowOperator$collectWithContextUndispatched$2(ChannelFlowOperator<S, T> r1, kotlin.coroutines.c<? super ChannelFlowOperator$collectWithContextUndispatched$2> r2) {
        this.this$0 = r1;
        super(2, r2);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final kotlin.coroutines.c<Unit> create(@Nullable Object r3, @NotNull kotlin.coroutines.c<?> r4) {
        ChannelFlowOperator$collectWithContextUndispatched$2 r0 = new ChannelFlowOperator$collectWithContextUndispatched$2(this.this$0, r4);
        r0.L$0 = r3;
        return r0;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, kotlin.coroutines.c<? super Unit> r2) {
        return invoke((kotlinx.coroutines.flow.e) r1, r2);
    }

    @Nullable
    public final Object invoke(@NotNull kotlinx.coroutines.flow.e<? super T> r1, @Nullable kotlin.coroutines.c<? super Unit> r2) {
        return ((ChannelFlowOperator$collectWithContextUndispatched$2) create(r1, r2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.coroutines.c to kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2<T> for r3v1 'this'  kotlin.coroutines.c
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = r3.label;
        if (r1 == 0) goto L8;
        if (r1 != 1) goto L6;
        kotlin.n.b(r4);
    L11:
        kotlin.Unit r4 = kotlin.Unit.a;
        return r4;
    L6:
        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw r4;
    L8:
        kotlin.n.b(r4);
        java.lang.Object r4 = r3.L$0;
        kotlinx.coroutines.flow.e<? super T> r4 = (kotlinx.coroutines.flow.e) r4;
        kotlinx.coroutines.flow.internal.ChannelFlowOperator<S, T> r1 = r3.this$0;
        r3.label = 1;
        kotlinx.coroutines.flow.e<? super T> r4 = r4;
        kotlin.coroutines.c r3 = (kotlin.coroutines.c<? super kotlin.Unit>) r3;
        java.lang.Object r4 = r1.p(r4, r3);
        if (r4 != r0) goto L11;
        return r0;
    }
}
