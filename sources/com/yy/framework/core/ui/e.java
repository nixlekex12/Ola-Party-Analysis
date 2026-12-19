package com.yy.framework.core.ui;

import android.view.animation.Animation;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private boolean a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private AbstractWindow.WindowLayerType l;
    private int m;
    private int n;
    private Animation o;
    private Animation p;
    private Animation q;
    private Animation r;
    private boolean s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean w;
    private boolean x;
    private boolean y;
    private int z;

    public e() {
        this.c = true;
        this.f = true;
        this.l = AbstractWindow.WindowLayerType.USE_BASE_AND_BAR_LAYER;
        this.m = -1;
        this.n = -1;
        this.t = 300;
        this.u = true;
        this.y = true;
        this.z = 3;
    }

    public boolean A() {
        return this.x;
    }

    public void B(d r1) {
    }

    public void C(boolean r1) {
        this.f = r1;
    }

    public void D(int r1) {
        this.n = r1;
    }

    public void E(boolean r1) {
        this.u = r1;
    }

    public void F(boolean r1) {
        this.d = r1;
    }

    public void G(boolean r1) {
        this.j = r1;
    }

    public void H(boolean r1) {
        this.e = r1;
    }

    public void I(boolean r1) {
        this.h = r1;
    }

    public void J(boolean r1) {
        this.y = r1;
    }

    public void K(boolean r1) {
        this.k = r1;
    }

    public void L(boolean r1) {
        this.v = r1;
    }

    public void M(boolean r1) {
        this.w = r1;
    }

    public void N(Animation r1) {
        this.q = r1;
    }

    public void O(Animation r1) {
        this.o = r1;
    }

    public void P(int r1) {
        this.z = r1;
    }

    public void Q(boolean r1) {
        this.c = r1;
    }

    public void R(boolean r1) {
        this.i = r1;
    }

    public void S(boolean r1) {
        this.a = r1;
    }

    public void T(Animation r1) {
        this.r = r1;
    }

    public void U(Animation r1) {
        this.p = r1;
    }

    public void V(boolean r1) {
        this.g = r1;
    }

    public void W(AbstractWindow.WindowLayerType r1) {
        this.l = r1;
    }

    public void X(boolean r1) {
        this.b = r1;
    }

    public void Y(int r1) {
        this.m = r1;
    }

    public void Z(boolean r1) {
        this.x = r1;
    }

    public boolean a() {
        return this.f;
    }

    public d b() {
        return null;
    }

    public int c() {
        if (this.n != (-1)) goto L6;
        this.n = R.style.WindowAnim_Slide;
    L6:
        return this.n;
    }

    public boolean d() {
        return this.y;
    }

    public int e() {
        return this.t;
    }

    public Animation f() {
        return this.q;
    }

    public Animation g() {
        return this.o;
    }

    public int h() {
        return this.z;
    }

    public Animation i() {
        return this.r;
    }

    public Animation j() {
        return this.p;
    }

    public boolean k() {
        return this.g;
    }

    public AbstractWindow.WindowLayerType l() {
        return this.l;
    }

    public int m() {
        return this.m;
    }

    public boolean n() {
        return this.k;
    }

    public boolean o() {
        return this.u;
    }

    public boolean p() {
        return this.d;
    }

    public boolean q() {
        return this.j;
    }

    public boolean r() {
        return this.e;
    }

    public boolean s() {
        return this.h;
    }

    public boolean t() {
        return this.v;
    }

    public boolean u() {
        return this.w;
    }

    public boolean v() {
        return this.c;
    }

    public boolean w() {
        return this.s;
    }

    public boolean x() {
        return this.i;
    }

    public boolean y() {
        return this.a;
    }

    public boolean z() {
        return this.b;
    }
}
