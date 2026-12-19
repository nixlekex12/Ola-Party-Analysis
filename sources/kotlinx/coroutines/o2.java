package kotlinx.coroutines;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class o2 {
    @Nullable
    public static final Object a(@NotNull kotlin.coroutines.c<? super Unit> r4) {
        CoroutineContext r0 = r4.getContext();
        o1.f(r0);
        kotlin.coroutines.c r1 = kotlin.coroutines.intrinsics.a.c(r4);
        if ((r1 instanceof kotlinx.coroutines.internal.h) == false) goto L5;
        kotlinx.coroutines.internal.h r2 = (kotlinx.coroutines.internal.h) r1;
    L6:
        if (r2 != null) goto L9;
        Object r3 = Unit.a;
    L19:
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L22;
        kotlin.coroutines.jvm.internal.e.c(r4);
    L22:
        if (r3 != kotlin.coroutines.intrinsics.a.d()) goto L25;
        return r3;
    L25:
        return Unit.a;
    L9:
        if (r2.d.d0(r0) == false) goto L11;
        r2.l(r0, Unit.a);
    L17:
        r3 = kotlin.coroutines.intrinsics.a.d();
        goto L19
    L11:
        n2 r5 = new n2();
        CoroutineContext r6 = r0.plus(r5);
        Unit r7 = Unit.a;
        r2.l(r6, r7);
        if (r5.b == false) goto L17;
        if (kotlinx.coroutines.internal.i.d(r2) == true) goto L17;
        r3 = r7;
        goto L19
    L5:
        r2 = null;
        goto L6
    }
}
