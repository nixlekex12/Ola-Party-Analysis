package com.yy.hiyo.channel.base.bean;

/* JADX INFO: loaded from: classes6.dex */
public class j {
    public final String a;
    public final long b;
    public long c;

    public j(String r1, long r2) {
        this.a = r1;
        this.b = r2;
    }

    public String toString() {
        return "ChannelBannedData{cid='" + this.a + "', reason=" + this.b + ", bannedTime=" + this.c + '}';
    }
}
