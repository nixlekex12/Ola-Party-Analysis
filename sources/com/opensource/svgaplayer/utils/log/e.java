package com.opensource.svgaplayer.utils.log;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    @NotNull
    public static final e a = null;

    @Nullable
    private static b b;
    private static boolean c;

    static {
        a = new e();
        b = new a();
        c = true;
    }

    private e() {
    }

    @JvmStatic
    public static final boolean c() {
        if (com.opensource.svgaplayer.d.l() == true) goto L5;
    L7:
        return false;
    L5:
        if (d() == false) goto L7;
        return true;
    }

    @JvmStatic
    public static final boolean d() {
        return c;
    }

    @Nullable
    public final b a() {
        return b;
    }

    @NotNull
    public final e b(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "logImp");
        b = r2;
        return this;
    }

    @NotNull
    public final e e(boolean r1) {
        c = r1;
        return this;
    }
}
