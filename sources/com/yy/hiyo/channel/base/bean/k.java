package com.yy.hiyo.channel.base.bean;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class k {
    private long a;
    private int b;

    public k() {
        this.a = 3;
        this.b = -1;
    }

    public final int a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final void c(int r1) {
        this.b = r1;
    }

    public final void d(long r1) {
        this.a = r1;
    }

    @NotNull
    public String toString() {
        return "ChannelConfigBean(groupSendVideoMsgDay=" + this.a + " enableNotShowInPublic=" + this.b + ')';
    }
}
