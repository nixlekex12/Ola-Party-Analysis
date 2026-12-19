package androidx.lifecycle;

import androidx.annotation.MainThread;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.l1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
@MainThread
public final class LifecycleController {

    @NotNull
    private final Lifecycle a;

    @NotNull
    private final Lifecycle.State b;

    @NotNull
    private final e c;

    @NotNull
    private final l d;

    public LifecycleController(@NotNull Lifecycle r2, @NotNull Lifecycle.State r3, @NotNull e r4, @NotNull final l1 r5) {
        Intrinsics.checkNotNullParameter(r2, "lifecycle");
        Intrinsics.checkNotNullParameter(r3, "minState");
        Intrinsics.checkNotNullParameter(r4, "dispatchQueue");
        Intrinsics.checkNotNullParameter(r5, "parentJob");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        l r6 = new LifecycleController$observer$1(this, r5);
        this.d = r6;
        if (r2.b() != Lifecycle.State.DESTROYED) goto L5;
        l1.a.a(r5, null, 1, null);
        c();
        return;
    L5:
        r2.a(r6);
    }

    public static final /* synthetic */ e a(LifecycleController r0) {
        return r0.c;
    }

    public static final /* synthetic */ Lifecycle.State b(LifecycleController r0) {
        return r0.b;
    }

    @MainThread
    public final void c() {
        this.a.c(this.d);
        this.c.f();
    }
}
