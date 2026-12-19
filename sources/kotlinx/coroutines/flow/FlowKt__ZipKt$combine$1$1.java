package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {33, 33}, m = "invokeSuspend")
final class FlowKt__ZipKt$combine$1$1 extends SuspendLambda implements kotlin.jvm.functions.n<e<Object>, Object[], kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ kotlin.jvm.functions.n<Object, Object, kotlin.coroutines.c<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: Multi-variable type inference failed */
    FlowKt__ZipKt$combine$1$1(kotlin.jvm.functions.n<Object, Object, ? super kotlin.coroutines.c<Object>, ? extends Object> r1, kotlin.coroutines.c<? super FlowKt__ZipKt$combine$1$1> r2) {
        this.$transform = r1;
        super(3, r2);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(e<Object> r1, Object[] r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e<Object> r3, @NotNull Object[] r4, @Nullable kotlin.coroutines.c<? super Unit> r5) {
        FlowKt__ZipKt$combine$1$1 r0 = new FlowKt__ZipKt$combine$1$1(this.$transform, r5);
        r0.L$0 = r3;
        r0.L$1 = r4;
        return r0.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r7) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        kotlin.n.b(r7);
    L17:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        e r2 = (e) this.L$0;
        kotlin.n.b(r7);
    L13:
        this.L$0 = null;
        this.label = 2;
        if (r2.emit(r7, this) != r0) goto L17;
        return r0;
    L10:
        kotlin.n.b(r7);
        r2 = (e) this.L$0;
        Object[] r8 = (Object[]) this.L$1;
        kotlin.jvm.functions.n<Object, Object, kotlin.coroutines.c<Object>, Object> r4 = this.$transform;
        Object r5 = r8[0];
        Object r9 = r8[1];
        this.L$0 = r2;
        this.label = 1;
        r7 = r4.invoke(r5, r9, this);
        if (r7 != r0) goto L13;
        return r0;
    }
}
