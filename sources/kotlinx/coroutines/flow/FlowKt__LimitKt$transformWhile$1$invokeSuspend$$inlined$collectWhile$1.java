package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 implements e<Object> {
    final /* synthetic */ kotlin.jvm.functions.n a;
    final /* synthetic */ e b;

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1$1, reason: invalid class name */
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1", f = "Limit.kt", l = {142}, m = "emit")
    @SourceDebugExtension
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 this$0;

        public AnonymousClass1(FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 r1, kotlin.coroutines.c r2) {
            this.this$0 = r1;
            super(r2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object r2) {
            this.result = r2;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.emit(null, this);
        }
    }

    public FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1(kotlin.jvm.functions.n r1, e r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // kotlinx.coroutines.flow.e
    @Nullable
    public Object emit(Object r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof AnonymousClass1) == false) goto L7;
        AnonymousClass1 r0 = (AnonymousClass1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L13;
        FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1 r8 = (FlowKt__LimitKt$transformWhile$1$invokeSuspend$$inlined$collectWhile$1) r0.L$0;
        kotlin.n.b(r7);
    L19:
        if (((Boolean) r7).booleanValue() == false) goto L23;
        return Unit.a;
    L23:
        throw new AbortFlowException(r8);
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r7);
        kotlin.jvm.functions.n r9 = this.a;
        e r4 = this.b;
        r0.L$0 = this;
        r0.label = 1;
        kotlin.jvm.internal.u.c(6);
        r7 = r9.invoke(r4, r5, r0);
        kotlin.jvm.internal.u.c(7);
        if (r7 != r2) goto L17;
        return r2;
    L17:
        r8 = this;
    L7:
        r0 = new AnonymousClass1(this, r6);
        goto L8
    }
}
