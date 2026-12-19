package com.yy.hiyo.apm;

import com.yy.base.g;
import com.yy.base.utils.d1;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;
    private static final boolean b = false;

    static {
        a = new b();
        if (g.f == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        b = r0;
        return;
    L5:
        if (com.yy.base.utils.g.e() == true) goto L8;
        r0 = false;
        goto L9
    }

    private b() {
    }

    @JvmStatic
    public static final boolean a() {
        boolean r0 = d1.g("abtest_op_enable", false);
        if (b == false) goto L6;
        return true;
    L6:
        return r0;
    }
}
