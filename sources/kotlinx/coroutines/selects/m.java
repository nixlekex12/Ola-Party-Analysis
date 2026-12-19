package kotlinx.coroutines.selects;

import kotlin.Result;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes10.dex */
public final class m {
    public static final /* synthetic */ void a(kotlinx.coroutines.l r0, Object r1) {
        c(r0, r1);
    }

    public static final /* synthetic */ void b(kotlinx.coroutines.l r0, Throwable r1) {
        d(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> void c(kotlinx.coroutines.l<? super T> r2, T r3) {
        CoroutineDispatcher r0 = (CoroutineDispatcher) r2.getContext().get(CoroutineDispatcher.b);
        if (r0 == null) goto L5;
        r2.D(r0, r3);
        return;
    L5:
        r2.resumeWith(Result.m826constructorimpl(r3));
    }

    private static final void d(kotlinx.coroutines.l<?> r2, Throwable r3) {
        CoroutineDispatcher r0 = (CoroutineDispatcher) r2.getContext().get(CoroutineDispatcher.b);
        if (r0 == null) goto L5;
        r2.f(r0, r3);
        return;
    L5:
        Result.a r1 = Result.Companion;
        r2.resumeWith(Result.m826constructorimpl(kotlin.n.a(r3)));
    }
}
