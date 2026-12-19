package co.touchlab.stately.isolate;

import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class b implements f {
    private final ExecutorService a;

    public b() {
        this.a = com.yy.base.taskexecutor.hook.a.h("\u200bco.touchlab.stately.isolate.BackgroundStateRunner", "co.touchlab.stately.isolate.BackgroundStateRunner#<init>");
    }

    public static /* synthetic */ d b(Function0 r0) {
        return c(r0);
    }

    private static final d c(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$block");
        return new c(r1.invoke());
    L5:
        th = move-exception;
        return new g(th);
    }

    @Override // co.touchlab.stately.isolate.f
    public <R> R a(@NotNull final Function0<? extends R> r3) {
        Intrinsics.checkNotNullParameter(r3, "block");
        d r4 = (d) this.a.submit(new a(r3)).get();
        if ((r4 instanceof c) == false) goto L7;
        return (R) ((c) r4).a();
    L7:
        if ((r4 instanceof g) == false) goto L11;
        throw ((g) r4).a();
    L11:
        throw new NoWhenBranchMatchedException();
    }
}
