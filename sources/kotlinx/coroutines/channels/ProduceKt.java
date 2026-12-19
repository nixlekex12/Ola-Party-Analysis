package kotlinx.coroutines.channels;

import kotlin.BuilderInference;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ProduceKt {
    @Nullable
    public static final Object a(@NotNull m<?> r4, @NotNull Function0<Unit> r5, @NotNull kotlin.coroutines.c<? super Unit> r6) {
        if ((r6 instanceof ProduceKt$awaitClose$1) == false) goto L7;
        ProduceKt$awaitClose$1 r0 = (ProduceKt$awaitClose$1) r6;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r7 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L18;
        if (r3 != 1) goto L17;
        r5 = (Function0) r0.L$1;
        m r8 = (m) r0.L$0;
        kotlin.n.b(r7);     // Catch: Throwable -> L14
    L28:
        r5.invoke();
        return Unit.a;
    L17:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L18:
        kotlin.n.b(r7);
        if (r0.getContext().get(l1.d8) != r4) goto L21;
        boolean r9 = true;
    L22:
        if (r9 == false) goto L33;
        r0.L$0 = r4;     // Catch: Throwable -> L14
        r0.L$1 = r5;     // Catch: Throwable -> L14
        r0.label = 1;     // Catch: Throwable -> L14
        final kotlinx.coroutines.m r10 = new kotlinx.coroutines.m(kotlin.coroutines.intrinsics.a.c(r0), 1);     // Catch: Throwable -> L14
        r10.B();     // Catch: Throwable -> L14
        r4.q(new ProduceKt$awaitClose$4$1(r10));     // Catch: Throwable -> L14
        Object r11 = r10.v();     // Catch: Throwable -> L14
        if (r11 != kotlin.coroutines.intrinsics.a.d()) goto L26;
        kotlin.coroutines.jvm.internal.e.c(r0);     // Catch: Throwable -> L14
    L26:
        if (r11 != r2) goto L28;
        return r2;
    L33:
        throw new IllegalStateException("awaitClose() can only be invoked from the producer context".toString());
    L21:
        r9 = false;
    L14:
        th = move-exception;
        r5.invoke();
        throw th;
    L7:
        r0 = new ProduceKt$awaitClose$1(r6);
        goto L8
    }

    @ExperimentalCoroutinesApi
    @NotNull
    public static final <E> ReceiveChannel<E> b(@NotNull g0 r7, @NotNull CoroutineContext r8, int r9, @BuilderInference @NotNull Function2<? super m<? super E>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r10) {
        return c(r7, r8, r9, BufferOverflow.SUSPEND, CoroutineStart.DEFAULT, null, r10);
    }

    @NotNull
    public static final <E> ReceiveChannel<E> c(@NotNull g0 r2, @NotNull CoroutineContext r3, int r4, @NotNull BufferOverflow r5, @NotNull CoroutineStart r6, @Nullable Function1<? super Throwable, Unit> r7, @BuilderInference @NotNull Function2<? super m<? super E>, ? super kotlin.coroutines.c<? super Unit>, ? extends Object> r8) {
        d r9 = f.b(r4, r5, null, 4, null);
        l r10 = new l(CoroutineContextKt.e(r2, r3), r9);
        if (r7 == null) goto L5;
        r10.j(r7);
    L5:
        r10.a1(r6, r10, r8);
        return r10;
    }

    public static /* synthetic */ ReceiveChannel d(g0 r0, CoroutineContext r1, int r2, Function2 r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = EmptyCoroutineContext.INSTANCE;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = 0;
    L9:
        return b(r0, r1, r2, r3);
    }

    public static /* synthetic */ ReceiveChannel e(g0 r7, CoroutineContext r8, int r9, BufferOverflow r10, CoroutineStart r11, Function1 r12, Function2 r13, int r14, Object r15) {
        if ((r14 & 1) == 0) goto L5;
        r8 = EmptyCoroutineContext.INSTANCE;
    L5:
        CoroutineContext r1 = r8;
        if ((r14 & 2) == 0) goto L8;
        int r2 = 0;
    L10:
        if ((r14 & 4) == 0) goto L12;
        r10 = BufferOverflow.SUSPEND;
    L12:
        BufferOverflow r3 = r10;
        if ((r14 & 8) == 0) goto L15;
        r11 = CoroutineStart.DEFAULT;
    L15:
        CoroutineStart r4 = r11;
        if ((r14 & 16) == 0) goto L19;
        r12 = null;
    L19:
        return c(r7, r1, r2, r3, r4, r12, r13);
    L8:
        r2 = r9;
        goto L10
    }
}
