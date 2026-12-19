package com.yy.hiyo.channel.module.recommend.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u0 implements com.yy.appbase.recommend.bean.o {
    private int a;

    public u0() {
    }

    public final void a(int r1) {
        this.a = r1;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "QuickJoin(pos=" + this.a + ')';
    }
}
