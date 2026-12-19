package com.yy.hiyo.channel.service.config;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;

/* JADX INFO: loaded from: classes7.dex */
public class l implements com.yy.hiyo.channel.service.request.cinfo.b.o {
    private com.yy.hiyo.channel.service.request.a a;
    private MyChannelControlConfig b;
    private String c;
    private boolean d;
    private boolean e;
    private com.yy.hiyo.channel.base.l.c f;
    private long g;

    class a implements com.yy.hiyo.channel.base.l.e {
        final /* synthetic */ com.yy.hiyo.channel.base.l.e a;
        final /* synthetic */ l b;

        a(l r1, com.yy.hiyo.channel.base.l.e r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(a r0, MyChannelControlConfig r1) {
            r0.f(r1);
        }

        public static /* synthetic */ void d(a r0) {
            r0.e();
        }

        private /* synthetic */ void e() {
            if (l.j(this.b) == null) goto L6;
            l.j(this.b).Ej();
            return;
        }

        private /* synthetic */ void f(MyChannelControlConfig r6) {
            String r7 = com.yy.base.utils.json.a.o(r6);
            if (p1.k(l.g(this.b), r7) == true) goto L6;
            u.W(new k(this));
            l.h(this.b, r7);
            com.yy.base.utils.filestorage.b.l().D(true, r7, "MyChannelConfig_" + l.i(this.b));
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r2, String r3, Exception r4) {
            com.yy.hiyo.channel.base.l.e r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3, r4);
        L6:
            if (ChannelDefine.a == true) goto L9;
            m.c("FTRoomGroupCongfig", "GroupControlConfig fromServer error:", r4, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(final MyChannelControlConfig r5) {
            l.e(this.b, r5);
            if (ChannelDefine.a == true) goto L9;
            Object[] r0 = new Object[1];
            if (l.d(this.b) == null) goto L7;
            String r3 = l.d(this.b).toString();
        L8:
            r0[0] = r3;
            m.l("FTRoomGroupCongfig", "GroupControlConfig fromServer:%s", r0);
            goto L9
        L7:
            r3 = "";
        L9:
            l.f(this.b, true);
            com.yy.hiyo.channel.base.l.e r1 = this.a;
            if (r1 == null) goto L12;
            r1.b(l.d(this.b));
        L12:
            u.q(new j(this, r5));
        }
    }

    class b implements com.yy.hiyo.channel.base.l.e {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, String r2, Exception r3) {
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(MyChannelControlConfig r1) {
        }
    }

    public l(com.yy.hiyo.channel.service.request.a r1, long r2, com.yy.hiyo.channel.base.l.c r4) {
        this.f = r4;
        this.g = r2;
        this.a = r1;
        com.yy.hiyo.channel.service.request.cinfo.b.A(this);
    }

    public static /* synthetic */ void b(l r0, com.yy.hiyo.channel.base.l.e r1) {
        r0.o(r1);
    }

    public static /* synthetic */ void c(l r0, com.yy.hiyo.channel.base.l.e r1) {
        r0.n(r1);
    }

    static /* synthetic */ MyChannelControlConfig d(l r0) {
        return r0.b;
    }

    static /* synthetic */ MyChannelControlConfig e(l r0, MyChannelControlConfig r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ boolean f(l r0, boolean r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ String g(l r0) {
        return r0.c;
    }

    static /* synthetic */ String h(l r0, String r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ long i(l r2) {
        return r2.g;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.l.c j(l r0) {
        return r0.f;
    }

    private void m(com.yy.hiyo.channel.base.l.e r3) {
        this.a.G(new a(this, r3));
    }

    private /* synthetic */ void n(com.yy.hiyo.channel.base.l.e r2) {
        r2.b(this.b);
    }

    private /* synthetic */ void o(final com.yy.hiyo.channel.base.l.e r5) {
        if (this.e == true) goto L17;
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, "MyChannelConfig_" + this.g);
        if (p1.G(r0) == false) goto L13;
        this.c = r0;
        MyChannelControlConfig r1 = (MyChannelControlConfig) com.yy.base.utils.json.a.j(r0, MyChannelControlConfig.class);
        this.b = r1;
        if (ChannelDefine.a == true) goto L13;
        Object[] r2 = new Object[1];
        if (r1 == null) goto L11;
        String r3 = r1.toString();
    L12:
        r2[0] = r3;
        m.l("FTRoomGroupCongfig", "GroupControlConfig:%s", r2);
        goto L13
    L11:
        r3 = "";
    L13:
        this.e = true;
        if (this.b == null) goto L17;
        u.W(new i(this, r5));
        m(null);
        return;
    L17:
        m(r5);
    }

    @Override // com.yy.hiyo.channel.service.request.cinfo.b.o
    public void a(ChannelInfo r1) {
        MyChannelControlConfig r2 = this.b;
        if (r2 != null) goto L5;
        return;
    L5:
        if (p1.G(r2.channelId) == true) goto L10;
        this.d = false;
        m(new b(this));
        return;
    }

    public void k(final com.yy.hiyo.channel.base.l.e r2) {
        if (r2 != null) goto L5;
        return;
    L5:
        if (this.d == false) goto L13;
        MyChannelControlConfig r0 = this.b;
        if (r0 != null) goto L10;
        r0 = new MyChannelControlConfig();
    L10:
        r2.b(r0);
        return;
    L13:
        if (this.e == false) goto L18;
        MyChannelControlConfig r1 = this.b;
        if (r1 == null) goto L18;
        r2.b(r1);
        return;
    L18:
        u.q(new h(this, r2));
    }

    public MyChannelControlConfig l() {
        return this.b;
    }

    public void p(com.yy.hiyo.channel.base.l.c r1) {
        this.f = r1;
    }

    public void q(com.yy.hiyo.channel.base.l.e r1) {
        m(r1);
    }
}
