package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2", f = "Zip.kt", l = {333, 262}, m = "invokeSuspend")
@SourceDebugExtension
public final class FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2 extends SuspendLambda implements kotlin.jvm.functions.n<e<Object>, Object[], kotlin.coroutines.c<? super Unit>, Object> {
    final /* synthetic */ kotlin.jvm.functions.q $transform$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2(kotlin.coroutines.c r1, kotlin.jvm.functions.q r2) {
        this.$transform$inlined = r2;
        super(3, r1);
    }

    @Override // kotlin.jvm.functions.n
    public /* bridge */ /* synthetic */ Object invoke(e<Object> r1, Object[] r2, kotlin.coroutines.c<? super Unit> r3) {
        return invoke2(r1, r2, r3);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull e<Object> r3, @NotNull Object[] r4, @Nullable kotlin.coroutines.c<? super Unit> r5) {
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2 r0 = new FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$3$2(r5, this.$transform$inlined);
        r0.L$0 = r3;
        r0.L$1 = r4;
        return r0.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object r12) {
        Object r0 = kotlin.coroutines.intrinsics.a.d();
        int r1 = this.label;
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L9;
        if (r1 != 2) goto L8;
        kotlin.n.b(r12);
    L17:
        return Unit.a;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        e r2 = (e) this.L$0;
        kotlin.n.b(r12);
    L13:
        this.L$0 = null;
        this.label = 2;
        if (r2.emit(r12, this) != r0) goto L17;
        return r0;
    L10:
        kotlin.n.b(r12);
        r2 = (e) this.L$0;
        Object[] r13 = (Object[]) this.L$1;
        kotlin.jvm.functions.q r4 = this.$transform$inlined;
        Object r5 = r13[0];
        Object r6 = r13[1];
        Object r7 = r13[2];
        Object r8 = r13[3];
        Object r9 = r13[4];
        this.L$0 = r2;
        this.label = 1;
        kotlin.jvm.internal.u.c(6);
        r12 = r4.invoke(r5, r6, r7, r8, r9, this);
        kotlin.jvm.internal.u.c(7);
        if (r12 != r0) goto L13;
        return r0;
    }
}
