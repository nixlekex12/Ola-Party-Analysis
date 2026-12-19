package com.yy.base.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    @NotNull
    public static final h0 a = null;
    private static boolean b;
    private static boolean c;
    private static boolean d;

    @Nullable
    private static Boolean e;
    private static boolean f;

    static {
        a = new h0();
        b = true;
        c = true;
        d = true;
        f = true;
    }

    private h0() {
    }

    public final boolean a() {
        return f;
    }

    public final boolean b() {
        return d;
    }

    public final boolean c() {
        if (e != null) goto L5;
        e = Boolean.valueOf(d1.g("image_load_monitor_stat_switch", true));
    L5:
        Boolean r0 = e;
        Intrinsics.e(r0);
        return r0.booleanValue();
    }

    public final void d(boolean r1) {
        f = r1;
    }

    public final void e(boolean r1) {
        b = r1;
    }

    public final void f(boolean r1) {
        d = r1;
    }

    public final void g(boolean r2) {
        e = Boolean.valueOf(r2);
        d1.u("image_load_monitor_stat_switch", r2);
    }

    public final void h(boolean r1) {
        c = r1;
    }
}
