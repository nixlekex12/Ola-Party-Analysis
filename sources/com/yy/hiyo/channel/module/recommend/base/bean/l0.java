package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l0 implements com.yy.appbase.recommend.bean.o {

    @NotNull
    private final List<k0> a;
    private int b;

    @NotNull
    public final List<k0> a() {
        return this.a;
    }

    @Override // com.yy.appbase.recommend.bean.o
    public int getPosition() {
        return this.b;
    }

    @NotNull
    public String toString() {
        return "NationList(nationBeans=" + this.a + ')';
    }
}
