package com.yy.hiyo.channel.plugins.pickme.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.plugins.pickme.common.MatchEffectLevel;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    private long a;
    private int b;
    private long c;
    private int d;
    private int e;
    private UserInfoKS f;
    private UserInfoKS g;
    private String h;
    private String i;
    private com.yy.hiyo.dyres.inner.d j;
    private com.yy.hiyo.channel.plugins.pickme.ui.view.b k;
    private long l;
    private MatchEffectLevel m;

    public b() {
    }

    public long a() {
        return this.l;
    }

    public com.yy.hiyo.channel.plugins.pickme.ui.view.b b() {
        return this.k;
    }

    public int c() {
        return this.b;
    }

    public long d() {
        return this.a;
    }

    public UserInfoKS e() {
        return this.f;
    }

    public MatchEffectLevel f() {
        return this.m;
    }

    public int g() {
        return this.d;
    }

    public long h() {
        return this.c;
    }

    public UserInfoKS i() {
        return this.g;
    }

    public void j(long r1) {
        this.l = r1;
    }

    public void k(com.yy.hiyo.channel.plugins.pickme.ui.view.b r1) {
        this.k = r1;
    }

    public void l(String r1) {
        this.h = r1;
    }

    public void m(int r1) {
        this.b = r1;
    }

    public void n(long r1) {
        this.a = r1;
    }

    public void o(UserInfoKS r1) {
        this.f = r1;
    }

    public void p(MatchEffectLevel r1) {
        this.m = r1;
    }

    public void q(int r1) {
        this.d = r1;
    }

    public void r(long r1) {
        this.c = r1;
    }

    public void s(String r1) {
        this.i = r1;
    }

    public void t(UserInfoKS r1) {
        this.g = r1;
    }

    public String toString() {
        return "MatchSuccessInfo{leftUid=" + this.a + ", leftIndex=" + this.b + ", rightUid=" + this.c + ", rightIndex=" + this.d + ", randomNumber=" + this.e + ", svgaKey= " + this.j + '}';
    }
}
