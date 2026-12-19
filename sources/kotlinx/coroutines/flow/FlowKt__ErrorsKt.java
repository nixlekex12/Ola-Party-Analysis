package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
final /* synthetic */ class FlowKt__ErrorsKt {
    @Nullable
    public static final <T> Object a(@NotNull d<? extends T> r4, @NotNull e<? super T> r5, @NotNull kotlin.coroutines.c<? super Throwable> r6) {
        if ((r6 instanceof FlowKt__ErrorsKt$catchImpl$1) == false) goto L7;
        FlowKt__ErrorsKt$catchImpl$1 r0 = (FlowKt__ErrorsKt$catchImpl$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        Ref$ObjectRef r8 = (Ref$ObjectRef) r0.L$0;
        kotlin.n.b(r7);     // Catch: Throwable -> L14
        return null;
    L14:
        th = th;
    L26:
        Throwable r9 = (Throwable) r8.element;
        if (c(th, r9) == false) goto L29;
    L38:
        throw th;
    L29:
        if (b(th, r0.getContext()) == true) goto L38;
        if (r9 != null) goto L33;
        return th;
    L33:
        if ((th instanceof CancellationException) == false) goto L36;
        kotlin.e.a(r9, th);
        throw r9;
    L36:
        kotlin.e.a(th, r9);
        throw th;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        Ref$ObjectRef r10 = new Ref$ObjectRef();
        e<? super Object> r11 = new FlowKt__ErrorsKt$catchImpl$2(r5, r10);     // Catch: Throwable -> L24
        r0.L$0 = r10;     // Catch: Throwable -> L24
        r0.label = 1;     // Catch: Throwable -> L24
        if (r4.a(r11, r0) != r2) goto L22;
        return r2;
    L22:
        return null;
    L24:
        th = th;
        r8 = r10;
    L7:
        r0 = new FlowKt__ErrorsKt$catchImpl$1(r6);
        goto L8
    }

    private static final boolean b(Throwable r1, CoroutineContext r2) {
        kotlinx.coroutines.l1 r3 = (kotlinx.coroutines.l1) r2.get(kotlinx.coroutines.l1.d8);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.isCancelled() == true) goto L8;
        return false;
    L8:
        return c(r1, r3.K());
    }

    private static final boolean c(Throwable r0, Throwable r1) {
        if (r1 != null) goto L4;
    L6:
        return false;
    L4:
        if (Intrinsics.c(r1, r0) == false) goto L6;
        return true;
    }
}
