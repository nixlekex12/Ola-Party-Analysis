package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class r1 {

    @NotNull
    private static final kotlinx.coroutines.internal.d0 a = null;

    @NotNull
    private static final kotlinx.coroutines.internal.d0 b = null;

    static {
        a = new kotlinx.coroutines.internal.d0("NONE");
        b = new kotlinx.coroutines.internal.d0("PENDING");
    }

    @NotNull
    public static final <T> h1<T> a(T r1) {
        if (r1 != null) goto L6;
        r1 = (T) kotlinx.coroutines.flow.internal.n.a;
    L6:
        return new StateFlowImpl(r1);
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 b() {
        return a;
    }

    public static final /* synthetic */ kotlinx.coroutines.internal.d0 c() {
        return b;
    }

    @NotNull
    public static final <T> d<T> d(@NotNull q1<? extends T> r2, @NotNull CoroutineContext r3, int r4, @NotNull BufferOverflow r5) {
        boolean r0 = false;
        if (r4 >= 0) goto L5;
    L7:
        if (r0 == true) goto L11;
        if (r4 == (-2)) goto L11;
    L14:
        return l1.c(r2, r3, r4, r5);
    L11:
        if (r5 != BufferOverflow.DROP_OLDEST) goto L14;
        return r2;
    L5:
        if (r4 >= 2) goto L7;
        r0 = true;
        goto L7
    }
}
