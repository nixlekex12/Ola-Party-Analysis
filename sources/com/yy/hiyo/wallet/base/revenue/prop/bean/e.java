package com.yy.hiyo.wallet.base.revenue.prop.bean;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    private final List<com.yy.hiyo.wallet.base.revenue.gift.param.b> a;
    private final GiftItemInfo b;
    private final int c;
    private int d;
    private boolean e;
    private String f;
    private String g;
    private com.yy.hiyo.wallet.base.revenue.gift.event.e<d> h;
    private int i;
    private int j;
    private int k;
    private String l;
    private String m;
    private boolean n;

    public e(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3, GiftItemInfo r4, int r5, int r6) {
        this.e = true;
        this.f = "";
        this.g = "";
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = "";
        this.m = "";
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
    }

    public e(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3, GiftItemInfo r4, int r5, int r6, boolean r7) {
        this.f = "";
        this.g = "";
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = "";
        this.m = "";
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    public e(List<com.yy.hiyo.wallet.base.revenue.gift.param.b> r3, GiftItemInfo r4, int r5, int r6, boolean r7, String r8, com.yy.hiyo.wallet.base.revenue.gift.event.e<d> r9) {
        this.f = "";
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = "";
        this.m = "";
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.g = r8;
        this.h = r9;
    }

    public String a() {
        return this.f;
    }

    public com.yy.hiyo.wallet.base.revenue.gift.event.e<d> b() {
        return this.h;
    }

    public String c() {
        return this.m;
    }

    public int d() {
        return this.c;
    }

    public GiftItemInfo e() {
        return this.b;
    }

    public String f() {
        return this.g;
    }

    public String g() {
        return this.l;
    }

    public int h() {
        int r0 = this.d;
        if (r0 > 0) goto L6;
        return 1;
    L6:
        return r0;
    }

    public int i() {
        return this.j;
    }

    public int j() {
        return this.k;
    }

    public int k() {
        return this.i;
    }

    public List<com.yy.hiyo.wallet.base.revenue.gift.param.b> l() {
        return this.a;
    }

    public boolean m() {
        return this.n;
    }

    public boolean n() {
        return this.e;
    }

    public void o(String r1) {
        this.f = r1;
    }

    public void p(com.yy.hiyo.wallet.base.revenue.gift.event.e<d> r1) {
        this.h = r1;
    }

    public void q(String r1) {
        this.m = r1;
    }

    public void r(boolean r1) {
        this.n = r1;
    }

    public void s(String r1) {
        this.l = r1;
    }

    public void t(int r1) {
        this.j = r1;
    }

    public void u(int r1) {
        this.k = r1;
    }

    public void v(int r1) {
        this.i = r1;
    }
}
