package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class wr {
    private String a;
    private String b;
    private Set c;
    private String d;
    private String e;
    private int f;
    private boolean g;
    private int h;
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private float o;
    private int p;
    private boolean q;

    public wr() {
        this.a = "";
        this.b = "";
        this.c = Collections.emptySet();
        this.d = "";
        this.e = null;
        this.g = false;
        this.i = false;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.n = -1;
        this.p = -1;
        this.q = false;
    }

    private static int a(int r1, String r2, String r3, int r4) {
        if (r2.isEmpty() == false) goto L5;
    L11:
        return r1;
    L5:
        if (r1 == (-1)) goto L11;
        if (r2.equals(r3) == true) goto L10;
        return -1;
    L10:
        return r1 + r4;
    }

    public int a() {
        if (this.i == false) goto L7;
        return this.h;
    L7:
        throw new IllegalStateException("Background color not defined.");
    }

    public int a(String r4, String r5, Set r6, String r7) {
        if (this.a.isEmpty() == true) goto L5;
    L12:
        int r8 = a(a(a(0, this.a, r4, 1073741824), this.b, r5, 2), this.d, r7, 4);
        if (r8 != (-1)) goto L15;
    L19:
        return 0;
    L15:
        if (r6.containsAll(this.c) == false) goto L19;
        return r8 + (this.c.size() * 4);
    L5:
        if (this.b.isEmpty() == false) goto L12;
        if (this.c.isEmpty() == false) goto L12;
        if (this.d.isEmpty() == false) goto L12;
        return TextUtils.isEmpty(r5) ? 1 : 0;
    }

    public wr a(float r1) {
        this.o = r1;
        return this;
    }

    public wr a(int r1) {
        this.h = r1;
        this.i = true;
        return this;
    }

    public wr a(String r1) {
        if (r1 != null) goto L4;
        String r2 = null;
    L5:
        this.e = r2;
        return this;
    L4:
        r2 = Ascii.toLowerCase(r1);
        goto L5
    }

    public wr a(boolean r1) {
        this.l = r1 ? 1 : 0;
        return this;
    }

    public void a(String[] r2) {
        this.c = new HashSet(Arrays.asList(r2));
    }

    public wr b(int r1) {
        this.f = r1;
        this.g = true;
        return this;
    }

    public wr b(boolean r1) {
        this.q = r1;
        return this;
    }

    public void b(String r1) {
        this.a = r1;
    }

    public boolean b() {
        return this.q;
    }

    public int c() {
        if (this.g == false) goto L7;
        return this.f;
    L7:
        throw new IllegalStateException("Font color not defined");
    }

    public wr c(int r1) {
        this.n = r1;
        return this;
    }

    public wr c(boolean r1) {
        this.m = r1 ? 1 : 0;
        return this;
    }

    public void c(String r1) {
        this.b = r1;
    }

    public wr d(int r1) {
        this.p = r1;
        return this;
    }

    public wr d(boolean r1) {
        this.k = r1 ? 1 : 0;
        return this;
    }

    public String d() {
        return this.e;
    }

    public void d(String r1) {
        this.d = r1;
    }

    public float e() {
        return this.o;
    }

    public int f() {
        return this.n;
    }

    public int g() {
        return this.p;
    }

    public int h() {
        int r0 = this.l;
        if (r0 == (-1)) goto L5;
    L7:
        int r1 = 0;
        if (r0 != 1) goto L10;
        int r2 = 1;
    L12:
        if (this.m != 1) goto L15;
        r1 = 2;
    L15:
        return r2 | r1;
    L10:
        r2 = 0;
        goto L12
    L5:
        if (this.m != (-1)) goto L7;
        return -1;
    }

    public boolean i() {
        return this.i;
    }

    public boolean j() {
        return this.g;
    }

    public boolean k() {
        if (this.j == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean l() {
        if (this.k == 1) goto L7;
        return false;
    L7:
        return true;
    }
}
