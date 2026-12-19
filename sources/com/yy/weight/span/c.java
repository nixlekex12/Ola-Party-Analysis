package com.yy.weight.span;

/* JADX INFO: loaded from: classes10.dex */
public class c {
    private int a;
    private int b;
    private int c;

    public c() {
    }

    public static c f() {
        return new c();
    }

    public static c g(int r1) {
        return f().e(r1);
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public c d(int r1) {
        this.a = r1;
        return this;
    }

    public c e(int r1) {
        this.c = r1;
        return this;
    }

    public c h(int r1) {
        this.b = r1;
        return this;
    }
}
