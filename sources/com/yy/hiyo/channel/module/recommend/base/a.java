package com.yy.hiyo.channel.module.recommend.base;

import com.yy.base.utils.d1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final int a() {
        if (com.yy.base.g.f == true) goto L9;
        if (com.yy.base.env.m.b == 1) goto L7;
        return 250;
    L7:
        if (com.yy.base.env.m.c == true) goto L9;
        return 250;
    L9:
        return d1.l("videoUpAnimationTime", 250);
    }
}
