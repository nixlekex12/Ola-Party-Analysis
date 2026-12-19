package com.yy.hiyo.gamelist.base.constants;

import com.yy.framework.core.u;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final b a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;

    @JvmField
    public static final int e = 0;

    @JvmField
    public static final int f = 0;

    @JvmField
    public static final int g = 0;

    @JvmField
    public static final int h = 0;

    static {
        b r0 = new b();
        a = r0;
        b = r0.a();
        c = r0.a();
        d = r0.a();
        e = r0.a();
        f = r0.a();
        g = r0.a();
        h = r0.a();
    }

    private b() {
    }

    private final int a() {
        return u.generateID();
    }

    public static final int b() {
        return c;
    }

    public static final int c() {
        return b;
    }
}
