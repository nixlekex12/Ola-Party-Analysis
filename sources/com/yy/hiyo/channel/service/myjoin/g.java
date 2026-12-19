package com.yy.hiyo.channel.service.myjoin;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import biz.IMMsgItem;
import biz.IMSecType;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.n0;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.s0;
import com.yy.hiyo.channel.base.callback.k;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.module.main.ChannelWindow;
import com.yy.hiyo.channel.module.myjoined.ui.JoinedChannelsWindow;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public class g implements com.yy.hiyo.channel.base.callback.f, k, com.yy.hiyo.channel.base.bean.unreadmsg.a, t {
    private com.yy.hiyo.game.service.i a;
    private com.yy.hiyo.channel.service.request.a b;
    private MyJoinedChannelData c;
    private String d;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private DefaultWindow.a j;
    private boolean k;
    private List<MyJoinChannelItem> l;
    private com.yy.hiyo.channel.base.bean.unreadmsg.b m;
    private boolean n;
    private l.c o;
    private long p;
    private com.yy.base.taskexecutor.g q;
    private boolean r;

    class a implements com.yy.hiyo.channel.base.bean.unreadmsg.c {
        final /* synthetic */ g a;

        a(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.bean.unreadmsg.c
        public BaseImMsg a(String r8, IMMsgItem r9, ChannelPushContent r10, boolean r11) {
            com.yy.hiyo.channel.cbase.publicscreen.c r0 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
            if (r0 != null) goto L6;
            return null;
        L6:
            return r0.i8().e0(r8, r9, r10, false, false, r11);
        }

        @Override // com.yy.hiyo.channel.base.bean.unreadmsg.c
        public void b(HashMap<String, s0> r2) {
            g.M(this.a, r2);
        }

        @Override // com.yy.hiyo.channel.base.bean.unreadmsg.c
        public void c(List r3) {
            if (g.P(this.a) != null) goto L5;
            return;
        L5:
            if (g.P(this.a).groups != null) goto L8;
            return;
        L8:
            if (g.N(this.a) == false) goto L12;
            g r0 = this.a;
            g.O(r0, r3, g.J(r0));
            return;
        }

        @Override // com.yy.hiyo.channel.base.bean.unreadmsg.c
        public void onError(int r2, String r3) {
            m.d("MyJoinedChannelModel", "doChangeChatInfoInner refreshing err:%s", new Object[]{r3});
        }
    }

    class b implements l.f {
        final /* synthetic */ l.f a;
        final /* synthetic */ boolean b;
        final /* synthetic */ g c;

        b(g r1, l.f r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r2, Exception r3) {
            l.f r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r3);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r3) {
            if (r3 != null) goto L4;
        L15:
            l.f r0 = this.a;
            if (r0 == null) goto L20;
            r0.b(r3);
            return;
        L20:
            return;
        L4:
            if (r3.size() <= 0) goto L15;
            l.f r1 = this.a;
            if (r1 == null) goto L10;
            r1.b(r3);
        L10:
            if (this.b == false) goto L12;
        L13:
            g r4 = this.c;
            g.O(r4, null, g.J(r4));
            return;
        L12:
            if (g.H(this.c) == false) goto L13;
        }
    }

    class c implements l.f {
        final /* synthetic */ l.f a;
        final /* synthetic */ g b;

        c(g r1, l.f r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void c(c r0, MyJoinedChannelData r1) {
            r0.f(r1);
        }

        public static /* synthetic */ void d(c r0) {
            r0.e();
        }

        private /* synthetic */ void e() {
            g.W(this.b);
        }

        private /* synthetic */ void f(MyJoinedChannelData r6) {
            String r7 = com.yy.base.utils.json.a.o(r6);
            String r0 = n0.g(r7);
            if (p1.k(g.T(this.b), r0) == true) goto L6;
            u.W(new com.yy.hiyo.channel.service.myjoin.i(this));
            g.U(this.b, r0);
            com.yy.base.utils.filestorage.b.l().D(true, r7, "MyJoinedChannels_" + g.V(this.b));
            return;
        L6:
            if (ChannelDefine.a == true) goto L10;
            m.l("FTRoomGroupMyJoin", "myJoinedGroups fromServer no change!", new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r3, Exception r4) {
            if (g.P(this.b) != null) goto L5;
        L11:
            l.f r0 = this.a;
            if (r0 == null) goto L15;
            r0.a(r3, r4);
        L15:
            if (ChannelDefine.a == true) goto L18;
            m.c("FTRoomGroupMyJoin", "myJoinedGroups error:%s", r4, new Object[0]);
            return;
        L18:
            return;
        L5:
            if (g.P(this.b).groups == null) goto L11;
            if (g.P(this.b).groups.size() <= 0) goto L11;
            l.f r5 = this.a;
            if (r5 == null) goto L15;
            r5.b(g.P(this.b).groups);
            goto L15
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r12) {
            g.I(this.b, true);
            final MyJoinedChannelData r0 = new MyJoinedChannelData();
            r0.groups = r12;
            if (r12 != null) goto L5;
        L38:
            g.Q(this.b, r0);
            g.S(this.b);
            if (ChannelDefine.a == true) goto L41;
            m.l("FTRoomGroupMyJoin", "myJoinedGroups fromServer:%s", new Object[]{g.P(this.b)});
        L41:
            l.f r13 = this.a;
            if (r13 == null) goto L44;
            r13.b(r0.groups);
        L44:
            u.q(new com.yy.hiyo.channel.service.myjoin.h(this, r0));
            return;
        L5:
            if (g.P(this.b) == null) goto L38;
            if (g.P(this.b).groups == null) goto L38;
            Iterator<MyJoinChannelItem> r14 = r12.iterator();
        L10:
            if (r14.hasNext() == false) goto L38;
            MyJoinChannelItem r3 = r14.next();
            Iterator<MyJoinChannelItem> r4 = g.P(this.b).groups.iterator();
        L13:
            if (r4.hasNext() == false) goto L32;
            MyJoinChannelItem r5 = r4.next();
            if (r3 == null) goto L13;
            if (r5 == null) goto L13;
            if (p1.k(r3.cid, r5.cid) == false) goto L13;
            ChannelPluginData r6 = r5.mPluginData;
            if (r6 != null) goto L23;
        L26:
            r3.unreadMsgNum = 0;
        L27:
            r3.lastReadMsgTime = r5.lastReadMsgTime;
            r3.lastestUnReadMsgTs = r5.lastestUnReadMsgTs;
            r3.setLastMsgTips(r5.getLastMsgTips(), true, r5.getLastMsgType(), r5.getLastMsgContent());
            if (com.yy.base.utils.g.e() == false) goto L13;
            long r7 = r3.unreadMsgNum;
            if (r7 <= 0) goto L13;
            m.l("MyJoinedChannelModel", "getControlConfigFromServer unreadMsgNum:%d, cid:%s", new Object[]{Long.valueOf(r7), r3.cid});
            goto L13
        L23:
            if (r6.mode != 1) goto L26;
            r3.unreadMsgNum = r5.unreadMsgNum;
            goto L27
        L32:
            if (r3 == null) goto L10;
            if (r3.source.equals("hago.game") == false) goto L10;
            GameInfo r8 = g.R(this.b, r3.indieGameId);
            if (r8 == null) goto L10;
            r3.indieGameName = r8.getGname();
            goto L10
        }
    }

    class d implements l.f {
        final /* synthetic */ String a;
        final /* synthetic */ NotifyDataDefine.SetName b;
        final /* synthetic */ g c;

        d(g r1, String r2, NotifyDataDefine.SetName r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r5) {
            if (g.P(this.c) != null) goto L5;
            return;
        L5:
            if (g.P(this.c).groups != null) goto L7;
            return;
        L7:
            if (g.P(this.c).groups.size() <= 0) goto L37;
            MyJoinChannelItem r6 = null;
            Iterator<MyJoinChannelItem> r0 = g.P(this.c).groups.iterator();
        L10:
            if (r0.hasNext() == false) goto L18;
            MyJoinChannelItem r1 = r0.next();
            if (r1 == null) goto L10;
            if (p1.k(r1.cid, this.a) == false) goto L10;
            r6 = r1;
        L18:
            if (ChannelDefine.a == true) goto L24;
            Object[] r2 = new Object[2];
            if (r6 == null) goto L22;
            String r3 = r6.toString();
        L23:
            r2[0] = r3;
            r2[1] = this.b;
            m.l("FTRoomGroupMyJoin", "handleNotifySetName find:%s, role:%s", r2);
            goto L24
        L22:
            r3 = "";
        L24:
            if (r6 != null) goto L26;
            return;
        L26:
            if (p1.k(r6.name, this.b.name) == true) goto L39;
            r6.name = this.b.name;
            g.X(this.c);
            g.W(this.c);
            return;
        L39:
            return;
        }
    }

    class e implements l.f {
        final /* synthetic */ g a;

        e(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r1) {
        }
    }

    class f implements l.f {
        final /* synthetic */ g a;

        f(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r1) {
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.myjoin.g$g, reason: collision with other inner class name */
    class RunnableC1712g implements Runnable {
        final /* synthetic */ g a;

        RunnableC1712g(g r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = com.yy.base.utils.json.a.o(g.P(this.a));
            String r1 = n0.g(r0);
            if (p1.k(g.T(this.a), r1) == true) goto L6;
            g.U(this.a, r1);
            com.yy.base.utils.filestorage.b.l().D(true, r0, "MyJoinedChannels_" + g.V(this.a));
            return;
        }
    }

    class h implements l.f {
        final /* synthetic */ g a;

        h(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r2, Exception r3) {
            m.d("MyJoinedChannelModel", "startRefreshUnreadNumInner error:%d!", new Object[]{Integer.valueOf(r2)});
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r2) {
            g.K(this.a, r2);
            g.S(this.a);
        }
    }

    class i implements DefaultWindow.a {
        final /* synthetic */ g a;

        i(g r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(DefaultWindow r4) {
            if (r4 != null) goto L5;
            return;
        L5:
            if (com.yy.appbase.constant.b.c(r4.getName()) == false) goto L8;
        L6:
            g.L(this.a, true);
            g.S(this.a);
            return;
        L8:
            if ((r4 instanceof ChannelWindow) == true) goto L6;
            if ((r4 instanceof JoinedChannelsWindow) == true) goto L6;
            if (com.yy.appbase.constant.b.d(r4.getName()) == true) goto L6;
            m.l("MyJoinedChannelModel", "Window not need Refresh!", new Object[0]);
            g.L(this.a, false);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    public g(com.yy.hiyo.channel.service.request.a r2, long r3, l.c r5) {
        this.i = true;
        this.o = r5;
        this.p = r3;
        this.b = r2;
        this.k = d1.g("cunreadrefresh", true);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    static /* synthetic */ boolean H(g r0) {
        return r0.f;
    }

    static /* synthetic */ boolean I(g r0, boolean r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.channel.base.bean.unreadmsg.c J(g r0) {
        return r0.h0();
    }

    static /* synthetic */ void K(g r0, List r1) {
        r0.Z(r1);
    }

    static /* synthetic */ boolean L(g r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ void M(g r0, HashMap r1) {
        r0.u0(r1);
    }

    static /* synthetic */ boolean N(g r0) {
        return r0.h;
    }

    static /* synthetic */ void O(g r0, List r1, com.yy.hiyo.channel.base.bean.unreadmsg.c r2) {
        r0.b0(r1, r2);
    }

    static /* synthetic */ MyJoinedChannelData P(g r0) {
        return r0.c;
    }

    static /* synthetic */ MyJoinedChannelData Q(g r0, MyJoinedChannelData r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ GameInfo R(g r0, String r1) {
        return r0.e0(r1);
    }

    static /* synthetic */ void S(g r0) {
        r0.w0();
    }

    static /* synthetic */ String T(g r0) {
        return r0.d;
    }

    static /* synthetic */ String U(g r0, String r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ long V(g r2) {
        return r2.p;
    }

    static /* synthetic */ void W(g r0) {
        r0.q0();
    }

    static /* synthetic */ void X(g r0) {
        r0.y0();
    }

    private void Y() {
        com.yy.hiyo.channel.base.bean.unreadmsg.b r0 = c0();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.d(this);
    }

    private void Z(List<MyJoinChannelItem> r18) {
        j r1 = (j) ServiceManagerProxy.d().U(j.class);
        if (r1 != null) goto L6;
        m.l("MyJoinedChannelModel", "cimSource add error service null!", new Object[0]);
        return;
    L6:
        x0();
        Y();
        if (r18 != null) goto L9;
    L22:
        ArrayList r9 = null;
    L23:
        List<MyJoinChannelItem> r8 = this.l;
        if (r8 == null) goto L69;
        if (r8.size() <= 0) goto L69;
        Iterator<MyJoinChannelItem> r10 = this.l.iterator();
        ArrayList r13 = null;
    L29:
        if (r10.hasNext() == false) goto L65;
        MyJoinChannelItem r14 = r10.next();
        if (r14 == null) goto L29;
        if (r9 != null) goto L35;
    L46:
        boolean r5 = false;
    L47:
        if (r5 == true) goto L29;
        if (r13 != null) goto L50;
        r13 = new ArrayList(3);
    L50:
        CInterregion r6 = r14.region;
        if (r6 == null) goto L55;
        String r7 = r6.region;
        if (r7 == null) goto L55;
        String r11 = r7.toLowerCase(Locale.US);
    L57:
        if (TextUtils.isEmpty(r11) == true) goto L59;
    L63:
        r13.add(new com.yy.appbase.data.m(r14.cid, r11));
        goto L29
    L59:
        if (com.yy.base.utils.g.e() == false) goto L63;
        throw new RuntimeException(p1.o("illegal region, uid = %s, cid = %s", new Object[]{com.yy.appbase.account.b.n() + "", r14.cid}));
    L55:
        r11 = null;
        goto L57
    L35:
        if (r9.size() <= 0) goto L46;
        Iterator r15 = r9.iterator();
    L38:
        if (r15.hasNext() == false) goto L46;
        MyJoinChannelItem r12 = (MyJoinChannelItem) r15.next();
        if (r12 == null) goto L38;
        if (p1.m(r14.cid, r12.cid) == false) goto L38;
        r5 = true;
        goto L47
    L65:
        if (r13 == null) goto L67;
        r1.PI(r13);
        m.l("MyJoinedChannelModel", "cimSource delete:%d!", new Object[]{Integer.valueOf(r13.size())});
        goto L69
    L67:
        m.l("MyJoinedChannelModel", "cimSource delete:0!", new Object[0]);
    L69:
        if (r9 != null) goto L71;
    L116:
        m.l("MyJoinedChannelModel", "cimSource add:%d!", new Object[]{0});
    L117:
        this.l = r9;
        return;
    L71:
        if (r9.size() <= 0) goto L116;
        Iterator r16 = r9.iterator();
        ArrayList r17 = null;
    L74:
        if (r16.hasNext() == false) goto L113;
        MyJoinChannelItem r19 = (MyJoinChannelItem) r16.next();
        if (r19 == null) goto L74;
        List<MyJoinChannelItem> r110 = this.l;
        if (r110 != null) goto L81;
    L92:
        boolean r20 = false;
    L93:
        if (r20 == true) goto L74;
        if (r17 != null) goto L97;
        r17 = new ArrayList(8);
    L97:
        CInterregion r111 = r19.region;
        if (r111 == null) goto L102;
        String r112 = r111.region;
        if (r112 == null) goto L102;
        String r113 = r112.toLowerCase(Locale.US);
    L104:
        if (TextUtils.isEmpty(r113) == true) goto L106;
    L110:
        r17.add(new com.yy.appbase.data.m(r19.cid, r113));
        goto L74
    L106:
        if (com.yy.base.utils.g.e() == false) goto L110;
        throw new RuntimeException(p1.o("illegal region, uid = %s, cid = %s", new Object[]{com.yy.appbase.account.b.n() + "", r19.cid}));
    L102:
        r113 = null;
        goto L104
    L81:
        if (r110.size() <= 0) goto L92;
        Iterator<MyJoinChannelItem> r114 = this.l.iterator();
    L84:
        if (r114.hasNext() == false) goto L92;
        MyJoinChannelItem r115 = r114.next();
        if (r115 == null) goto L84;
        if (p1.m(r19.cid, r115.cid) == false) goto L84;
        r20 = true;
        goto L93
    L113:
        if (r17 == null) goto L115;
        r1.og(r17);
        m.l("MyJoinedChannelModel", "cimSource add:%d!", new Object[]{Integer.valueOf(r17.size())});
        goto L117
    L115:
        m.l("MyJoinedChannelModel", "cimSource add:%d!", new Object[]{0});
        goto L117
    L9:
        if (r18.size() <= 0) goto L22;
        Iterator<MyJoinChannelItem> r21 = r18.iterator();
        r9 = null;
    L12:
        if (r21.hasNext() == false) goto L23;
        MyJoinChannelItem r116 = r21.next();
        if (r116 == null) goto L12;
        ChannelPluginData r117 = r116.mPluginData;
        if (r117 == null) goto L12;
        if (r117.mode != 1) goto L12;
        if (r9 != null) goto L21;
        r9 = new ArrayList(8);
    L21:
        r9.add(r116);
        goto L12
    }

    private void a0() {
        m.l("MyJoinedChannelModel", "addWindowMonitor", new Object[0]);
        i r0 = new i(this);
        this.j = r0;
        DefaultWindow.addGlobalMonitor(r0);
    }

    private void b0(List r4, com.yy.hiyo.channel.base.bean.unreadmsg.c r5) {
        com.yy.hiyo.channel.base.bean.unreadmsg.b r0 = c0();
        if (r0 == null) goto L5;
    L11:
        if (r0 != null) goto L13;
        return;
    L13:
        MyJoinedChannelData r1 = this.c;
        if (r1 != null) goto L16;
        ArrayList<MyJoinChannelItem> r2 = new ArrayList();
    L17:
        r0.c(r4, r2, r5);
        return;
    L16:
        r2 = r1.groups;
        goto L17
    L5:
        if (com.yy.base.utils.g.e() == true) goto L11;
        if (kotlin.collections.j.B(com.yy.hiyo.channel.a.a, "im") == true) goto L11;
        throw new RuntimeException("Why is null!");
    }

    private com.yy.hiyo.channel.base.bean.unreadmsg.b c0() {
        if (this.m != null) goto L14;
        com.yy.hiyo.channel.base.bean.unreadmsg.b r0 = ((r) ServiceManagerProxy.getService(r.class)).ve();
        this.m = r0;
        if (r0 != null) goto L14;
        if (com.yy.base.utils.g.e() == true) goto L14;
        if (kotlin.collections.j.B(com.yy.hiyo.channel.a.a, "im") == true) goto L14;
        throw new RuntimeException("Why is null!");
    L14:
        return this.m;
    }

    private void d0(l.f r3) {
        this.b.O(new c(this, r3));
    }

    @Nullable
    private GameInfo e0(String r2) {
        if (this.a != null) goto L5;
        this.a = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
    L5:
        com.yy.hiyo.game.service.i r0 = this.a;
        if (r0 != null) goto L8;
        return null;
    L8:
        return r0.getGameInfoByGid(r2);
    }

    private ArrayList<MyJoinChannelItem> g0(final l.f r3, final boolean r4) {
        MyJoinedChannelData r0 = this.c;
        if (r0 == null) goto L7;
        final ArrayList<MyJoinChannelItem> r1 = r0.groups;
        if (r1 == null) goto L7;
    L9:
        if (this.f == false) goto L24;
        if (r4 == true) goto L12;
    L13:
        if (r3 == null) goto L20;
        if (this.c != null) goto L17;
        ArrayList<MyJoinChannelItem> r5 = new ArrayList(0);
    L18:
        r3.b(r5);
        goto L20
    L17:
        r5 = new ArrayList(r1);
    L20:
        if (this.c == null) goto L23;
        return r1;
    L23:
        return new ArrayList();
    L12:
        if (this.r == true) goto L13;
    L24:
        u.q(new com.yy.hiyo.channel.service.myjoin.b(this, r3, r1, r4));
        if (this.c == null) goto L28;
        return r1;
    L28:
        return new ArrayList();
    L7:
        r1 = new ArrayList();
        goto L9
    }

    private com.yy.hiyo.channel.base.bean.unreadmsg.c h0() {
        return new a(this);
    }

    private /* synthetic */ void k0(l.f r1, ArrayList r2) {
        r1.b(r2);
        MyJoinedChannelData r3 = this.c;
        if (r3 == null) goto L6;
        Z(r3.groups);
        return;
    }

    private static /* synthetic */ void l0(l.f r0, ArrayList r1) {
        r0.b(r1);
    }

    private /* synthetic */ void m0(final l.f r5, final ArrayList r6, boolean r7) {
        if (this.g == true) goto L14;
        String r8 = com.yy.base.utils.filestorage.b.l().t(true, "MyJoinedChannels_" + this.p);
        if (p1.G(r8) == false) goto L9;
        this.d = n0.g(r8);
        MyJoinedChannelData r9 = (MyJoinedChannelData) com.yy.base.utils.json.a.j(r8, MyJoinedChannelData.class);
        this.c = r9;
        if (ChannelDefine.a == true) goto L9;
        m.l("FTRoomGroupMyJoin", "myJoinedGroups fromFile:%s", new Object[]{r9});
    L9:
        this.g = true;
        if (this.c == null) goto L18;
        Runnable r10 = new com.yy.hiyo.channel.service.myjoin.c(this, r5, r6);
    L12:
        u.W(r10);
        d0(null);
        return;
    L18:
        d0(r5);
        return;
    L14:
        if (r7 == true) goto L18;
        if (this.c == null) goto L18;
        r10 = new com.yy.hiyo.channel.service.myjoin.d(r5, r6);
        goto L12
    }

    private /* synthetic */ void n0(HashMap r2) {
        l.c r0 = this.o;
        if (r0 == null) goto L6;
        r0.zC(r2);
        return;
    }

    private /* synthetic */ void o0() {
        String r0 = com.yy.base.utils.json.a.o(this.c);
        String r1 = n0.g(r0);
        if (p1.k(this.d, r1) == true) goto L6;
        this.d = r1;
        com.yy.base.utils.filestorage.b.l().D(true, r0, "MyJoinedChannels_" + this.p);
        return;
    }

    private /* synthetic */ void p0() {
        if (this.q != null) goto L5;
        this.q = u.h(8000, false);
    L5:
        this.q.execute(new RunnableC1712g(this));
    }

    public static /* synthetic */ void q(g r0) {
        r0.p0();
    }

    private void q0() {
        this.r = true;
        l.c r0 = this.o;
        if (r0 == null) goto L6;
        r0.x6();
    L6:
        if (this.h == false) goto L10;
        MyJoinedChannelData r1 = this.c;
        if (r1 == null) goto L10;
        Z(r1.groups);
    L10:
        this.r = false;
    }

    private void r0(MyJoinChannelItem r10, s0 r11) {
        r10.unreadMsgNum = r11.a;
        r10.lastestUnReadMsgTs = r11.b;
        BaseImMsg r0 = r11.c;
        boolean r2 = true;
        int r3 = 0;
        if (r0 == null) goto L7;
        CharSequence r1 = r0.getSessionTips();
        if (r1 != null) goto L9;
        r1 = x0.k(R.string.tips_new_unread_channel_msg);
        m.d("MyJoinedChannelModel", "unreadItemData without session tips!!!:%s", new Object[]{r11.c});
    L9:
        if (com.yy.base.utils.g.e() == false) goto L28;
        long r4 = r10.unreadMsgNum;
        if (r4 <= 0) goto L28;
        m.l("MyJoinedChannelModel", "obtainMyJoinChannelItem unreadMsgNum:%d, cid:%s", new Object[]{Long.valueOf(r4), r10.cid});
    L28:
    L19:
        String r5 = "";
    L20:
        BaseImMsg r12 = r11.c;
        if (r12 != null) goto L24;
        r2 = false;
    L24:
        if (r12 == null) goto L26;
        r3 = r12.getMsgType();
    L26:
        r10.setLastMsgTips(r1, r2, r3, r5);
        return;
    L14:
        if (r11.c.getMsgType() != IMSecType.IST_CHANNEL_IM_REPLY.getValue()) goto L17;
        MsgSection r6 = r11.c.getSections().get(1);     // Catch: Exception -> L19
    L16:
        r5 = r6.getContent();     // Catch: Exception -> L19
        goto L20
    L17:
        r6 = r11.c.getSections().get(0);     // Catch: Exception -> L19
        goto L16
    L7:
        r1 = null;
        goto L9
    }

    public static /* synthetic */ void t(g r0, HashMap r1) {
        r0.n0(r1);
    }

    public static /* synthetic */ void u(g r0, l.f r1, ArrayList r2, boolean r3) {
        r0.m0(r1, r2, r3);
    }

    private void u0(final HashMap<String, s0> r6) {
        MyJoinedChannelData r0 = this.c;
        boolean r3 = true;
        if (r0 != null) goto L5;
    L24:
        m.d("MyJoinedChannelModel", "onRoamingChatResponse myJoinedGroups:%s", new Object[]{r0});
        return;
    L5:
        if (r0.groups == null) goto L24;
        Object[] r1 = new Object[1];
        if (r6 != null) goto L10;
    L12:
        r3 = false;
    L13:
        r1[0] = Boolean.valueOf(r3);
        m.l("MyJoinedChannelModel", "onRoamingChatResponse hasData:%b", r1);
        Iterator<MyJoinChannelItem> r2 = this.c.groups.iterator();
    L15:
        if (r2.hasNext() == false) goto L22;
        MyJoinChannelItem r4 = r2.next();
        if (r4 == null) goto L15;
        s0 r5 = r6.get(r4.cid);
        if (r5 == null) goto L15;
        r0(r4, r5);
        goto L15
    L22:
        u.W(new com.yy.hiyo.channel.service.myjoin.e(this, r6));
        u.q(new com.yy.hiyo.channel.service.myjoin.f(this));
        return;
    L10:
        if (r6.isEmpty() == true) goto L12;
        goto L12
    }

    public static /* synthetic */ void v(l.f r0, ArrayList r1) {
        l0(r0, r1);
    }

    private void w0() {
        int r2 = 0;
        if (this.k == true) goto L7;
        m.l("MyJoinedChannelModel", "stop refresh, switch off!", new Object[0]);
        return;
    L7:
        if (this.i == true) goto L11;
        m.l("MyJoinedChannelModel", "curWinNeedRefresh false!", new Object[0]);
        return;
    L11:
        if (this.h == true) goto L13;
    L32:
        Object[] r0 = new Object[3];
        r0[0] = Integer.valueOf(this.h ? 1 : 0);
        r0[1] = Integer.valueOf(com.yy.base.g.t ? 1 : 0);
        if (com.yy.appbase.account.b.n() > 0) goto L35;
        r2 = 1;
    L35:
        r0[2] = Integer.valueOf(r2);
        m.l("MyJoinedChannelModel", "stop refresh,startRefresh:%d,fore:%d,destoryed:%d", r0);
        return;
    L13:
        if (com.yy.base.g.t == false) goto L32;
        if (com.yy.appbase.account.b.n() <= 0) goto L32;
        MyJoinedChannelData r1 = this.c;
        if (r1 == null) goto L30;
        ArrayList<MyJoinChannelItem> r3 = r1.groups;
        if (r3 == null) goto L30;
        if (r3.size() <= 0) goto L30;
        if (com.yy.hiyo.proto.r.o().v() == true) goto L28;
        m.l("MyJoinedChannelModel", "stop refresh,ws not connect!", new Object[0]);
        return;
    L28:
        m.l("MyJoinedChannelModel", "refresh,unreadnums!", new Object[0]);
        b0(null, h0());
        return;
    L30:
        m.l("MyJoinedChannelModel", "stop refresh,groupsize:0!", new Object[0]);
    }

    public static /* synthetic */ void x(g r0) {
        r0.o0();
    }

    private void x0() {
        com.yy.hiyo.channel.base.bean.unreadmsg.b r0 = c0();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.b(this);
    }

    public static /* synthetic */ void y(g r0, l.f r1, ArrayList r2) {
        r0.k0(r1, r2);
    }

    private void y0() {
        u.q(new com.yy.hiyo.channel.service.myjoin.a(this));
    }

    private void z0(int r5, long r6) {
        m.d("MyJoinedChannelModel", "startRefreshUnreadNumInner!", new Object[0]);
        if (com.yy.appbase.account.b.n() > 0) goto L5;
    L19:
        m.d("MyJoinedChannelModel", "not startRefreshUnreadNumInner!", new Object[0]);
        return;
    L5:
        if (this.h == false) goto L19;
        MyJoinedChannelData r7 = this.c;
        if (r7 == null) goto L14;
        ArrayList<MyJoinChannelItem> r8 = r7.groups;
        if (r8 == null) goto L14;
        if (r8.size() <= 0) goto L14;
        Z(this.c.groups);
        w0();
    L16:
        if (this.j != null) goto L21;
        a0();
        return;
    L21:
        return;
    L14:
        f0(new h(this), false);
        goto L16
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void A(String r1, List r2) {
        com.yy.hiyo.channel.base.callback.e.v(this, r1, r2);
    }

    public void A0(String r19, long r20, long r22, BaseImMsg r24) {
        MyJoinedChannelData r7 = this.c;
        if (r7 == null) goto L60;
        ArrayList<MyJoinChannelItem> r8 = r7.groups;
        if (r8 != null) goto L7;
        return;
    L7:
        if (r8.size() <= 0) goto L62;
        Iterator<MyJoinChannelItem> r9 = this.c.groups.iterator();
    L9:
        CharSequence r10 = null;
        if (r9.hasNext() == false) goto L17;
        MyJoinChannelItem r11 = r9.next();
        if (r11 == null) goto L9;
        if (p1.k(r11.cid, r19) == false) goto L9;
    L18:
        String r12 = "";
        if (r11 == null) goto L48;
        ChannelPluginData r15 = r11.mPluginData;
        if (r15 == null) goto L48;
        if (r15.mode != 1) goto L48;
        if (r11.unreadMsgNum == r20) goto L28;
    L29:
        r11.unreadMsgNum = r20;
        if (r11.lastReadMsgTime > r22) goto L32;
        r11.lastReadMsgTime = r22;
    L32:
        if (r24 == null) goto L34;
        boolean r13 = true;
    L35:
        if (r13 == true) goto L37;
        int r14 = 0;
    L41:
        r11.setLastMsgTips(r10, r13, r14, r12);
        y0();
        s0 r16 = new s0();
        r16.a = r20;
        r16.b = r11.lastestUnReadMsgTs;
        r16.c = r24;
        if (com.yy.base.env.l.E() == false) goto L44;
        m.l("MyJoinedChannelModel", "update unread cid:%s,unreadNum:%d,time:%s", new Object[]{r11.cid, Long.valueOf(r20), String.valueOf(r22)});
        m.l("MyJoinedChannelModel", "updateChannelMsgData unreadMsgNum:%d, cid:%s", new Object[]{Long.valueOf(r20), r11.cid});
    L44:
        l.c r2 = this.o;
        if (r2 == null) goto L64;
        r2.WH(r19, r16);
        return;
    L64:
        return;
    L37:
        if (com.yy.base.utils.r.f(r24.getSections()) == true) goto L39;
        r12 = r24.getSections().get(0).getContent();
    L39:
        r10 = r24.getSessionTips();
        r14 = r24.getMsgType();
        goto L41
    L34:
        r13 = false;
        goto L35
    L28:
        if (r11.lastReadMsgTime != r22) goto L29;
        return;
    L48:
        if (com.yy.base.env.l.E() == false) goto L66;
        Object[] r1 = new Object[3];
        if (r11 == null) goto L52;
        r12 = r11.cid;
    L52:
        r1[0] = r12;
        r1[1] = Long.valueOf(r20);
        r1[2] = String.valueOf(r22);
        m.l("MyJoinedChannelModel", "not update by not baseMode, unread cid:%s,unreadNum:%d,time:%s", r1);
        return;
    L66:
        return;
    L17:
        r11 = null;
        goto L18
    L62:
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.h
    public /* synthetic */ void B(String r1, String r2, BaseImMsg r3) {
        com.yy.hiyo.channel.base.callback.g.a(this, r1, r2, r3);
    }

    public void B0(long r4) {
        if (this.p != r4) goto L5;
        return;
    L5:
        this.p = r4;
        this.c = new MyJoinedChannelData();
        this.d = "";
        this.f = false;
        this.g = false;
        if (this.h == false) goto L9;
        l(-1, 0);
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void C(String r1, NotifyDataDefine.SetHiddenChannelNick r2) {
        com.yy.hiyo.channel.base.callback.e.s(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void D(String r5, NotifyDataDefine.DisbandGroup r6) {
        MyJoinedChannelData r7 = this.c;
        if (r7 == null) goto L26;
        ArrayList<MyJoinChannelItem> r8 = r7.groups;
        if (r8 != null) goto L7;
        return;
    L7:
        if (r8.size() <= 0) goto L28;
        ArrayList<MyJoinChannelItem> r9 = this.c.groups;
        boolean r0 = false;
        Iterator<MyJoinChannelItem> r1 = r9.iterator();
    L10:
        if (r1.hasNext() == false) goto L17;
        MyJoinChannelItem r2 = r1.next();
        if (r2 == null) goto L10;
        if (p1.k(r2.cid, r5) == false) goto L10;
        r9.remove(r2);
        r0 = true;
    L17:
        if (r0 == false) goto L29;
        y0();
        q0();
        return;
    L29:
        return;
    L28:
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void E(String r1, NotifyDataDefine.SetAnnouncement r2) {
        com.yy.hiyo.channel.base.callback.e.l(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void F(String r1, long r2) {
        com.yy.hiyo.channel.base.callback.e.j(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void G(String r1, NotifyDataDefine.InviteApprove r2) {
        com.yy.hiyo.channel.base.callback.e.d(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.k
    public void a(int r9) {
        m.l("MyJoinedChannelModel", "stopRefreshUnreadNum from:%d!", new Object[]{Integer.valueOf(r9)});
        j r1 = (j) ServiceManagerProxy.d().U(j.class);
        x0();
        List<MyJoinChannelItem> r3 = this.l;
        if (r3 != null) goto L5;
    L26:
        this.h = false;
        return;
    L5:
        if (r3.size() <= 0) goto L26;
        ArrayList r4 = new ArrayList();
        Iterator<MyJoinChannelItem> r5 = this.l.iterator();
    L8:
        if (r5.hasNext() == false) goto L25;
        MyJoinChannelItem r6 = r5.next();
        if (r6 == null) goto L8;
        String r7 = null;
        CInterregion r8 = r6.region;
        if (r8 == null) goto L18;
        String r10 = r8.region;
        if (r10 == null) goto L18;
        r7 = r10.toLowerCase(Locale.US);
    L18:
        if (TextUtils.isEmpty(r7) == true) goto L20;
    L24:
        r4.add(new com.yy.appbase.data.m(r6.cid, r7));
        goto L8
    L20:
        if (com.yy.base.utils.g.e() == false) goto L24;
        throw new RuntimeException(p1.o("illegal region, uid = %s, cid = %s", new Object[]{com.yy.appbase.account.b.n() + "", r6.cid}));
    L25:
        r1.PI(r4);
        m.l("MyJoinedChannelModel", "cimSource delete:%d!", new Object[]{Integer.valueOf(this.l.size())});
        this.l.clear();
        goto L26
    }

    @Override // com.yy.hiyo.channel.base.callback.f, com.yy.hiyo.channel.base.callback.h
    public void b(String r6, com.yy.hiyo.channel.base.bean.q r7) {
        if (r7.b != com.yy.hiyo.channel.base.bean.q.b.I) goto L11;
        NotifyDataDefine.UserRoleChange r8 = r7.c.L;
        if (r8 != null) goto L7;
        return;
    L7:
        if (r8.uid == com.yy.appbase.account.b.n()) goto L9;
        return;
    L9:
        j0(r6, r8.roleType);
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void c(String r1, NotifyDataDefine.SetGuestSpeakLimit r2) {
        com.yy.hiyo.channel.base.callback.e.m(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.k
    public void d(String r9, long r10, long r12) {
        m.l("MyJoinedChannelModel", "updateChannelMsgUnreadData:%s, unreadNum:%s, lastReadTime:%s", new Object[]{r9, Long.valueOf(r10), String.valueOf(r12)});
        MyJoinedChannelData r0 = this.c;
        if (r0 == null) goto L35;
        ArrayList<MyJoinChannelItem> r1 = r0.groups;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.size() <= 0) goto L37;
        MyJoinChannelItem r5 = null;
        Iterator<MyJoinChannelItem> r2 = this.c.groups.iterator();
    L10:
        if (r2.hasNext() == false) goto L17;
        MyJoinChannelItem r6 = r2.next();
        if (r6 == null) goto L10;
        if (p1.k(r6.cid, r9) == false) goto L10;
        r5 = r6;
    L17:
        if (r5 != null) goto L19;
        return;
    L19:
        if (r5.unreadMsgNum == r10) goto L21;
    L22:
        r5.unreadMsgNum = r10;
        if (r5.lastReadMsgTime >= r12) goto L25;
        r5.lastReadMsgTime = r12;
    L25:
        y0();
        s0 r13 = new s0();
        r13.a = r10;
        r13.b = r5.lastestUnReadMsgTs;
        m.l("MyJoinedChannelModel", "updateChannelMsgUnreadData unreadMsgNum:%d, cid:%s", new Object[]{Long.valueOf(r5.unreadMsgNum), r5.cid});
        l.c r11 = this.o;
        if (r11 == null) goto L40;
        r11.WH(r9, r13);
        return;
    L40:
        return;
    L21:
        if (r5.lastReadMsgTime != r12) goto L22;
        return;
    L37:
        return;
    }

    @Override // com.yy.hiyo.channel.base.bean.unreadmsg.a
    public void e(List r4) {
        MyJoinedChannelData r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        ArrayList<MyJoinChannelItem> r1 = r0.groups;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.size() < 1) goto L13;
        m.l("MyJoinedChannelModel", "onChangeChatInfo!", new Object[0]);
        b0(r4, h0());
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void f(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.b(this, r1, r2);
    }

    public ArrayList<MyJoinChannelItem> f0(l.f r2, boolean r3) {
        return g0(new b(this, r2, r3), r3);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void g(String r1, NotifyDataDefine.CreateGroup r2) {
        com.yy.hiyo.channel.base.callback.e.h(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void h(String r1, NotifyDataDefine.FamilyShowNotify r2) {
        com.yy.hiyo.channel.base.callback.e.c(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public void i(String r2, NotifyDataDefine.SetName r3) {
        f0(new d(this, r2, r3), false);
    }

    public void i0(boolean r1) {
        if (r1 == false) goto L5;
        w0();
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void j(String r1, NotifyDataDefine.SetPicSendMode r2) {
        com.yy.hiyo.channel.base.callback.e.t(this, r1, r2);
    }

    public void j0(String r6, int r7) {
        MyJoinedChannelData r0 = this.c;
        if (r0 == null) goto L17;
        ArrayList<MyJoinChannelItem> r1 = r0.groups;
        if (r1 == null) goto L17;
        if (r1.size() <= 0) goto L17;
        Iterator<MyJoinChannelItem> r2 = this.c.groups.iterator();
    L10:
        if (r2.hasNext() == false) goto L17;
        MyJoinChannelItem r3 = r2.next();
        if (r3 == null) goto L10;
        if (p1.k(r3.cid, r6) == false) goto L10;
    L19:
        if (ChannelDefine.a == true) goto L25;
        Object[] r8 = new Object[2];
        if (r3 == null) goto L23;
        String r4 = r3.toString();
    L24:
        r8[0] = r4;
        r8[1] = Integer.valueOf(r7);
        m.l("FTRoomGroupMyJoin", "handleNotifySetRole find:%s, role:%d", r8);
        goto L25
    L23:
        r4 = "";
    L25:
        if (r3 != null) goto L27;
        boolean r9 = true;
    L28:
        if (r9 == true) goto L35;
        ChannelUser r10 = r3.myRoleData;
        if (r10 != null) goto L32;
    L34:
        r9 = false;
        goto L35
    L32:
        if (r7 == r10.roleType) goto L34;
        r9 = true;
    L35:
        if (r9 == false) goto L44;
        this.f = false;
        f0(new f(this), true);
        return;
    L44:
        return;
    L27:
        r9 = false;
    L17:
        r3 = null;
        goto L19
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void k(String r1, NotifyDataDefine.SetJoinMode r2) {
        com.yy.hiyo.channel.base.callback.e.n(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.k
    public void l(int r9, long r10) {
        this.h = true;
        m.l("MyJoinedChannelModel", "startRefreshUnreadNum from:%d!", new Object[]{Integer.valueOf(r9)});
        if (com.yy.appbase.account.b.n() > 0) goto L6;
        m.l("MyJoinedChannelModel", "not startRefreshUnreadNum from:%d!", new Object[]{Integer.valueOf(r9)});
        return;
    L6:
        z0(r9, r10);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void m(String r1, NotifyDataDefine.InviteApproveStatus r2) {
        com.yy.hiyo.channel.base.callback.e.e(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void n(String r1, NotifyDataDefine.SetSpeakMode r2) {
        com.yy.hiyo.channel.base.callback.e.q(this, r1, r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(y r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.a == com.yy.framework.core.e.e) goto L6;
        return;
    L6:
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.d() == true) goto L8;
        return;
    L8:
        if (com.yy.base.g.t == false) goto L13;
        if (this.n == false) goto L19;
        this.n = false;
        l(5, 50);
        return;
    L19:
        return;
    L13:
        if (this.h == false) goto L21;
        this.n = true;
        a(5);
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void o(String r1, NotifyDataDefine.SetVoiceEnterMode r2) {
        com.yy.hiyo.channel.base.callback.e.r(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void p(String r1, NotifyDataDefine.SetRole r2) {
        com.yy.hiyo.channel.base.callback.e.p(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void r(String r1, NotifyDataDefine.SetHiddenChannelTitle r2) {
        com.yy.hiyo.channel.base.callback.e.u(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void s(String r1, List r2) {
        com.yy.hiyo.channel.base.callback.e.k(this, r1, r2);
    }

    public void s0(String r2) {
        if (p1.G(r2) == false) goto L6;
        this.f = false;
        f0(new e(this), true);
        return;
    }

    public void t0(String r5, int r6) {
        MyJoinedChannelData r0 = this.c;
        if (r0 == null) goto L32;
        ArrayList<MyJoinChannelItem> r1 = r0.groups;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.size() <= 0) goto L34;
        MyJoinChannelItem r2 = null;
        Iterator<MyJoinChannelItem> r3 = this.c.groups.iterator();
    L10:
        if (r3.hasNext() == false) goto L17;
        MyJoinChannelItem r4 = r3.next();
        if (r4 == null) goto L10;
        if (p1.k(r4.cid, r5) == false) goto L10;
        r2 = r4;
    L17:
        if (r2 == null) goto L35;
        ChannelUser r7 = r2.myRoleData;
        if (r7 != null) goto L21;
        return;
    L21:
        if (r7.msgReceiveMode == r6) goto L37;
        r7.msgReceiveMode = r6;
        y0();
        l.c r8 = this.o;
        if (r8 == null) goto L38;
        r8.j8(r5, r6);
        return;
    L38:
        return;
    L37:
        return;
    L35:
        return;
    L34:
        return;
    }

    public void v0(boolean r1) {
        if (r1 == false) goto L5;
        this.f = false;
        w0();
        return;
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void w(String r1, NotifyDataDefine.ChannelNewPost r2) {
        com.yy.hiyo.channel.base.callback.e.a(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.base.callback.f
    public /* synthetic */ void z(String r1, long r2, boolean r4, long r5) {
        com.yy.hiyo.channel.base.callback.e.g(this, r1, r2, r4, r5);
    }
}
