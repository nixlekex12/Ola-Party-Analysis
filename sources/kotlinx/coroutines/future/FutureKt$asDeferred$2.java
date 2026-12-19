package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u;

/* JADX INFO: loaded from: classes10.dex */
final class FutureKt$asDeferred$2 extends Lambda implements Function2<Object, Throwable, Object> {
    final /* synthetic */ u<Object> $result;

    FutureKt$asDeferred$2(u<Object> r1) {
        this.$result = r1;
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object r1, Throwable r2) {
        return invoke2(r1, r2);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Object r2, Throwable r3) {
        if (r3 != null) goto L4;
        boolean r4 = this.$result.p(r2);     // Catch: Throwable -> L16
    L14:
        return Boolean.valueOf(r4);
    L4:
        u<Object> r5 = this.$result;     // Catch: Throwable -> L16
        if ((r3 instanceof CompletionException) == false) goto L7;
        CompletionException r0 = (CompletionException) r3;     // Catch: Throwable -> L16
    L8:
        if (r0 == null) goto L13;
        Throwable r1 = a.a(r0);     // Catch: Throwable -> L16
        if (r1 == null) goto L13;
        r3 = r1;
    L13:
        r4 = r5.n(r3);     // Catch: Throwable -> L16
        goto L14
    L7:
        r0 = null;
    L16:
        th = move-exception;
        d0.a(EmptyCoroutineContext.INSTANCE, th);
        return Unit.a;
    }
}
