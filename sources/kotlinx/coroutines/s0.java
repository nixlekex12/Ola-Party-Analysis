package kotlinx.coroutines;

import com.yy.base.coroutine.YYTaskDispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class s0 {

    @NotNull
    public static final s0 a = null;

    @NotNull
    private static final CoroutineDispatcher b = null;

    @NotNull
    private static final CoroutineDispatcher c = null;

    @NotNull
    private static final CoroutineDispatcher d = null;

    static {
        a = new s0();
        b = kotlinx.coroutines.scheduling.b.j;
        c = j2.c;
        d = kotlinx.coroutines.scheduling.a.d;
    }

    private s0() {
    }

    public static final CoroutineDispatcher a() {
        return YYTaskDispatchers.INSTANCE.getCPU();
    }

    public static final CoroutineDispatcher b() {
        return YYTaskDispatchers.INSTANCE.getIO();
    }

    @NotNull
    public static final v1 c() {
        return kotlinx.coroutines.internal.t.c;
    }
}
