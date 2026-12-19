package com.yy.hiyo.im.base;

/* JADX INFO: loaded from: classes8.dex */
public class s {
    public String a;
    public String b;
    public long c;

    public s(String r1, String r2, long r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public String toString() {
        return "SendImMsgRes{seq='" + this.a + "', serverSeq='" + this.b + "', sendTime=" + this.c + '}';
    }
}
