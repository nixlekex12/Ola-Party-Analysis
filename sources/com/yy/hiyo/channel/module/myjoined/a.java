package com.yy.hiyo.channel.module.myjoined;

import android.os.Message;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.kvomodule.module.c;
import com.yy.appbase.service.callback.a0;
import com.yy.base.logger.m;
import com.yy.framework.core.d;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.o0;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.module.myjoined.ui.JoinedChannelsWindow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a extends l implements com.yy.hiyo.channel.module.myjoined.ui.a, com.yy.hiyo.channel.base.l.c {
    private JoinedChannelsWindow a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.myjoined.a$a, reason: collision with other inner class name */
    class C1421a implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ JoinedChannelsWindow a;
        final /* synthetic */ a b;

        C1421a(a r1, JoinedChannelsWindow r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, Exception r4) {
            m.d("JoinedChannelsWindowController", "getMyJoinedChannels error, code=%d, msg=%s", new Object[]{Integer.valueOf(r3), r4.getMessage()});
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r3) {
            if (this.a == a.tO(this.b)) goto L5;
            return;
        L5:
            a.uO(this.b, r3, this.a);
        }
    }

    class b implements a0 {
        final /* synthetic */ JoinedChannelsWindow a;
        final /* synthetic */ List b;
        final /* synthetic */ a c;

        b(a r1, JoinedChannelsWindow r2, List r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            m.d("JoinedChannelsWindowController", "requestChannelOwnerInfo error, msg=%s", new Object[]{r2});
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r14, List<UserInfoKS> r15) {
            if (this.a == a.tO(this.c)) goto L6;
            return;
        L6:
            if (r15 != null) goto L9;
            m.d("JoinedChannelsWindowController", "requestChannelOwnerInfo error, response data is null", new Object[0]);
            return;
        L9:
            ArrayList r1 = new ArrayList();
            Iterator r2 = this.b.iterator();
        L11:
            if (r2.hasNext() == false) goto L22;
            MyJoinChannelItem r3 = (MyJoinChannelItem) r2.next();
            o0 r4 = new o0(r3);
            UserInfoKS r5 = null;
            Iterator<UserInfoKS> r6 = r15.iterator();
        L14:
            if (r6.hasNext() == false) goto L18;
            UserInfoKS r7 = r6.next();
            if (r7.uid != r3.ownerUid) goto L14;
            r5 = r7;
        L18:
            if (r5 != null) goto L20;
            m.d("JoinedChannelsWindowController", "requestChannelOwnerInfo error, owner user info not found, " + r3, new Object[0]);
        L21:
            r1.add(r4);
            goto L11
        L20:
            r4.a = r5.avatar;
            r4.c = r5.sex;
            goto L21
        L22:
            this.a.Cc(r1);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public a(com.yy.framework.core.m r1) {
        super(r1);
    }

    private void i9() {
        ((ImModule) e.i(ImModule.class)).u0(true);
        JoinedChannelsWindow r0 = new JoinedChannelsWindow(this.mContext, this);
        this.a = r0;
        this.mWindowMgr.r(r0, true);
        xO(this.a);
        ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).dH(this);
    }

    static /* synthetic */ JoinedChannelsWindow tO(a r0) {
        return r0.a;
    }

    static /* synthetic */ void uO(a r0, List r1, JoinedChannelsWindow r2) {
        r0.wO(r1, r2);
    }

    private void vO() {
        JoinedChannelsWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    private void wO(List<MyJoinChannelItem> r5, JoinedChannelsWindow r6) {
        if (r5 != null) goto L4;
    L12:
        r6.Cc(null);
        return;
    L4:
        if (r5.size() == 0) goto L12;
        ArrayList r0 = new ArrayList();
        Iterator<MyJoinChannelItem> r1 = r5.iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r0.add(Long.valueOf(r1.next().ownerUid));
        goto L8
    L10:
        ((c) e.i(c.class)).z(r0, new b(this, r6, r5));
    }

    private void xO(JoinedChannelsWindow r3) {
        ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).s7(new C1421a(this, r3), false);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void Ej() {
        com.yy.hiyo.channel.base.m.b(this);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void WH(String r1, s0 r2) {
        com.yy.hiyo.channel.base.m.d(this, r1, r2);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        if (r3.what == d.OPEN_JOINED_CHANNEL) goto L5;
        super.handleMessage(r3);
        return;
    L5:
        if (this.a == null) goto L7;
        vO();
    L7:
        i9();
    }

    @Override // com.yy.hiyo.channel.module.myjoined.ui.a
    public void i0(DefaultWindow r3) {
        if (r3 != this.a) goto L5;
        vO();
        return;
    L5:
        this.mWindowMgr.p(false, r3);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void j8(String r1, int r2) {
        com.yy.hiyo.channel.base.m.a(this, r1, r2);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        ((ImModule) e.i(ImModule.class)).u0(false);
        if (r3 != this.a) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.hiyo.channel.module.myjoined.ui.a
    public void q0(o0 r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        EnterParam r4 = EnterParam.of(r3.cid).Z(69).V();
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r4;
        sendMessage(r0);
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public void x6() {
        JoinedChannelsWindow r0 = this.a;
        if (r0 == null) goto L6;
        xO(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.base.l.c
    public /* synthetic */ void zC(HashMap r1) {
        com.yy.hiyo.channel.base.m.e(this, r1);
    }
}
