package com.yy.hiyo.channel.component.mention.bean;

import com.yy.appbase.account.b;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    private String a;
    private String b;
    private int c;
    private long d;
    private boolean e;
    private String f;

    public a() {
        this.f = "";
    }

    public static a a(ChannelUser r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (r6.uid != b.n()) goto L8;
        return null;
    L8:
        a r0 = new a();
        r0.n(r6.uid);
        r0.m(r6.roleType);
        return r0;
    }

    public static a b(BaseImMsg r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if (r6.getFrom() != b.n()) goto L8;
        return null;
    L8:
        a r0 = new a();
        r0.n(r6.getFrom());
        r0.j(r6.getNick());
        r0.i(r6.getAvatarUrl());
        return r0;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.f;
    }

    public boolean equals(Object r6) {
        if ((r6 instanceof a) == false) goto L9;
        if (this.d != ((a) r6).d) goto L9;
        return true;
    L9:
        return super.equals(r6);
    }

    public int f() {
        return this.c;
    }

    public long g() {
        return this.d;
    }

    public boolean h() {
        return this.e;
    }

    public void i(String r1) {
        this.b = r1;
    }

    public void j(String r1) {
        this.a = r1;
    }

    public void k(boolean r1) {
        this.e = r1;
    }

    public void l(String r1) {
        this.f = r1;
    }

    public void m(int r1) {
        this.c = r1;
    }

    public void n(long r1) {
        this.d = r1;
    }
}
