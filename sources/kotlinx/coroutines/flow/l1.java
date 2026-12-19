package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class l1 {

    @JvmField
    @NotNull
    public static final kotlinx.coroutines.internal.d0 a = null;

    static {
        a = new kotlinx.coroutines.internal.d0("NO_VALUE");
    }

    public static final /* synthetic */ Object a(Object[] r0, long r1) {
        return d(r0, r1);
    }

    public static final /* synthetic */ void b(Object[] r0, long r1, Object r3) {
        e(r0, r1, r3);
    }

    @NotNull
    public static final <T> d<T> c(@NotNull k1<? extends T> r1, @NotNull CoroutineContext r2, int r3, @NotNull BufferOverflow r4) {
        if (r3 == 0) goto L6;
        if (r3 == (-3)) goto L6;
    L9:
        return new kotlinx.coroutines.flow.internal.f(r1, r2, r3, r4);
    L6:
        if (r4 != BufferOverflow.SUSPEND) goto L9;
        return r1;
    }

    private static final Object d(Object[] r0, long r1) {
        return r0[(r0.length - 1) & ((int) r1)];
    }

    private static final void e(Object[] r0, long r1, Object r3) {
        r0[(r0.length - 1) & ((int) r1)] = r3;
    }
}
