package com.yy.hiyo.channel.plugins.bocai.data.model;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.appbase.account.b;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.plugins.bocai.data.bean.d;
import com.yy.hiyo.channel.plugins.bocai.seat.bean.WealthSeatItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    private List<Long> a;
    private long b;
    private d c;
    private t<Boolean> d;
    private List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> e;
    private j f;
    private t<Boolean> g;
    private int h;
    private int i;
    private long j;
    private t<WealthSeatItem> k;
    private t<Integer> l;
    private t<Boolean> m;
    private t<Boolean> n;

    public a() {
        this.a = new ArrayList();
        this.d = new t();
        this.e = new ArrayList();
        this.g = new t();
        this.k = new t();
        this.l = new t();
        this.m = new t();
        this.n = new t();
        this.g.q(Boolean.FALSE);
    }

    public void A(boolean r2) {
        this.m.q(Boolean.valueOf(r2));
    }

    public void B(WealthSeatItem r2) {
        this.k.q(r2);
    }

    public LiveData<Boolean> a() {
        return this.g;
    }

    public d b() {
        return this.c;
    }

    public List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> c() {
        return this.e;
    }

    public int d() {
        return this.h;
    }

    public int e() {
        return this.i;
    }

    public LiveData<Boolean> f() {
        return this.n;
    }

    public long g() {
        return this.b;
    }

    public long h() {
        return this.j;
    }

    public String i() {
        j r0 = this.f;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.e();
    }

    public SeatData j() {
        j r0 = this.f;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.T2().g6() != null) goto L8;
        return null;
    L8:
        return this.f.T2().g6();
    }

    public LiveData<Boolean> k() {
        return this.d;
    }

    public LiveData<Boolean> l() {
        return this.m;
    }

    public boolean m() {
        j r0 = this.f;
        if (r0 != null) goto L5;
        return true;
    L5:
        if (r0.T2().g6() != null) goto L8;
        return true;
    L8:
        return this.f.T2().g6().isSeatFullWithLocked();
    }

    public boolean n(long r2) {
        j r0 = this.f;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.T2().g6().isInSeat(r2);
    }

    public boolean o() {
        j r0 = this.f;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.T2().X1(b.n());
    }

    public void p(d r1) {
        this.c = r1;
    }

    public void q(List<Long> r2) {
        this.a.clear();
        if (r2 == null) goto L6;
        this.a.addAll(r2);
    L6:
        if (this.a.size() <= 0) goto L8;
        t<Boolean> r3 = this.g;
        Boolean r0 = Boolean.TRUE;
    L9:
        r3.q(r0);
        return;
    L8:
        r3 = this.g;
        r0 = Boolean.FALSE;
        goto L9
    }

    public void r(List<com.yy.hiyo.channel.plugins.bocai.data.bean.a> r2) {
        this.e.clear();
        this.e.addAll(r2);
    }

    public void s(int r1) {
        this.h = r1;
    }

    public void t(int r1) {
        this.i = r1;
    }

    public void u(boolean r2) {
        this.n.q(Boolean.valueOf(r2));
    }

    public void v(long r1) {
        this.b = r1;
    }

    public void w(long r1) {
        this.j = r1;
    }

    public void x(j r1) {
        this.f = r1;
    }

    public void y(int r2) {
        this.l.q(Integer.valueOf(r2));
    }

    public void z(boolean r2) {
        t<Boolean> r0 = this.d;
        if (r0 == null) goto L6;
        r0.q(Boolean.valueOf(r2));
        return;
    }
}
