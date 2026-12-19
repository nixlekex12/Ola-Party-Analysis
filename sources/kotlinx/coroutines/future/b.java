package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.n;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class b<T> implements BiFunction<T, Throwable, Unit> {

    @JvmField
    @Nullable
    public volatile kotlin.coroutines.c<? super T> cont;

    public void a(@Nullable T r2, @Nullable Throwable r3) {
        kotlin.coroutines.c<? super T> r0 = this.cont;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 != null) goto L8;
    L6:
        r0.resumeWith(Result.m826constructorimpl(r2));
        return;
    L8:
        if ((r3 instanceof CompletionException) == false) goto L10;
        CompletionException r4 = (CompletionException) r3;
    L11:
        if (r4 == null) goto L16;
        Throwable r5 = a.a(r4);
        if (r5 == null) goto L16;
        r3 = r5;
    L16:
        Result.a r6 = Result.Companion;
        r2 = (T) n.a(r3);
        goto L6
    L10:
        r4 = null;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ Unit apply(Object r1, Throwable r2) {
        a(r1, r2);
        return Unit.a;
    }
}
