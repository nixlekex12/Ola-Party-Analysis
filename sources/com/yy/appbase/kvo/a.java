package com.yy.appbase.kvo;

import com.yy.appbase.util.y;
import com.yy.base.utils.r;
import ikxd.apigateway.UserInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private long a;
    private String b;
    private String c;
    private long d;
    private long e;
    private float f;
    private long g;
    private String h;
    private int i;
    private int j;
    private long k;
    private String l;
    private Boolean m;
    private long n;

    public a() {
    }

    public static a A(UserInfo r3) {
        a r0 = new a();
        r0.x(r3.uid.longValue());
        r0.o(r3.avatar);
        r0.r(r3.nick);
        r0.w(r3.type.longValue());
        r0.p(r3.dist.floatValue());
        r0.s(r3.online_status.longValue());
        r0.y(r3.bHagoFriend.longValue());
        r0.n(r3.alias);
        r0.u(r.p(r3.sex));
        r0.l = r3.game_id;
        r0.k = r3.game_status.longValue();
        r0.v(y.b(r3.party_status));
        r0.q(r3.is_follow);
        r0.t(r3.party_game_play_type.longValue());
        return r0;
    }

    public static a z(UserInfoKS r3) {
        a r0 = new a();
        r0.x(r3.uid);
        r0.o(r3.avatar);
        r0.r(r3.nick);
        r0.w(3);
        r0.s(0);
        r0.u(r3.sex);
        r0.y(1);
        return r0;
    }

    public String a() {
        return this.h;
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.b;
    }

    public long d() {
        return this.e;
    }

    public long e() {
        return this.n;
    }

    public int f() {
        return this.i;
    }

    public int g() {
        return this.j;
    }

    public long h() {
        return this.d;
    }

    public long i() {
        return this.a;
    }

    public long j() {
        return this.g;
    }

    public boolean k() {
        if (this.k != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean l() {
        if (this.k != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean m() {
        if (this.e != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public void n(String r1) {
        this.h = r1;
    }

    public void o(String r1) {
        this.c = r1;
    }

    public void p(float r1) {
        this.f = r1;
    }

    public void q(Boolean r1) {
        this.m = r1;
    }

    public void r(String r1) {
        this.b = r1;
    }

    public void s(long r1) {
        this.e = r1;
    }

    public void t(long r1) {
        this.n = r1;
    }

    public void u(int r1) {
        this.i = r1;
    }

    public void v(int r1) {
        this.j = r1;
    }

    public void w(long r1) {
        this.d = r1;
    }

    public void x(long r1) {
        this.a = r1;
    }

    public void y(long r1) {
        this.g = r1;
    }
}
