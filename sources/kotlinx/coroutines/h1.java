package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes10.dex */
public final class h1 {
    public static final /* synthetic */ Object a(CoroutineContext r0, Function0 r1) {
        return b(r0, r1);
    }

    private static final <T> T b(CoroutineContext r1, Function0<? extends T> r2) {
        h2 r0 = new h2(o1.h(r1));     // Catch: InterruptedException -> L9
        r0.d();     // Catch: InterruptedException -> L9
        T r3 = r2.invoke();     // Catch: Throwable -> L6
        r0.a();     // Catch: InterruptedException -> L9
        return r3;
    L6:
        th = move-exception;
        r0.a();     // Catch: InterruptedException -> L9
        throw th;     // Catch: InterruptedException -> L9
    L9:
        e = move-exception;
        throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
    }
}
