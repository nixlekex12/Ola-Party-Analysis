package com.yy.base.coroutine;

import androidx.annotation.UiThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.s0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    private static final HashMap<Lifecycle, b> a = null;

    static {
        a = new HashMap();
    }

    public static final /* synthetic */ HashMap a() {
        return a;
    }

    @UiThread
    @NotNull
    public static final b b(@NotNull Lifecycle r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        HashMap<Lifecycle, b> r0 = a;
        b r1 = r0.get(r4);
        if (r1 != null) goto L6;
        LifecycleCoroutineScopeImpl r2 = new LifecycleCoroutineScopeImpl(r4, e2.b(null, 1, null).plus(s0.c().f0()));
        r0.put(r4, r2);
        return r2;
    L6:
        return r1;
    }

    @NotNull
    public static final b c(@NotNull n r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Lifecycle r2 = r1.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(r2, "lifecycle");
        return b(r2);
    }
}
