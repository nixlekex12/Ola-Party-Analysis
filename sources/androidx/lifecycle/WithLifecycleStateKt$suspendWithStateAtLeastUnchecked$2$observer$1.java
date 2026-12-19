package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 implements l {
    final /* synthetic */ Lifecycle.State a;
    final /* synthetic */ Lifecycle b;
    final /* synthetic */ kotlinx.coroutines.l<Object> c;
    final /* synthetic */ Function0<Object> d;

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NotNull n r2, @NotNull Lifecycle.Event r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3 != Lifecycle.Event.upTo(this.a)) goto L10;
        this.b.c(this);
        kotlinx.coroutines.l<Object> r4 = this.c;
        Function0<Object> r5 = this.d;
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L7
        Object r6 = Result.m826constructorimpl(r5.invoke());     // Catch: Throwable -> L7
    L13:
        r4.resumeWith(r6);
        return;
    L7:
        LifecycleDestroyedException th = th;
    L12:
        Result.a r1 = Result.Companion;
        r6 = Result.m826constructorimpl(kotlin.n.a(th));
        goto L13
    L10:
        if (r3 != Lifecycle.Event.ON_DESTROY) goto L17;
        this.b.c(this);
        r4 = this.c;
        th = new LifecycleDestroyedException();
        goto L12
    }
}
