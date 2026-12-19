package com.yy.appbase.push;

import android.content.Context;
import android.content.SharedPreferences;
import com.yy.base.utils.g1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y {

    @NotNull
    public static final y a = null;

    @Nullable
    private static SharedPreferences b;

    static {
        a = new y();
    }

    private y() {
    }

    @NotNull
    public static final SharedPreferences a() {
        if (b != null) goto L5;
        g1 r0 = g1.a;
        Context r1 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r1, "sApplicationContext");
        b = r0.e(r1, "push", 0);
    L5:
        SharedPreferences r2 = b;
        Intrinsics.f(r2, "null cannot be cast to non-null type android.content.SharedPreferences");
        return r2;
    }
}
