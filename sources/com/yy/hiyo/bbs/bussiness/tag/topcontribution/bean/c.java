package com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    private int a;
    private int b;

    @NotNull
    private List<b> c;

    public c() {
        this.c = new ArrayList();
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    @NotNull
    public final List<b> c() {
        return this.c;
    }

    public final void d(int r1) {
        this.b = r1;
    }

    public final void e(int r1) {
        this.a = r1;
    }
}
