package com.yy.hiyo.channel.module.recommend.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k1 extends n {
    private final long j;

    public k1(long r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "UnknownGroup(id=" + c() + ')';
    }
}
