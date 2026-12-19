package com.yy.hiyo.aab;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    @NotNull
    public final View a(@NotNull Context r2, int r3, @Nullable ViewGroup r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        if (r4 == null) goto L5;
        boolean r0 = true;
    L7:
        return b(r2, r3, r4, r0);
    L5:
        r0 = false;
        goto L7
    }

    @NotNull
    public final View b(@NotNull Context r2, int r3, @Nullable ViewGroup r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        View r6 = LayoutInflater.from(r2).inflate(r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "from(context).inflate(resId, root, attachToRoot)");
        return r6;
    }

    @NotNull
    public final Context c() {
        Context r0 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r0, "sApplicationContext");
        return r0;
    }

    @NotNull
    public final Context d(boolean r1, boolean r2) {
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        return r3;
    }
}
