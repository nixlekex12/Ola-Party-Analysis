package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f1 {
    private final long a;

    @NotNull
    private final List<com.yy.appbase.recommend.bean.c> b;
    private long c;
    private boolean d;

    @NotNull
    private final g1 e;

    public f1(long r1) {
        this.a = r1;
        this.b = new ArrayList();
        this.e = new g1();
    }

    @NotNull
    public final List<com.yy.appbase.recommend.bean.c> a() {
        return this.b;
    }

    public final boolean b() {
        return this.d;
    }

    public final long c() {
        return this.c;
    }

    @NotNull
    public final g1 d() {
        return this.e;
    }

    public final long e() {
        return this.a;
    }

    public final boolean f() {
        if (this.b.isEmpty() == true) goto L5;
    L7:
        return false;
    L5:
        if (this.e.f() == false) goto L7;
        return true;
    }

    public final void g(boolean r1) {
        this.d = r1;
    }

    public final void h(long r1) {
        this.c = r1;
    }

    @NotNull
    public String toString() {
        return "TabBaseData(tabId=" + this.a + ", channelList=" + this.b + ", offset=" + this.c + ", hasMore=" + this.d + ", tabExtraData=" + this.e + ')';
    }
}
