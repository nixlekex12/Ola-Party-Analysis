package kotlinx.coroutines;

import kotlin.KotlinNothingValueException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class DelayKt {
    @Nullable
    public static final Object a(@NotNull kotlin.coroutines.c<?> r4) {
        if ((r4 instanceof DelayKt$awaitCancellation$1) == false) goto L7;
        DelayKt$awaitCancellation$1 r0 = (DelayKt$awaitCancellation$1) r4;
        int r1 = r0.label;
        if ((r1 & Integer.MIN_VALUE) == 0) goto L7;
        r0.label = r1 - Integer.MIN_VALUE;
    L8:
        Object r5 = r0.result;
        Object r2 = kotlin.coroutines.intrinsics.a.d();
        int r3 = r0.label;
        if (r3 == 0) goto L14;
        if (r3 != 1) goto L12;
        kotlin.n.b(r5);
    L20:
        throw new KotlinNothingValueException();
    L12:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        kotlin.n.b(r5);
        r0.label = 1;
        m r6 = new m(kotlin.coroutines.intrinsics.a.c(r0), 1);
        r6.B();
        Object r7 = r6.v();
        if (r7 != kotlin.coroutines.intrinsics.a.d()) goto L17;
        kotlin.coroutines.jvm.internal.e.c(r0);
    L17:
        if (r7 != r2) goto L20;
        return r2;
    L7:
        r0 = new DelayKt$awaitCancellation$1(r4);
        goto L8
    }

    @Nullable
    public static final Object b(long r4, @NotNull kotlin.coroutines.c<? super Unit> r6) {
        if (r4 <= 0) goto L5;
        m r0 = new m(kotlin.coroutines.intrinsics.a.c(r6), 1);
        r0.B();
        if (r4 >= Long.MAX_VALUE) goto L9;
        c(r0.getContext()).v(r4, r0);
    L9:
        Object r5 = r0.v();
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L13;
        kotlin.coroutines.jvm.internal.e.c(r6);
    L13:
        if (r5 != kotlin.coroutines.intrinsics.a.d()) goto L16;
        return r5;
    L16:
        return Unit.a;
    L5:
        return Unit.a;
    }

    @NotNull
    public static final n0 c(@NotNull CoroutineContext r1) {
        CoroutineContext.Element r2 = r1.get(kotlin.coroutines.d.b8);
        if ((r2 instanceof n0) == false) goto L5;
        n0 r3 = (n0) r2;
    L6:
        if (r3 == null) goto L8;
        return r3;
    L8:
        return k0.a();
    L5:
        r3 = null;
        goto L6
    }

    public static final long d(long r2) {
        if (kotlin.time.a.g(r2, kotlin.time.a.b.b()) > 0) goto L7;
        return 0;
    L7:
        return kotlin.ranges.l.d(kotlin.time.a.s(r2), 1);
    }
}
