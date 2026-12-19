package com.applovin.impl;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
final class kp {
    private String a;
    private int b;
    private boolean c;
    private int d;
    private boolean e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private float k;
    private String l;
    private int m;
    private int n;
    private Layout.Alignment o;
    private Layout.Alignment p;
    private int q;
    private yn r;
    private float s;

    public kp() {
        this.f = -1;
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.m = -1;
        this.n = -1;
        this.q = -1;
        this.s = Float.MAX_VALUE;
    }

    private kp a(kp r4, boolean r5) {
        if (r4 != null) goto L4;
    L62:
        return this;
    L4:
        if (this.c == true) goto L9;
        if (r4.c == false) goto L9;
        b(r4.b);
    L9:
        if (this.h != (-1)) goto L12;
        this.h = r4.h;
    L12:
        if (this.i != (-1)) goto L15;
        this.i = r4.i;
    L15:
        if (this.a != null) goto L20;
        String r0 = r4.a;
        if (r0 == null) goto L20;
        this.a = r0;
    L20:
        if (this.f != (-1)) goto L23;
        this.f = r4.f;
    L23:
        if (this.g != (-1)) goto L26;
        this.g = r4.g;
    L26:
        if (this.n != (-1)) goto L29;
        this.n = r4.n;
    L29:
        if (this.o != null) goto L34;
        Layout.Alignment r1 = r4.o;
        if (r1 == null) goto L34;
        this.o = r1;
    L34:
        if (this.p != null) goto L39;
        Layout.Alignment r2 = r4.p;
        if (r2 == null) goto L39;
        this.p = r2;
    L39:
        if (this.q != (-1)) goto L42;
        this.q = r4.q;
    L42:
        if (this.j != (-1)) goto L45;
        this.j = r4.j;
        this.k = r4.k;
    L45:
        if (this.r != null) goto L48;
        this.r = r4.r;
    L48:
        if (this.s != Float.MAX_VALUE) goto L50;
        this.s = r4.s;
    L50:
        if (r5 == true) goto L52;
    L56:
        if (r5 == false) goto L62;
        if (this.m != (-1)) goto L62;
        int r6 = r4.m;
        if (r6 == (-1)) goto L62;
        this.m = r6;
        goto L62
    L52:
        if (this.e == true) goto L56;
        if (r4.e == false) goto L56;
        a(r4.d);
        goto L56
    }

    public int a() {
        if (this.e == false) goto L7;
        return this.d;
    L7:
        throw new IllegalStateException("Background color has not been defined.");
    }

    public kp a(float r1) {
        this.k = r1;
        return this;
    }

    public kp a(int r1) {
        this.d = r1;
        this.e = true;
        return this;
    }

    public kp a(Layout.Alignment r1) {
        this.p = r1;
        return this;
    }

    public kp a(kp r2) {
        return a(r2, true);
    }

    public kp a(yn r1) {
        this.r = r1;
        return this;
    }

    public kp a(String r1) {
        this.a = r1;
        return this;
    }

    public kp a(boolean r1) {
        this.h = r1 ? 1 : 0;
        return this;
    }

    public int b() {
        if (this.c == false) goto L7;
        return this.b;
    L7:
        throw new IllegalStateException("Font color has not been defined.");
    }

    public kp b(float r1) {
        this.s = r1;
        return this;
    }

    public kp b(int r1) {
        this.b = r1;
        this.c = true;
        return this;
    }

    public kp b(Layout.Alignment r1) {
        this.o = r1;
        return this;
    }

    public kp b(String r1) {
        this.l = r1;
        return this;
    }

    public kp b(boolean r1) {
        this.i = r1 ? 1 : 0;
        return this;
    }

    public kp c(int r1) {
        this.j = r1;
        return this;
    }

    public kp c(boolean r1) {
        this.f = r1 ? 1 : 0;
        return this;
    }

    public String c() {
        return this.a;
    }

    public float d() {
        return this.k;
    }

    public kp d(int r1) {
        this.n = r1;
        return this;
    }

    public kp d(boolean r1) {
        this.q = r1 ? 1 : 0;
        return this;
    }

    public int e() {
        return this.j;
    }

    public kp e(int r1) {
        this.m = r1;
        return this;
    }

    public kp e(boolean r1) {
        this.g = r1 ? 1 : 0;
        return this;
    }

    public String f() {
        return this.l;
    }

    public Layout.Alignment g() {
        return this.p;
    }

    public int h() {
        return this.n;
    }

    public int i() {
        return this.m;
    }

    public float j() {
        return this.s;
    }

    public int k() {
        int r0 = this.h;
        if (r0 == (-1)) goto L5;
    L7:
        int r1 = 0;
        if (r0 != 1) goto L10;
        int r2 = 1;
    L12:
        if (this.i != 1) goto L15;
        r1 = 2;
    L15:
        return r2 | r1;
    L10:
        r2 = 0;
        goto L12
    L5:
        if (this.i != (-1)) goto L7;
        return -1;
    }

    public Layout.Alignment l() {
        return this.o;
    }

    public boolean m() {
        if (this.q == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public yn n() {
        return this.r;
    }

    public boolean o() {
        return this.e;
    }

    public boolean p() {
        return this.c;
    }

    public boolean q() {
        if (this.f == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean r() {
        if (this.g == 1) goto L7;
        return false;
    L7:
        return true;
    }
}
