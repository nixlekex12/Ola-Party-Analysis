package kotlinx.coroutines.internal;

import kotlin.Result;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class k {
    private static final boolean a = false;

    static {
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L4
        Object r1 = Result.m826constructorimpl(Class.forName("android.os.Build"));     // Catch: Throwable -> L4
    L6:
        a = Result.m833isSuccessimpl(r1);
        return;
    L4:
        th = move-exception;
        Result.a r2 = Result.Companion;
        r1 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L6
    }

    public static final boolean a() {
        return a;
    }
}
