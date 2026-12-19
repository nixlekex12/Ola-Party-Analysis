package com.yy.base.coroutine;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class LifecycleCoroutineScopeImpl extends b implements l {

    @NotNull
    private final Lifecycle a;

    @NotNull
    private final CoroutineContext b;

    public LifecycleCoroutineScopeImpl(@NotNull Lifecycle r2, @NotNull CoroutineContext r3) {
        Intrinsics.checkNotNullParameter(r2, "lifecycle");
        Intrinsics.checkNotNullParameter(r3, "coroutineContext");
        this.a = r2;
        this.b = r3;
        if (r2.b() != Lifecycle.State.DESTROYED) goto L5;
        a.a().remove(r2);
        o1.d(F(), null, 1, null);
        return;
    L5:
        r2.a(this);
    }

    @Override // kotlinx.coroutines.g0
    @NotNull
    public CoroutineContext F() {
        return this.b;
    }

    @Override // androidx.lifecycle.l
    public void onStateChanged(@NotNull n r2, @NotNull Lifecycle.Event r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "event");
        if (this.a.b().compareTo(Lifecycle.State.DESTROYED) > 0) goto L6;
        this.a.c(this);
        a.a().remove(this.a);
        o1.d(F(), null, 1, null);
        return;
    }
}
