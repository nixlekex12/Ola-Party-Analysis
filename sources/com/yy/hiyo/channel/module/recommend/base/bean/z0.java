package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class z0 implements com.yy.appbase.recommend.bean.o {

    @NotNull
    private final List<a1> a;

    @NotNull
    private final List<a1> b;
    private boolean c;
    private int d;

    public z0() {
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @NotNull
    public final List<a1> a() {
        return this.a;
    }

    @NotNull
    public final List<a1> b() {
        return this.b;
    }

    public final void c(int r1) {
        this.d = r1;
    }

    public final void d(boolean r1) {
        this.c = r1;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.d;
    }

    @NotNull
    public String toString() {
        return "Ranking(charmRanking=" + this.a + ", contributionRanking=" + this.b + ", pos=" + this.d + ')';
    }
}
