package kotlinx.coroutines.internal;

import java.util.Iterator;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g {
    public static final void a(@NotNull CoroutineContext r2, @NotNull Throwable r3) {
        Iterator<kotlinx.coroutines.c0> r0 = f.a().iterator();
    L4:
        if (r0.hasNext() == true) goto L17;
        kotlin.e.a(r3, new DiagnosticCoroutineContextException(r2));     // Catch: Throwable -> L14
    L12:
        f.b(r3);
        return;
    L17:
        r0.next().s(r2, r3);     // Catch: Throwable -> L8 ExceptionSuccessfullyProcessed -> L10
    L10:
        return;
    L8:
        th = move-exception;
        f.b(kotlinx.coroutines.d0.b(r3, th));
        goto L4
    }
}
