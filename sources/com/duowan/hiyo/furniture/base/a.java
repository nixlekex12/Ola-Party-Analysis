package com.duowan.hiyo.furniture.base;

import com.yy.framework.core.u;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = null;
    private static final int b = 0;
    private static final int c = 0;
    private static final int d = 0;

    static {
        a = new a();
        b = u.generateID();
        c = u.generateID();
        d = u.generateID();
    }

    private a() {
    }

    public final int a() {
        return c;
    }

    public final int b() {
        return d;
    }

    public final int c() {
        return b;
    }
}
