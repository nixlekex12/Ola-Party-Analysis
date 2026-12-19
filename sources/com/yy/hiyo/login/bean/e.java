package com.yy.hiyo.login.bean;

import com.yy.hiyo.login.account.m;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    public int a;
    public int b;
    public int c;

    public e(int r1, int r2) {
        this.a = r1;
        this.b = r2;
        this.c = b();
    }

    private int b() {
        if (com.yy.appbase.account.b.r() == false) goto L7;
        return 1;
    L7:
        if (m.w() <= 0) goto L10;
        return 2;
    L10:
        return 0;
    }

    public com.yy.yylite.commonbase.hiido.a a(com.yy.yylite.commonbase.hiido.a r3) {
        if (r3 == null) goto L6;
        r3.p("login_source", String.valueOf(this.a));
        r3.p("last_login_type", String.valueOf(this.c));
        if (this.a != 1) goto L6;
        r3.p("guest_window_type", String.valueOf(this.b));
    L6:
        return r3;
    }

    public String toString() {
        return "LoginGuestReportInfo{loginSource=" + this.a + ", guestWindowType=" + this.b + ", lastLoginType=" + this.c + '}';
    }
}
