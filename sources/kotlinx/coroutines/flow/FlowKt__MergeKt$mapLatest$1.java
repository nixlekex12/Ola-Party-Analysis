package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: Add missing generic type declarations: [R, T] */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {217, 217}, m = "invokeSuspend")
final class FlowKt__MergeKt$mapLatest$1<R, T> extends SuspendLambda implements kotlin.jvm.functions.n<e<? super R>, T, kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ Function2<T, kotlin.coroutines.c<? super R>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__MergeKt$mapLatest$1(Function2<? super T, ? super kotlin.coroutines.c<? super R>, ? extends Object> r1, kotlin.coroutines.c<? super FlowKt__MergeKt$mapLatest$1> r2) {
        this.$transform = r1;
        super(3, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Object r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke((e) r1, r2, r3);
    }

    @Nullable
    public final Object invoke(@NotNull e<? super R> r3, T r4, @Nullable kotlin.coroutines.c<? super Unit> r5) {
        FlowKt__MergeKt$mapLatest$1 r0 = new FlowKt__MergeKt$mapLatest$1(this.$transform, r5);
        r0.L$0 = r3;
        r0.L$1 = r4;
        return r0.invokeSuspend(Unit.a);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1<R, T> for r5v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = r5.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L7;
        kotlin.n.b(r6);
    L16:
        kotlin.Unit r6 = kotlin.Unit.a;
        return r6;
    L7:
        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw r6;
    L9:
        java.lang.Object r1 = r5.L$0;
        kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.e) r1;
        kotlin.n.b(r6);
        kotlinx.coroutines.flow.e r1 = r1;
    L13:
        r5.L$0 = null;
        r5.label = 2;
        java.lang.Object r6 = r1.emit(r6, r5);
        if (r6 != r0) goto L16;
        return r0;
    L10:
        kotlin.n.b(r6);
        java.lang.Object r6 = r5.L$0;
        kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.e) r6;
        java.lang.Object r6 = r5.L$1;
        kotlin.jvm.functions.Function2<T, kotlin.coroutines.c<? super R>, java.lang.Object> r4 = r5.$transform;
        r5.L$0 = r1;
        r5.label = 1;
        T r6 = (T) r6;
        java.lang.Object r5 = (kotlin.coroutines.c<? super R>) r5;
        r6 = r4.invoke(r6, r5);
        r1 = r1;
        if (r6 != r0) goto L13;
        return r0;
    }
}
