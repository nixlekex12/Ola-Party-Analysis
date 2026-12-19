package com.yy.im.protocol;

import ikxd.msg.Uri;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    private long a;
    private String b;
    private Uri c;
    private String d;
    private String e;

    public a() {
    }

    public String a() {
        return this.b;
    }

    public long b() {
        return this.a;
    }

    public String c() {
        return this.d;
    }

    public Uri d() {
        return this.c;
    }

    public String e() {
        return this.e;
    }

    public void f(long r1) {
        this.a = r1;
    }

    public void g(String r1) {
        this.b = r1;
    }

    public void h(String r1) {
        this.d = r1;
    }

    public void i(Uri r1) {
        this.c = r1;
    }

    public void j(String r1) {
        this.e = r1;
    }

    public String toString() {
        return "MsgRequestResult{sendTime=" + this.a + ", msgSeq='" + this.b + "'}";
    }
}
