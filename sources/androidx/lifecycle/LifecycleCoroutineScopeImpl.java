package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class LifecycleCoroutineScopeImpl extends j implements l {

    @NotNull
    private final Lifecycle a;

    @NotNull
    private final CoroutineContext b;

    @Override // kotlinx.coroutines.g0
    @NotNull
    public CoroutineContext F() {
        return this.b;
    }

    @Override // androidx.lifecycle.j
    @NotNull
    public Lifecycle a() {
        return this.a;
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NotNull n r2, @NotNull Lifecycle.Event r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "event");
        if (a().b().compareTo(Lifecycle.State.DESTROYED) > 0) goto L6;
        a().c(this);
        o1.d(F(), null, 1, null);
        return;
    }
}
