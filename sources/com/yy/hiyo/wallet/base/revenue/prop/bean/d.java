package com.yy.hiyo.wallet.base.revenue.prop.bean;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final String e;
    public final long f;
    public final String g;
    public final c h;
    public String i;

    public d(int r1, int r2, int r3, long r4, String r6, long r7, String r9, c r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r6;
        this.f = r7;
        this.g = r9;
        this.h = r10;
    }

    public String toString() {
        return "SendGiftRes{channelId=" + this.a + ", propsId=" + this.b + ", count=" + this.c + ", senderUid=" + this.d + ", receiverUid=" + this.f + ", expand=" + this.h + '}';
    }
}
