package kotlinx.coroutines.internal;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class OnUndeliveredElementKt {
    @NotNull
    public static final <E> Function1<Throwable, Unit> a(@NotNull final Function1<? super E, Unit> r1, final E r2, @NotNull final CoroutineContext r3) {
        return new OnUndeliveredElementKt$bindCancellationFun$1(r1, r2, r3);
    }

    public static final <E> void b(@NotNull Function1<? super E, Unit> r1, E r2, @NotNull CoroutineContext r3) {
        UndeliveredElementException r4 = c(r1, r2, null);
        if (r4 == null) goto L6;
        kotlinx.coroutines.d0.a(r3, r4);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static final <E> UndeliveredElementException c(@NotNull Function1<? super E, Unit> r2, E r3, @Nullable UndeliveredElementException r4) {
        r2.invoke(r3);     // Catch: Throwable -> L4
    L9:
        return r4;
    L4:
        th = move-exception;
        if (r4 == null) goto L11;
        if (r4.getCause() == th) goto L11;
        kotlin.e.a(r4, th);
    L11:
        return new UndeliveredElementException("Exception in undelivered element handler for " + r3, th);
    }

    public static /* synthetic */ UndeliveredElementException d(Function1 r0, Object r1, UndeliveredElementException r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = null;
    L6:
        return c(r0, r1, r2);
    }
}
