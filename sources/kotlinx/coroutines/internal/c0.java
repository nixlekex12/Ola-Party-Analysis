package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class c0 {

    @NotNull
    private static final StackTraceElement a = null;
    private static final String b = null;
    private static final String c = null;

    static {
        a = new _COROUTINE.a().a();
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L5
        Object r1 = Result.m826constructorimpl(Class.forName("kotlin.coroutines.jvm.internal.BaseContinuationImpl").getCanonicalName());     // Catch: Throwable -> L5
    L8:
        if (Result.m829exceptionOrNullimpl(r1) == null) goto L11;
        r1 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
    L11:
        b = (String) r1;
        Object r2 = Result.m826constructorimpl(c0.class.getCanonicalName());     // Catch: Throwable -> L14
    L17:
        if (Result.m829exceptionOrNullimpl(r2) == null) goto L20;
        r2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
    L20:
        c = (String) r2;
        return;
    L14:
        th = move-exception;
        Result.a r3 = Result.Companion;
        r2 = Result.m826constructorimpl(kotlin.n.a(th));
    L5:
        th = move-exception;
        Result.a r4 = Result.Companion;
        r1 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L8
    }

    @NotNull
    public static final <E extends Throwable> E a(@NotNull E r0) {
        return r0;
    }
}
