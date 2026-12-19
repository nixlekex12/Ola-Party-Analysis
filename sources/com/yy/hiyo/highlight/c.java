package com.yy.hiyo.highlight;

import android.util.Log;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final c a = null;
    private static boolean b;

    static {
        a = new c();
    }

    private c() {
    }

    private final void c() {
        String r0 = Log.getStackTraceString(new Throwable());
        Intrinsics.checkNotNullExpressionValue(r0, "getStackTraceString(Throwable())");
        String[] r1 = p1.Y(r0, "at ");
        if (r1.length <= 5) goto L6;
        m.l("HightlightMonitor", "caller = " + r1[5], new Object[0]);
        return;
    }

    public final void a() {
        b = false;
    }

    public final boolean b() {
        if (b == false) goto L5;
        c();
        return true;
    L5:
        b = true;
        return false;
    }
}
