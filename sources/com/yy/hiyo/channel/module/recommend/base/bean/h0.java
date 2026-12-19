package com.yy.hiyo.channel.module.recommend.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h0 extends n {
    private final long j;
    private long k;

    public h0(long r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public final long q() {
        return this.k;
    }

    public final void r(long r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "MultiPlayerVideoEntrance(id=" + c() + ",channels=" + a() + ",pos=" + e() + ",playerNum=" + this.k + ')';
    }
}
