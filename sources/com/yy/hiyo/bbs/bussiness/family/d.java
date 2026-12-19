package com.yy.hiyo.bbs.bussiness.family;

import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.service.d1;
import java.util.ArrayList;
import java.util.Iterator;
import net.ihago.channel.srv.mgr.MemberWithStatus;

/* JADX INFO: loaded from: classes6.dex */
public class d extends com.yy.hiyo.mvp.base.r {
    public static boolean c;
    public static ChannelDetailInfo d;
    public static int f;
    private MyFamilyWindow b;

    class a extends com.yy.appbase.callback.a<com.yy.hiyo.channel.plugins.family.base.c> {
        final /* synthetic */ ChannelDetailInfo a;
        final /* synthetic */ Message b;
        final /* synthetic */ com.yy.hiyo.channel.plugins.family.base.n c;
        final /* synthetic */ d d;

        a(d r1, ChannelDetailInfo r2, Message r3, com.yy.hiyo.channel.plugins.family.base.n r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((com.yy.hiyo.channel.plugins.family.base.c) r1, r2);
        }

        public void a(com.yy.hiyo.channel.plugins.family.base.c r3, Object... r4) {
            if (r3.m() == false) goto L5;
            com.yy.hiyo.channel.plugins.family.base.s r5 = new com.yy.hiyo.channel.plugins.family.base.s(this.a.baseInfo.pid);
            r5.f(this.b.getData().getString("source", "0"));
            this.c.Gp(r5);
            return;
        L5:
            d.xO(this.d, this.b);
        }
    }

    class b implements d1.e {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        private void c() {
            if (d.yO(this.a) == null) goto L6;
            d.yO(this.a).xc(null, 0);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void a(String r1, int r2, String r3, Exception r4) {
            c();
        }

        @Override // com.yy.hiyo.channel.base.service.d1.e
        public void b(String r10, com.yy.hiyo.proto.r.d r11, a1 r12) {
            if (r12 != null) goto L6;
            c();
            return;
        L6:
            if (d.yO(this.a) == null) goto L22;
            Iterator<MemberWithStatus> r13 = r12.a().iterator();
            ArrayList r14 = new ArrayList(10);
            int r1 = 0;
            int r2 = 0;
        L9:
            if (r13.hasNext() == false) goto L15;
            MemberWithStatus r3 = r13.next();
            if (r3.member.uid.longValue() == com.yy.appbase.account.b.n()) goto L13;
            r14.add(r3);
            r2 = r2 + 1;
        L14:
            if (r2 < 10) goto L9;
        L13:
            r1 = r1 + 1;
        L15:
            long r4 = r12.c() - ((long) r1);
            d.yO(this.a).xc(r14, (int) r4);
            return;
        }
    }

    static {
    }

    public d(com.yy.framework.core.m r1) {
        super(r1);
    }

    private void AO(Message r5) {
        c = true;
        MyFamilyWindow r1 = this.b;
        if (r1 == null) goto L5;
        this.mWindowMgr.u(r1, false);
    L5:
        d = (ChannelDetailInfo) r5.obj;
        f = r5.arg1;
        this.b = new MyFamilyWindow(vO(), this, r5.arg2);
        zO();
        this.mWindowMgr.r(this.b, true);
    }

    static /* synthetic */ void xO(d r0, Message r1) {
        r0.AO(r1);
    }

    static /* synthetic */ MyFamilyWindow yO(d r0) {
        return r0.b;
    }

    private void zO() {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.hiyo.proto.r.d r1 = new com.yy.hiyo.proto.r.d();
        r1.a = 0;
        r1.b = 0;
        r1.c = 10;
        r0.tm(d.baseInfo.gid).t3().l7(r1, new b(this));
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        if (r5.what != com.yy.appbase.a.d.s) goto L6;
        ChannelDetailInfo r0 = (ChannelDetailInfo) r5.obj;
        com.yy.hiyo.channel.plugins.family.base.n r1 = (com.yy.hiyo.channel.plugins.family.base.n) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.family.base.n.class);
        r1.H0(r0.baseInfo.pid, new a(this, r0, r5, r1));
    L6:
        if (r5.what != com.yy.appbase.a.d.t) goto L9;
        c = false;
        f = 0;
        this.mWindowMgr.p(true, this.b);
        this.b = null;
    L9:
        if (r5.what != com.yy.appbase.a.d.u) goto L16;
        MyFamilyWindow r6 = this.b;
        if (r6 != null) goto L13;
        return;
    L13:
        if (c == false) goto L18;
        r6.refresh();
        return;
    L18:
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        MyFamilyWindow r0 = this.b;
        if (r0 == null) goto L7;
        if (r0.wc() == false) goto L7;
    L8:
        return true;
    L7:
        if (super.onWindowBackKeyEvent() == true) goto L8;
        return false;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        MyFamilyWindow r0 = this.b;
        if (r0 != r2) goto L6;
        r0.destroy();
        this.b = null;
        return;
    }
}
