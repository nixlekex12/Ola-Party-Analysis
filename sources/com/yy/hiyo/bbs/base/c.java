package com.yy.hiyo.bbs.base;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @JvmField
    public static final int b = 0;

    @JvmField
    public static final int c = 0;

    @JvmField
    public static final int d = 0;

    static {
        c r0 = new c();
        a = r0;
        b = r0.a();
        c = r0.a();
        d = r0.a();
    }

    private c() {
    }

    private final int a() {
        return com.yy.framework.core.u.generateID();
    }
}
