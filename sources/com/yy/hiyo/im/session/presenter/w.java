package com.yy.hiyo.im.session.presenter;

import android.content.SharedPreferences;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import biz.IMSecType;
import com.live.party.R;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.ActMsg;
import net.ihago.channel.srv.callact.Uri;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class w extends com.yy.hiyo.im.session.presenter.f {
    private static boolean r;
    private final com.yy.hiyo.im.session.bean.f d;
    private final com.yy.hiyo.im.session.bean.e f;
    private boolean g;
    private final Object h;
    private final Set<ChannelEntranceSession> i;
    private final Set<String> j;
    private boolean k;
    private boolean l;
    private final com.yy.base.taskexecutor.g m;
    private volatile boolean n;

    @Nullable
    private SharedPreferences o;

    @Nullable
    private SharedPreferences p;
    private final com.yy.hiyo.channel.base.l.c q;

    class a implements com.yy.hiyo.channel.base.l.c {
        final /* synthetic */ w a;

        a(w r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void Ej() {
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "onControlConfigChange", new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void WH(String r5, com.yy.hiyo.channel.base.bean.s0 r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "onMyJoinedChannelsUnreadNumChange cid:%s, unreadNums:%d", new Object[]{r5, Long.valueOf(r6.a)});
            ChatSession r7 = w.L(this.a, r5, (int) r6.a, r6.c, null);
            if (r7 == null) goto L7;
            this.a.b.h(r7);
        L7:
            this.a.l0();
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void j8(String r3, int r4) {
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "onChannelMsgReceiveModeChange cid:%s, mode:%d", new Object[]{r3, Integer.valueOf(r4)});
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void x6() {
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "onMyJoinedChannelsListChange", new Object[0]);
            w.K(this.a, true);
        }

        @Override // com.yy.hiyo.channel.base.l.c
        public void zC(HashMap<String, com.yy.hiyo.channel.base.bean.s0> r13) {
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "onMyJoinedChannelsUnreadNumChange unreadNums:%s", new Object[]{r13});
            Set<String> r1 = r13.keySet();
            if (com.yy.base.utils.r.f(r1) == false) goto L5;
            return;
        L5:
            ArrayList r4 = new ArrayList();
            Iterator<String> r2 = r1.iterator();
        L7:
            if (r2.hasNext() == false) goto L24;
            String r5 = r2.next();
            com.yy.hiyo.channel.base.bean.s0 r6 = r13.get(r5);
            if (r6 == null) goto L7;
            BaseImMsg r7 = r6.c;
            if (r7 == null) goto L15;
            if (r7.isValid() == true) goto L15;
            w.N(this.a, r5, r6);
        L15:
            int r8 = (int) r6.a;
            ChatSession r9 = w.L(this.a, r5, r8, r6.c, null);
            if (r9 == null) goto L19;
            r4.add(r9);
        L19:
            if (com.yy.base.utils.g.e() == false) goto L7;
            if (r6.a <= 0) goto L7;
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "onMyJoinedChannelsUnreadNumChange cid:%s, %d", new Object[]{r5, Integer.valueOf(r8)});
            goto L7
        L24:
            if (com.yy.base.utils.r.f(r4) == true) goto L26;
            this.a.b.a(r4);
        L26:
            this.a.l0();
        }
    }

    class b implements com.yy.hiyo.channel.base.l.f {
        final /* synthetic */ w a;

        b(w r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void a(int r1, Exception r2) {
        }

        @Override // com.yy.hiyo.channel.base.l.f
        public void b(ArrayList<MyJoinChannelItem> r8) {
            HashSet r0 = new HashSet();
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "pullMyJoinChannels:%s", new Object[]{r8});
            if (r8 != null) goto L5;
        L59:
            Object r9 = w.Q(this.a);
            monitor-enter(r9);
            w.S(this.a).clear();     // Catch: Throwable -> L65
            w.S(this.a).addAll(r0);     // Catch: Throwable -> L65
            w.T(this.a, true);     // Catch: Throwable -> L65
            this.a.l0();     // Catch: Throwable -> L65
            monitor-exit(r9);     // Catch: Throwable -> L65
            w.U(this.a);
            return;
        L65:
            th = move-exception;
            throw th;
        L5:
            if (r8.isEmpty() == true) goto L59;
            ArrayList r1 = new ArrayList();
            Iterator<MyJoinChannelItem> r10 = r8.iterator();
        L8:
            if (r10.hasNext() == false) goto L58;
            MyJoinChannelItem r2 = r10.next();
            if (r2 == null) goto L8;
            if (w.O() == true) goto L18;
            if (com.yy.base.utils.r.e(r2.getLastStorageMsgTips()) == true) goto L8;
        L18:
            if (r2.version != 0) goto L23;
            if (r2.getLastMsgTips().equals(com.yy.base.utils.x0.k(R.string.tips_new_unread_channel_msg)) == true) goto L8;
        L23:
            if (r2.version != 0) goto L29;
            ChannelPluginData r4 = r2.mPluginData;
            if (r4 == null) goto L29;
            if (r4.mode != 1) goto L8;
        L29:
            r0.add(r2.cid);
            ChatSession r5 = this.a.v(r2.cid);
            com.yy.hiyo.im.session.model.e r6 = new com.yy.hiyo.im.session.model.e();
            r6.b(r2);
            if (r5 == null) goto L41;
            r5.D0(r6);
            if (r2.version != 1) goto L56;
            ChannelPluginData r7 = r2.mPluginData;
            if (r7 == null) goto L56;
            if (r7.mode == 1) goto L56;
            if (r5.getSessionId().equals(r2.cid) == false) goto L56;
            this.a.b.l(r5, true);
        L56:
            if (r5 == null) goto L8;
            r1.add(r5);
            goto L8
        L41:
            if (r2.version != 1) goto L56;
            ChannelPluginData r11 = r2.mPluginData;
            if (r11 == null) goto L56;
            if (r11.mode != 1) goto L56;
            if (w.P(this.a, r2) == true) goto L56;
            r5 = new ChannelEntranceSession(r6);
            Object r3 = w.Q(this.a);
            monitor-enter(r3);
            w.R(this.a).add(r5);     // Catch: Throwable -> L53
            monitor-exit(r3);     // Catch: Throwable -> L53
        L53:
            th = move-exception;
            throw th;
        L58:
            this.a.b.a(r1);
            goto L59
        }
    }

    class c implements com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a {
        final /* synthetic */ ChatSession a;
        final /* synthetic */ w b;

        c(w r1, ChatSession r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.framework.core.ui.dialog.popmenu.a.InterfaceC0858a
        public void onClick() {
            com.yy.hiyo.im.session.report.b.a.j(this.a, "2");
            this.b.s(this.a);
        }
    }

    class d implements com.yy.hiyo.channel.base.service.v0.g {
        final /* synthetic */ ChatSession a;
        final /* synthetic */ boolean b;
        final /* synthetic */ w c;

        d(w r1, ChatSession r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.g
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.v0.g
        public void c(String r1, boolean r2) {
            this.a.p0(this.b);
            this.c.b.h(this.a);
        }
    }

    class e implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ w b;

        e(w r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.utils.r.f(this.a) == true) goto L17;
            ArrayList r0 = new ArrayList(this.a);
            Object r1 = w.Q(this.b);
            monitor-enter(r1);
            Iterator r2 = r0.iterator();     // Catch: Throwable -> L14
        L8:
            if (r2.hasNext() == false) goto L12;
            ChatSession r3 = (ChatSession) r2.next();     // Catch: Throwable -> L14
            if ((r3 instanceof ChannelEntranceSession) == false) goto L8;
            w.R(this.b).add((ChannelEntranceSession) r3);     // Catch: Throwable -> L14
            goto L8
        L12:
            monitor-exit(r1);     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            throw th;
        L17:
            w.M(this.b, true);
            w.U(this.b);
        }
    }

    class f implements Runnable {
        final /* synthetic */ w a;

        class a implements Runnable {
            final /* synthetic */ ChatSession a;
            final /* synthetic */ f b;

            a(f r1, ChatSession r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("ChannelEntranceSessionP", "checkDeleteNotJoinChannel remove:%s", new Object[]{this.a.getSessionId()});
                if (w.O() == false) goto L5;
                this.b.a.b.g(this.a, true, false);
                return;
            L5:
                this.b.a.b.l(this.a, false);
            }
        }

        class b implements Runnable {
            final /* synthetic */ ChatSession a;
            final /* synthetic */ f b;

            b(f r1, ChatSession r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.logger.m.l("ChannelEntranceSessionP", "checkDeleteNotJoinChannel remove:%s", new Object[]{this.a.getSessionId()});
                this.b.a.b.g(this.a, true, false);
            }
        }

        f(w r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = w.Q(this.a);
            monitor-enter(r0);
            HashSet r1 = new HashSet();     // Catch: Throwable -> L25
            Iterator r2 = w.R(this.a).iterator();     // Catch: Throwable -> L25
        L6:
            if (r2.hasNext() == false) goto L13;
            ChatSession r3 = (ChatSession) r2.next();     // Catch: Throwable -> L25
            if (r3 == null) goto L6;
            if (w.S(this.a).contains(r3.getSessionId()) == true) goto L6;
            r1.add(r3);     // Catch: Throwable -> L25
            com.yy.base.taskexecutor.u.W(new a(this, r3));     // Catch: Throwable -> L25
            goto L6
        L13:
            if (w.O() == false) goto L22;
            Iterator<ChatSession> r4 = this.a.b.e().iterator();     // Catch: Throwable -> L25
        L16:
            if (r4.hasNext() == false) goto L22;
            ChatSession r5 = r4.next();     // Catch: Throwable -> L25
            if (r5 == null) goto L16;
            if (w.S(this.a).contains(r5.getSessionId()) == true) goto L16;
            r1.add(r5);     // Catch: Throwable -> L25
            com.yy.base.taskexecutor.u.W(new b(this, r5));     // Catch: Throwable -> L25
        L22:
            w.R(this.a).removeAll(r1);     // Catch: Throwable -> L25
            monitor-exit(r0);     // Catch: Throwable -> L25
            return;
        L25:
            th = move-exception;
            throw th;
        }
    }

    class g implements com.yy.appbase.callback.b<List<com.yy.hiyo.channel.base.bean.plugins.d>> {
        final /* synthetic */ w a;

        g(w r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<com.yy.hiyo.channel.base.bean.plugins.d> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
        }

        public void a(List<com.yy.hiyo.channel.base.bean.plugins.d> r4, Object... r5) {
            Iterator<com.yy.hiyo.channel.base.bean.plugins.d> r6 = r4.iterator();
        L4:
            if (r6.hasNext() == false) goto L12;
            com.yy.hiyo.channel.base.bean.plugins.d r7 = r6.next();
            String r0 = r7.a();
            String r8 = r7.b();
            ChatSession r1 = this.a.v(r0);
            if ((r1 instanceof ChannelEntranceSession) == false) goto L4;
            ChannelEntranceSession r2 = (ChannelEntranceSession) r1;
            if (r8.equals(r2.L0()) == true) goto L4;
            r2.Y0(r8);
            this.a.m0(r2);
            this.a.b.h(r2);
            com.yy.base.logger.m.l("ChannelEntranceSessionP", "update channel status cid " + r0 + " " + r8, new Object[0]);
            goto L4
        }
    }

    static {
        r = com.yy.base.utils.d1.g("chat_session_unread_opt", true);
    }

    public w() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(9, com.yy.hiyo.im.session.model.e.class, ChannelEntranceSession.class);
        this.g = false;
        this.h = new Object();
        this.i = new HashSet();
        this.j = new HashSet();
        this.k = false;
        this.l = false;
        this.m = com.yy.base.taskexecutor.u.h(120000, false);
        this.n = false;
        this.q = new a(this);
    }

    public static /* synthetic */ void D(MyJoinChannelItem r0, ChatSession r1, String r2, ChannelInfo r3) {
        a0(r0, r1, r2, r3);
    }

    public static /* synthetic */ Boolean E(MyJoinChannelItem r0) {
        return e0(r0);
    }

    public static /* synthetic */ void F(w r0, ChatSession r1) {
        r0.b0(r1);
    }

    public static /* synthetic */ Boolean G(MyJoinChannelItem r0) {
        return g0(r0);
    }

    public static /* synthetic */ void H(w r0) {
        r0.f0();
    }

    public static /* synthetic */ void I(w r0, ChatSession r1) {
        r0.c0(r1);
    }

    public static /* synthetic */ void J(w r0, ChatSession r1) {
        r0.d0(r1);
    }

    static /* synthetic */ void K(w r0, boolean r1) {
        r0.h0(r1);
    }

    static /* synthetic */ ChatSession L(w r0, String r1, int r2, BaseImMsg r3, MyJoinChannelItem r4) {
        return r0.n0(r1, r2, r3, r4);
    }

    static /* synthetic */ boolean M(w r0, boolean r1) {
        r0.k = r1;
        return r1;
    }

    static /* synthetic */ void N(w r0, String r1, com.yy.hiyo.channel.base.bean.s0 r2) {
        r0.Y(r1, r2);
    }

    static /* synthetic */ boolean O() {
        return r;
    }

    static /* synthetic */ boolean P(w r0, MyJoinChannelItem r1) {
        return r0.Z(r1);
    }

    static /* synthetic */ Object Q(w r0) {
        return r0.h;
    }

    static /* synthetic */ Set R(w r0) {
        return r0.i;
    }

    static /* synthetic */ Set S(w r0) {
        return r0.j;
    }

    static /* synthetic */ boolean T(w r0, boolean r1) {
        r0.l = r1;
        return r1;
    }

    static /* synthetic */ void U(w r0) {
        r0.V();
    }

    private void V() {
        if (this.b != null) goto L5;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "checkDeleteNotJoinChannel mHasUpdateShow:%b,mHasPullMyJoinChannel:%b, callback is Null!", new Object[]{Boolean.valueOf(this.k), Boolean.valueOf(this.l)});
    L7:
        if (this.k == true) goto L9;
        return;
    L9:
        if (this.l == true) goto L11;
        return;
    L11:
        if (this.b == null) goto L16;
        com.yy.base.taskexecutor.u.q(new f(this));
        return;
    L16:
        return;
    L5:
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "checkDeleteNotJoinChannel mHasUpdateShow:%b,mHasPullMyJoinChannel:%b", new Object[]{Boolean.valueOf(this.k), Boolean.valueOf(this.l)});
        goto L7
    }

    @Nullable
    private String W(String r6) {
        if (com.yy.appbase.account.b.n() != 0) goto L5;
        return null;
    L5:
        return com.yy.appbase.account.b.n() + r6;
    }

    private com.yy.hiyo.channel.base.l X() {
        return (com.yy.hiyo.channel.base.l) ServiceManagerProxy.d().U(com.yy.hiyo.channel.base.l.class);
    }

    private void Y(String r7, com.yy.hiyo.channel.base.bean.s0 r8) {
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "handle invalid msg", new Object[0]);
        ChatSession r1 = v(r7);
        if (r1 != null) goto L5;
        return;
    L5:
        MyJoinChannelItem r2 = ((ChannelEntranceSession) r1).q().a();
        if (r2 != null) goto L8;
        return;
    L8:
        int r4 = (int) r8.a;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "handle invalid msg: joinchannel item type " + r7 + " " + r2.getLastMsgType(), new Object[0]);
        if (i0(r2) == false) goto L14;
        ChatSession<?> r9 = n0(r7, r4, r8.c, r2);
        if (r9 == null) goto L15;
        this.b.h(r9);
        return;
    L15:
        return;
    }

    private boolean Z(MyJoinChannelItem r4) {
        return com.yy.base.utils.d1.g("local_delete_join_channel" + r4.cid + com.yy.appbase.account.b.n(), false);
    }

    private static /* synthetic */ void a0(MyJoinChannelItem r0, ChatSession r1, String r2, ChannelInfo r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (com.yy.base.utils.p1.G(r3.avatar) == false) goto L7;
        String r4 = r3.avatar;
        r0.channelAvatar = r4;
        r1.setAvatarUrl(r4);
    L7:
        if (com.yy.base.utils.p1.G(r3.name) == false) goto L11;
        String r5 = r3.name;
        r0.name = r5;
        r1.v0(r5);
        return;
    }

    private /* synthetic */ void b0(ChatSession r4) {
        com.yy.hiyo.im.session.report.b.a.j(r4, "1");
        s(r4);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r4.getSessionId());
        if ((r4.q() instanceof com.yy.hiyo.im.session.model.e) == true) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.im.session.model.e) r4.q()).a() == null) goto L9;
        com.yy.base.utils.d1.u("local_delete_join_channel" + ((com.yy.hiyo.im.session.model.e) r4.q()).a().cid + com.yy.appbase.account.b.n(), true);
        return;
    }

    private /* synthetic */ void c0(ChatSession r4) {
        boolean r0 = !r4.Q();
        r4.s0(r0);
        r4.l0(System.currentTimeMillis());
        if (r0 == false) goto L5;
        int r1 = 5;
    L6:
        r4.k0(r1);
        this.b.h(r4);
        com.yy.hiyo.im.session.report.b r2 = com.yy.hiyo.im.session.report.b.a;
        if (r4.Q() == false) goto L9;
        String r3 = "10";
    L10:
        r2.j(r4, r3);
        return;
    L9:
        r3 = "9";
        goto L10
    L5:
        r1 = 0;
        goto L6
    }

    private /* synthetic */ void d0(ChatSession r4) {
        boolean r0 = !r4.z();
        X().tm(r4.getSessionId()).u3().Fd(r0, new d(this, r4, r0));
    }

    private static /* synthetic */ Boolean e0(MyJoinChannelItem r2) {
        if (r2.source.equals("hago.game") == true) goto L5;
    L8:
        boolean r3 = true;
    L10:
        return Boolean.valueOf(r3);
    L5:
        if (r2.transClient == true) goto L8;
        r3 = false;
        goto L10
    }

    private /* synthetic */ void f0() {
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "refresh channel status", new Object[0]);
        ArrayList r0 = new ArrayList();
        if (this.j.isEmpty() == false) goto L11;
        Iterator<MyJoinChannelItem> r1 = X().s7(null, false).iterator();
    L6:
        if (r1.hasNext() == false) goto L15;
        MyJoinChannelItem r2 = r1.next();
        if (TextUtils.isEmpty(r2.cid) == true) goto L6;
        r0.add(r2.cid);
    L15:
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        Objects.requireNonNull(r3);
        r3.Lv(r0, new g(this));
        com.yy.base.taskexecutor.u.r(new u(this), 120000);
        return;
    L11:
        Object r4 = this.h;
        monitor-enter(r4);
        r0.addAll(this.j);     // Catch: Throwable -> L17
        monitor-exit(r4);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    private static /* synthetic */ Boolean g0(MyJoinChannelItem r2) {
        if (r2.source.equals("hago.game") == true) goto L5;
    L8:
        boolean r3 = true;
    L10:
        return Boolean.valueOf(r3);
    L5:
        if (r2.transClient == true) goto L8;
        r3 = false;
        goto L10
    }

    private void h0(boolean r4) {
        X().zu(new b(this), r4, new r());
    }

    private boolean i0(MyJoinChannelItem r2) {
        if (r2.getLastMsgType() != IMSecType.IST_SET_BULLETIN.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    private ChatSession<?> n0(String r19, int r20, BaseImMsg r21, MyJoinChannelItem r22) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "updateUnReadMsg cid:%s, unread:%d", new Object[]{r19, Integer.valueOf(r20)});
    L6:
        if (com.yy.base.utils.p1.E(r19) == false) goto L8;
        return null;
    L8:
        ChatSession<?> r4 = v(r19);
        ArrayList<MyJoinChannelItem> r9 = X().zu(null, false, new t());
        if (r22 == null) goto L11;
        r9.clear();
        r9.add(r22);
    L11:
        if (r9 != null) goto L13;
    L120:
        return null;
    L13:
        if (r9.isEmpty() == true) goto L120;
        Iterator<MyJoinChannelItem> r0 = r9.iterator();
    L16:
        if (r0.hasNext() == false) goto L45;
        MyJoinChannelItem r10 = r0.next();
        if (r == true) goto L22;
        if (com.yy.base.utils.r.e(r10.getLastStorageMsgTips()) == true) goto L16;
    L22:
        int r11 = r10.version;
        if (r11 != 1) goto L32;
        ChannelPluginData r12 = r10.mPluginData;
        if (r12 == null) goto L32;
        if (r12.mode == 1) goto L32;
        if (r4 == null) goto L16;
        if (r4.getSessionId().equals(r10.cid) == false) goto L16;
        this.b.l(r4, true);
    L32:
        if (r11 != 0) goto L38;
        ChannelPluginData r13 = r10.mPluginData;
        if (r13 == null) goto L38;
        if (r13.mode != 1) goto L16;
    L38:
        if (r11 != 0) goto L43;
        if (r10.getLastMsgTips().equals(com.yy.base.utils.x0.k(R.string.tips_new_unread_channel_msg)) == true) goto L16;
    L43:
        if (r19.equals(r10.cid) == false) goto L16;
    L46:
        if (r10 == null) goto L120;
        com.yy.hiyo.im.session.model.e r1 = new com.yy.hiyo.im.session.model.e();
        r1.b(r10);
        if (r4 != null) goto L58;
        ChannelPluginData r8 = r10.mPluginData;
        if (r8 == null) goto L64;
        if (r8.mode != 1) goto L64;
        if (Z(r10) == false) goto L56;
        if (r20 <= 0) goto L64;
    L56:
        r4 = new ChannelEntranceSession(r1);
        com.yy.base.utils.d1.u("local_delete_join_channel" + r10.cid + com.yy.appbase.account.b.n(), false);
    L64:
        if ((r4 instanceof ChannelEntranceSession) == false) goto L118;
        ChannelEntranceSession r14 = (ChannelEntranceSession) r4;
        MyJoinChannelItem r15 = r14.q().a();
        if (r20 <= 0) goto L117;
        SharedPreferences r2 = this.p;
        if (r15.getLastMsgType() != IMSecType.IST_TAT.getValue()) goto L71;
    L72:
        String r16 = r15.getLastMsgContent();
        JSONObject r17 = com.yy.base.utils.json.a.f(r16);     // Catch: Exception -> L85
        if (r17.has("uid") == false) goto L86;
        long r18 = r17.getLong("uid");     // Catch: Exception -> L85
        if (r2 == null) goto L86;
        if (r18 != com.yy.appbase.account.b.n()) goto L86;
        CharSequence r3 = r14.q().a().getLastMsgTips();     // Catch: Exception -> L85
        r14.X = r3;     // Catch: Exception -> L85
        if (r3 == null) goto L117;
        String r110 = W(r19);     // Catch: Exception -> L85
        if (r110 == null) goto L117;
        r2.edit().putString(r110, r3.toString()).apply();     // Catch: Exception -> L85
    L86:
        if (r2 == null) goto L93;
        String r5 = W(r19);
        if (r5 == null) goto L93;
        String r6 = r2.getString(r5, "");
        if (TextUtils.isEmpty(r6) == true) goto L93;
        r14.X = r6;
    L93:
        if (r15.getLastMsgType() != IMSecType.IST_CHANNEL_CALLACT.getValue()) goto L105;
        ActMsg r7 = (ActMsg) new com.google.gson.e().l(r15.getLastMsgContent(), ActMsg.class);     // Catch: Exception -> L102
        if (r7.uri.intValue() == Uri.UriActCreate.getValue()) goto L97;
        r7.uri.intValue();     // Catch: Exception -> L102
        Uri.UriActEnd.getValue();     // Catch: Exception -> L102
        goto L105
    L97:
        if (com.yy.base.utils.d1.g("k_i_l_c_a_t_i_show" + r7.act_create_msg.act_info.act_id, false) == true) goto L99;
        r14.Y = true;     // Catch: Exception -> L102
        ActInfo r23 = r7.act_create_msg.act_info;     // Catch: Exception -> L102
        r14.Z = r23.name;     // Catch: Exception -> L102
        r14.a0 = r23.act_id;     // Catch: Exception -> L102
        goto L117
    L99:
        r14.Y = false;     // Catch: Exception -> L102
    L102:
        e = move-exception;
        com.yy.base.logger.m.e("cpt", e);
    L105:
        if (r15.getLastMsgType() != IMSecType.IST_SET_BULLETIN.getValue()) goto L117;
        if (r21 == null) goto L117;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "check bulletin", new Object[0]);
        String r24 = r15.getLastMsgContent();
        List<MsgSection> r25 = r21.getSections();     // Catch: Exception -> L116
        if (r25 == null) goto L117;
        if (r25.isEmpty() == true) goto L117;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "check bulletin2", new Object[0]);     // Catch: Exception -> L116
        String r26 = com.yy.base.utils.json.a.f(r25.get(0).getContent()).optString("bulletin");     // Catch: Exception -> L116
        String r27 = com.yy.appbase.account.b.n() + r19;     // Catch: Exception -> L116
        if (this.o == null) goto L117;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "check bulletin3", new Object[0]);     // Catch: Exception -> L116
        this.o.edit().putString(r27, r26).apply();     // Catch: Exception -> L116
        r14.b0 = true;     // Catch: Exception -> L116
        r14.c0 = r26;     // Catch: Exception -> L116
    L116:
        com.yy.base.logger.m.d("update unRead msg", "解析msg出现问题 msg:%s", new Object[]{r24});
    L85:
        com.yy.base.logger.m.d("update unRead msg", "解析msg出现问题 msg:%s", new Object[]{r16});
        goto L86
    L71:
        if (r15.getLastMsgType() != IMSecType.IST_CHANNEL_IM_REPLY.getValue()) goto L86;
    L117:
        m0(r14);
    L118:
        com.yy.hiyo.im.session.report.b.a.b(r4);
        return r4;
    L58:
        if ((r4 instanceof ChannelEntranceSession) == false) goto L64;
        if (((ChannelEntranceSession) r4).Z0(r10) == false) goto L62;
        r4.D0(r1);
        goto L64
    L62:
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "do not need to update!!!!", new Object[0]);
        goto L64
    L45:
        r10 = null;
        goto L46
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r4, com.yy.hiyo.im.session.h.a r5) {
        super.C(r4, r5);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.M, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.e, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.j, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.i, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.O, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.S, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.I0, this);
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.H, this);
        com.yy.base.utils.g1 r6 = com.yy.base.utils.g1.a;
        this.o = r6.e(r4.getContext(), "im_channel_annoucement", 0);
        this.p = r6.e(r4.getContext(), "im_channel_at_me", 0);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void a() {
        this.n = true;
        l0();
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void b() {
        this.n = false;
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(ChatSession r3) {
        return r3.getUid();
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(final ChatSession r4, View r5, int r6, int r7) {
        super.j(r4, r5, r6, r7);
        if ((r4 instanceof ChannelEntranceSession) == false) goto L19;
        Object r8 = r4.q();
        if ((r8 instanceof com.yy.hiyo.im.session.model.e) == false) goto L20;
        final MyJoinChannelItem r9 = ((com.yy.hiyo.im.session.model.e) r8).a();
        if (r9 != null) goto L9;
        return;
    L9:
        if (r9.ownerUid != com.yy.appbase.account.b.n()) goto L11;
        String r10 = "4";
    L12:
        EnterParam r11 = EnterParam.of(r9.cid).Z(27).a0(new EntryInfo(FirstEntType.IM, "1", r10)).V();
        Message r12 = Message.obtain();
        r12.what = com.yy.appbase.a.d.f;
        r12.obj = r11;
        ChannelPluginData r0 = r9.mPluginData;
        if (r0 == null) goto L15;
        r11.setExtra("pluginType", Integer.valueOf(r0.mode));
    L15:
        com.yy.framework.core.v.r().v(r12);
        r4.x0(0);
        this.b.h(r4);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r9.cid).x().qa(new s(r9, r4));
        if (r9.source.equals("hago.game") == false) goto L22;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_group_imtab_click").p("gameid", r9.indieGameId));
        return;
    L22:
        return;
    L11:
        r10 = "3";
        goto L12
    L20:
        return;
    }

    public void j0(boolean r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public boolean k(ChatSession r4) {
        if (com.yy.base.utils.d1.g("local_delete_join_channel" + r4.getSessionId() + com.yy.appbase.account.b.n(), false) == false) goto L9;
        if (r4.E() > 0) goto L9;
        return true;
    L9:
        return super.k(r4);
    }

    public void k0(boolean r4) {
        if (this.g == false) goto L6;
        return;
    L6:
        if (X() != null) goto L13;
        if (com.yy.base.utils.g.e() == true) goto L11;
        return;
    L11:
        throw new RuntimeException("channelService not found");
    L13:
        if (r4 == false) goto L15;
        X().dg().l(3, 5000);
        return;
    L15:
        X().dg().a(3);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void l(List<ChatSession> r2, List<ChatSession> r3) {
        com.yy.base.taskexecutor.u.q(new e(this, r3));
        if (ServiceManagerProxy.d() == null) goto L6;
        ServiceManagerProxy.d().d(com.yy.hiyo.channel.base.service.f0.class, new v());
        return;
    }

    public void l0() {
        if (this.n == true) goto L5;
        return;
    L5:
        this.m.execute(new q(this));
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(final ChatSession r4, View r5, int r6, int r7) {
        ArrayList r8 = new ArrayList();
        com.yy.framework.core.ui.dialog.popmenu.a r9 = u(new n(this, r4));
        com.yy.framework.core.ui.dialog.popmenu.a r10 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_ignore), 4, new c(this, r4));
        if ((r4 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L5;
    L14:
        r8.add(r9);
        if (r4.E() <= 0) goto L18;
        r8.add(r10);
    L18:
        if ((r4 instanceof ChannelEntranceSession) == true) goto L20;
    L28:
        A(r8);
        return;
    L20:
        if (r4.Q() == false) goto L22;
        int r11 = R.string.btn_msg_cancel_stick_top;
    L23:
        r8.add(new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r11), 4, new o(this, r4)));
        if (r4.z() == false) goto L26;
        int r12 = R.string.im_close_disturb_mode;
    L27:
        r9 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(r12), 4, new p(this, r4));
    L9:
        r8.add(r9);
        goto L28
    L26:
        r12 = R.string.im_open_disturb_mode;
        goto L27
    L22:
        r11 = R.string.btn_msg_stick_top;
        goto L23
    L5:
        if ((r4 instanceof ChannelEntranceSession) == true) goto L14;
        if ((r4 instanceof com.yy.hiyo.im.session.model.j) == true) goto L9;
        if (r4.E() <= 0) goto L13;
        r8.add(r10);
        goto L28
    }

    public void m0(ChannelEntranceSession r2) {
        if (TextUtils.isEmpty(r2.X) == true) goto L7;
        ChannelEntranceSession.MsgStyle r0 = ChannelEntranceSession.MsgStyle.AT_ME;
    L5:
        r2.X0(r0);
        return;
    L7:
        if (r2.Y == false) goto L10;
        r0 = ChannelEntranceSession.MsgStyle.ACTIVITY;
        goto L5
    L10:
        if (r2.b0 == false) goto L13;
        r0 = ChannelEntranceSession.MsgStyle.ANNOUNCEMENT;
        goto L5
    L13:
        if (TextUtils.isEmpty(r2.L0()) == true) goto L15;
        r0 = ChannelEntranceSession.MsgStyle.CHANNEL_STATE;
        goto L5
    L15:
        r0 = ChannelEntranceSession.MsgStyle.NONE;
        goto L5
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r12) {
        int r0 = r12.a;
        if (r0 != com.yy.appbase.notify.a.M) goto L10;
        Object r1 = r12.b;
        if ((r1 instanceof Boolean) == false) goto L10;
        if (((Boolean) r1).booleanValue() == false) goto L79;
    L19:
        h0(true);
        return;
    L79:
        return;
    L10:
        if (r0 != com.yy.framework.core.e.e) goto L17;
        Object r2 = r12.b;
        if ((r2 instanceof Boolean) == false) goto L17;
        if (((Boolean) r2).booleanValue() == true) goto L19;
        return;
    L17:
        if (r0 != com.yy.framework.core.e.j) goto L21;
        X().dH(this.q);
        goto L19
    L21:
        if (r0 != com.yy.appbase.notify.a.O) goto L24;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "升级", new Object[0]);
        goto L19
    L24:
        if (r0 != com.yy.hiyo.im.q.i) goto L31;
        Object r3 = r12.b;
        if ((r3 instanceof String) == false) goto L82;
        com.yy.base.logger.m.l("ChannelEntranceSessionP", "IM_IGNORE_SINGLE_SESSION_UNREAD %s", new Object[]{(String) r3});
        ChatSession r13 = v((String) r12.b);
        if ((r13 instanceof ChannelEntranceSession) == false) goto L83;
        X().dg().d(r13.getSessionId(), 0, Math.max(com.yy.base.utils.s1.k(), System.currentTimeMillis()));
        return;
    L83:
        return;
    L82:
        return;
    L31:
        if (r0 != com.yy.appbase.notify.a.S) goto L40;
        Object r14 = r12.b;
        if ((r14 instanceof String) == false) goto L85;
        ChatSession r15 = v((String) r14);
        if ((r15 instanceof ChannelEntranceSession) == false) goto L86;
        com.yy.hiyo.im.session.h.a r4 = this.b;
        if (r4 == null) goto L87;
        r4.l(r15, true);
        return;
    L87:
        return;
    L86:
        return;
    L85:
        return;
    L40:
        if (r0 == com.yy.appbase.notify.a.I0) goto L19;
        if (r0 != com.yy.appbase.notify.a.H) goto L89;
        Object r16 = r12.b;
        if ((r16 instanceof String) == true) goto L47;
        return;
    L47:
        String r17 = (String) r16;
        ChatSession r5 = v(r17);
        if (r5 != null) goto L50;
        return;
    L50:
        ChannelEntranceSession r6 = (ChannelEntranceSession) r5;
        if (r6.q() != null) goto L53;
        return;
    L53:
        MyJoinChannelItem r7 = r6.q().a();
        r6.X = "";
        if (this.p == null) goto L58;
        String r8 = W(r17);
        if (r8 == null) goto L58;
        this.p.edit().remove(r8).apply();
    L58:
        r6.b0 = false;
        r6.c0 = "";
        SharedPreferences r9 = this.o;
        if (r9 == null) goto L77;
        r9.edit().remove(com.yy.appbase.account.b.n() + r17).apply();
    L77:
        r6.Y = false;     // Catch: Exception -> L76
        if (TextUtils.isEmpty(r7.getLastMsgContent()) == true) goto L74;
        String r18 = null;
        if (TextUtils.isEmpty(r6.a0) == false) goto L70;
        ActMsg r10 = (ActMsg) new com.google.gson.e().l(r7.getLastMsgContent(), ActMsg.class);     // Catch: Exception -> L76
        if (r10 == null) goto L72;
        if (r10.uri.intValue() != Uri.UriActCreate.getValue()) goto L72;
        r18 = r10.act_create_msg.act_info.act_id;     // Catch: Exception -> L76
    L72:
        if (TextUtils.isEmpty(r18) == true) goto L74;
        com.yy.base.utils.d1.u("k_i_l_c_a_t_i_show" + r18, true);     // Catch: Exception -> L76
        r6.Y = false;     // Catch: Exception -> L76
        goto L74
    L70:
        r18 = r6.a0;     // Catch: Exception -> L76
    L74:
        m0(r6);
        return;
    }
}
