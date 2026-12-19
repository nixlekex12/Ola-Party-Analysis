package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class FlowKt__EmittersKt {
    public static final /* synthetic */ Object a(e r0, kotlin.jvm.functions.n r1, Throwable r2, kotlin.coroutines.c r3) {
        return c(r0, r1, r2, r3);
    }

    public static final void b(@NotNull e<?> r1) {
        if ((r1 instanceof u1) == true) goto L6;
        return;
    L6:
        throw ((u1) r1).a;
    }

    private static final <T> Object c(e<? super T> r4, kotlin.jvm.functions.n<? super e<? super T>, ? super Throwable, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r5, Throwable r6, kotlin.coroutines.c<? super Unit> r7) {
        if ((r7 instanceof FlowKt__EmittersKt$invokeSafely$1) == false) goto L7;
        FlowKt__EmittersKt$invokeSafely$1 r0 = (FlowKt__EmittersKt$invokeSafely$1) r7;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r8 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L16;
        if (r3 != 1) goto L15;
        r6 = (Throwable) r0.L$0;
        kotlin.n.b(r8);     // Catch: Throwable -> L22
    L20:
        return Unit.a;
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        kotlin.n.b(r8);
        r0.L$0 = r6;     // Catch: Throwable -> L22
        r0.label = 1;     // Catch: Throwable -> L22
        if (r5.invoke(r4, r6, r0) != r2) goto L20;
        return r2;
    L22:
        th = move-exception;
        if (r6 == null) goto L26;
        if (r6 == th) goto L26;
        kotlin.e.a(th, r6);
    L26:
        throw th;
    L7:
        r0 = new FlowKt__EmittersKt$invokeSafely$1(r7);
        goto L8
    }
}
