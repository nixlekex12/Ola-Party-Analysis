package kmm.com.hummer.im._internals.bridge;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class e implements a {

    @NotNull
    private final kmm.com.hummer.im._internals.shared.a a;

    public e(@NotNull kmm.com.hummer.im._internals.shared.a r2) {
        Intrinsics.checkNotNullParameter(r2, "executor");
        this.a = r2;
    }

    public static /* synthetic */ void d(i r0) {
        i(r0);
    }

    public static /* synthetic */ void e(i r0) {
        g(r0);
    }

    public static /* synthetic */ void f(i r0) {
        h(r0);
    }

    private static final void g(i r1) {
        Intrinsics.checkNotNullParameter(r1, "$runnable");
        r1.run();
    }

    private static final void h(i r1) {
        Intrinsics.checkNotNullParameter(r1, "$runnable");
        r1.run();
    }

    private static final void i(i r1) {
        Intrinsics.checkNotNullParameter(r1, "$runnable");
        r1.run();
    }

    @Override // kmm.com.hummer.im._internals.bridge.a
    public void a(long r3, @NotNull final i r5) {
        Intrinsics.checkNotNullParameter(r5, "runnable");
        this.a.b(r3, new d(r5));
    }

    @Override // kmm.com.hummer.im._internals.bridge.a
    public void b(@NotNull final i r3) {
        Intrinsics.checkNotNullParameter(r3, "runnable");
        this.a.d(new c(r3));
    }

    @Override // kmm.com.hummer.im._internals.bridge.a
    public void c(@NotNull final i r3) {
        Intrinsics.checkNotNullParameter(r3, "runnable");
        this.a.a(new b(r3));
    }
}
