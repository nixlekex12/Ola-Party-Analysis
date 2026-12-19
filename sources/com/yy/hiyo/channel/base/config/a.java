package com.yy.hiyo.channel.base.config;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final List<Long> b = null;

    @NotNull
    private static final List<Long> c = null;

    @NotNull
    private static final List<Long> d = null;

    static {
        a = new a();
        ArrayList r0 = new ArrayList();
        long r1 = 0;
        long r3 = 0;
    L4:
        if (r3 >= 25) goto L6;
        r0.add(Long.valueOf(r3));
        r3 = r3 + 1;
        goto L4
    L6:
        b = r0;
        ArrayList r2 = new ArrayList();
        long r4 = 0;
    L8:
        if (r4 >= 31) goto L10;
        r2.add(Long.valueOf(r4));
        r4 = r4 + 1;
        goto L8
    L10:
        c = r2;
        ArrayList r5 = new ArrayList();
    L12:
        if (r1 >= 41) goto L14;
        r5.add(Long.valueOf(r1));
        r1 = r1 + 1;
        goto L12
    L14:
        d = r5;
    }

    private a() {
    }

    @NotNull
    public final List<Long> a() {
        return c;
    }

    @NotNull
    public final List<Long> b() {
        return b;
    }

    @NotNull
    public final List<Long> c() {
        return d;
    }
}
