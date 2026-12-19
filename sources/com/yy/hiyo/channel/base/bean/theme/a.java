package com.yy.hiyo.channel.base.bean.theme;

import androidx.annotation.DrawableRes;
import com.yy.hiyo.dyres.inner.d;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    @DrawableRes
    private int a;
    private d b;
    private boolean c;
    private String d;
    private boolean e;
    private boolean f;

    public a(int r1) {
        this.a = r1;
    }

    public a(int r1, d r2) {
        this.a = r1;
        this.b = r2;
    }

    public a(int r1, d r2, boolean r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    public a(int r1, boolean r2) {
        this.a = r1;
        this.f = r2;
    }

    public a(String r1) {
        this.d = r1;
    }

    public int a() {
        return this.a;
    }

    public String b() {
        return this.d;
    }

    public d c() {
        return this.b;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.c;
    }

    public boolean f() {
        return this.f;
    }

    public void g(boolean r1) {
        this.e = r1;
    }

    public void h(boolean r1) {
        this.f = r1;
    }
}
