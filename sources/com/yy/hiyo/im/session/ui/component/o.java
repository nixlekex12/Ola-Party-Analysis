package com.yy.hiyo.im.session.ui.component;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import com.handmark.pulltorefresh.library.PullToRefreshListView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.im.session.databinding.y0;
import com.yy.hiyo.im.session.guide.SessionOperateGuideHandler;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import com.yy.hiyo.im.session.model.f0;
import com.yy.hiyo.im.session.model.l0;
import com.yy.hiyo.im.session.model.w;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class o implements com.yy.hiyo.im.session.interfaces.c, com.yy.hiyo.im.session.ui.adapter.a.InterfaceC1964a {
    private View a;
    private PullToRefreshListView b;
    private com.yy.hiyo.im.session.ui.adapter.a c;
    private int d;
    private int f;
    private SessionOperateGuideHandler g;
    private ViewGroup h;
    private LiveData<Boolean> i;
    private long j;
    private long k;
    private List<ChatSession> l;
    private final Set<String> m;
    private AbsListView.OnScrollListener n;
    private boolean o;
    private d p;

    class a implements AdapterView.OnItemClickListener {
        final /* synthetic */ androidx.lifecycle.t a;
        final /* synthetic */ com.yy.hiyo.im.session.interfaces.g b;
        final /* synthetic */ int c;
        final /* synthetic */ o d;

        a(o r1, androidx.lifecycle.t r2, com.yy.hiyo.im.session.interfaces.g r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r2, View r3, int r4, long r5) {
            if (r4 >= ((ListView) o.e(this.d).getRefreshableView()).getHeaderViewsCount()) goto L5;
            return;
        L5:
            int r6 = r4 - ((ListView) o.e(this.d).getRefreshableView()).getHeaderViewsCount();
            if (o.f(this.d).b.get() == false) goto L8;
            List r7 = o.f(this.d).c();
        L10:
            if (com.yy.base.utils.r.f(r7) == false) goto L12;
            return;
        L12:
            if (r6 >= com.yy.base.utils.r.t(r7)) goto L34;
            ChatSession r8 = (ChatSession) r7.get(r6);
            if (o.f(this.d).b.get() == false) goto L22;
            if (r8.x() == false) goto L18;
            o.g(this.d).remove(r8);
        L19:
            r8.m0(!r8.x());
            return;
        L18:
            o.g(this.d).add(r8);
            goto L19
        L22:
            if (this.b != null) goto L24;
            return;
        L24:
            if (r8.E() <= 0) goto L26;
            com.yy.hiyo.im.session.report.b.a.m(r8);
        L26:
            this.b.T3(r3, r8, r6);
            r8.d0(false);
            ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).L(r8, r3, r4, this.c);
            if ((r8 instanceof com.yy.hiyo.im.session.model.r) == true) goto L29;
            r8.x0(0);
        L29:
            z.i().l(y.a(com.yy.hiyo.im.session.constant.b.b));
            if ((r8 instanceof com.yy.hiyo.im.session.model.c) == false) goto L36;
            z.i().l(y.a(com.yy.appbase.notify.a.j0));
            z.i().l(y.a(com.yy.appbase.notify.a.t0));
            return;
        L36:
            return;
        L34:
            return;
        L8:
            r7 = (List) this.a.f();
            goto L10
        }
    }

    class b implements androidx.lifecycle.u<List<ChatSession>> {
        final /* synthetic */ o a;

        b(o r1) {
            this.a = r1;
        }

        public void a(@Nullable List<ChatSession> r1) {
            o.h(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<ChatSession> r1) {
            a(r1);
        }
    }

    class c implements AbsListView.OnScrollListener {
        final /* synthetic */ o a;

        c(o r1) {
            this.a = r1;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView r1, int r2, int r3, int r4) {
            boolean r5 = o.m(this.a);
            if (r2 != 0) goto L8;
            if (r5 == true) goto L13;
            o.n(this.a, true);
            if (o.o(this.a) == null) goto L14;
            o.o(this.a).b();
            return;
        L14:
            return;
        L13:
            return;
        L8:
            if (r5 == false) goto L16;
            o.n(this.a, false);
            if (o.o(this.a) == null) goto L17;
            o.o(this.a).a();
            return;
        L17:
            return;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView r5, int r6) {
            if (r6 == 0) goto L4;
            return;
        L4:
            if ((System.currentTimeMillis() - o.i(this.a)) >= 1000) goto L7;
            o.j(this.a, System.currentTimeMillis());
            return;
        L7:
            o.j(this.a, System.currentTimeMillis());
            o.k(this.a, r5.getFirstVisiblePosition(), r5.getLastVisiblePosition(), ((ListView) o.e(this.a).getRefreshableView()).getHeaderViewsCount());
            o.l(this.a, r5.getFirstVisiblePosition(), r5.getLastVisiblePosition(), ((ListView) o.e(this.a).getRefreshableView()).getHeaderViewsCount(), ((ListView) o.e(this.a).getRefreshableView()).getFooterViewsCount());
        }
    }

    public interface d {
        void a();

        void b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(Context r3, ViewGroup r4, com.yy.hiyo.im.session.interfaces.g r5, final androidx.lifecycle.t<List<ChatSession>> r6, final com.yy.hiyo.im.session.interfaces.h r7, com.yy.appbase.kvomodule.module.a r8, final int r9) {
        this.l = new LinkedList();
        this.m = new HashSet();
        this.n = new c(this);
        this.o = true;
        this.p = null;
        this.f = r9;
        y0 r10 = (y0) androidx.databinding.g.e(LayoutInflater.from(r3), R.layout.im_session_list, r4, false);
        if (r8 == null) goto L5;
        Map<Integer, Integer> r11 = r8.a();
    L6:
        com.yy.hiyo.im.session.ui.adapter.a r0 = new com.yy.hiyo.im.session.ui.adapter.a(r6, r11);
        this.c = r0;
        r10.M(r0);
        this.a = r10.getRoot();
        PullToRefreshListView r12 = r10.A;
        this.b = r12;
        r12.setPullToRefreshEnabled(false);
        ((ListView) this.b.getRefreshableView()).setSelector(x0.e(R.drawable.bg_item_transparent_selector));
        ((ListView) this.b.getRefreshableView()).setOnScrollListener(this.n);
        ((ListView) this.b.getRefreshableView()).setOnItemClickListener(new a(this, r6, r5, r9));
        ((ListView) this.b.getRefreshableView()).setOnItemLongClickListener(new m(this, r6, r7, r9));
        if (r8 != null) goto L9;
    L11:
        this.c.n(this);
        return;
    L9:
        if (r8.getType() != 0) goto L11;
        r6.k(new b(this));
        goto L11
    L5:
        r11 = new HashMap();
        goto L6
    }

    public o(Context r1, ViewGroup r2, com.yy.hiyo.im.session.interfaces.g r3, androidx.lifecycle.t<List<ChatSession>> r4, com.yy.hiyo.im.session.interfaces.h r5, com.yy.appbase.kvomodule.module.a r6, int r7, ViewGroup r8) {
        this(r1, r2, r3, r4, r5, r6, r7);
        this.h = r8;
    }

    public static /* synthetic */ void b(o r0, Boolean r1) {
        r0.u(r1);
    }

    public static /* synthetic */ void c(o r0, ChatSession r1, int r2, View r3) {
        r0.t(r1, r2, r3);
    }

    public static /* synthetic */ boolean d(o r0, androidx.lifecycle.t r1, com.yy.hiyo.im.session.interfaces.h r2, int r3, AdapterView r4, View r5, int r6, long r7) {
        return r0.s(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ PullToRefreshListView e(o r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.im.session.ui.adapter.a f(o r0) {
        return r0.c;
    }

    static /* synthetic */ List g(o r0) {
        return r0.l;
    }

    static /* synthetic */ void h(o r0) {
        r0.x();
    }

    static /* synthetic */ long i(o r2) {
        return r2.j;
    }

    static /* synthetic */ long j(o r0, long r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void k(o r0, int r1, int r2, int r3) {
        r0.p(r1, r2, r3);
    }

    static /* synthetic */ void l(o r0, int r1, int r2, int r3, int r4) {
        r0.r(r1, r2, r3, r4);
    }

    static /* synthetic */ boolean m(o r0) {
        return r0.o;
    }

    static /* synthetic */ boolean n(o r0, boolean r1) {
        r0.o = r1;
        return r1;
    }

    static /* synthetic */ d o(o r0) {
        return r0.p;
    }

    private void p(int r2, int r3, int r4) {
        if (r3 < 0) goto L16;
        if (r2 <= r4) goto L5;
        int r5 = r2 - r4;
    L6:
        int r6 = r3 - r4;
        if (r5 < 0) goto L18;
        if (r6 >= 0) goto L10;
        return;
    L10:
        if (r5 < this.c.c().size()) goto L12;
        return;
    L12:
        if (r6 < this.c.c().size()) goto L14;
        return;
    L14:
        if (r5 >= (r6 + 1)) goto L22;
        com.yy.hiyo.im.session.report.b.a.a(this.c.c().get(r5));
        r5 = r5 + 1;
        goto L14
    L22:
        return;
    L18:
        return;
    L5:
        r5 = 0;
        goto L6
    }

    private void r(int r2, int r3, int r4, int r5) {
        ArrayList r0 = new ArrayList();
        if (r3 < 0) goto L22;
        if (r2 <= r4) goto L6;
        int r6 = r2 - r4;
    L7:
        int r7 = r3 - r4;
        if (r7 != this.c.c().size()) goto L10;
        r7 = r7 - r5;
    L10:
        if (r6 < 0) goto L19;
        if (r7 < 0) goto L19;
        if (r6 >= this.c.c().size()) goto L19;
        if (r7 >= this.c.c().size()) goto L19;
    L17:
        if (r6 >= (r7 + 1)) goto L19;
        r0.add(this.c.c().get(r6));
        r6 = r6 + 1;
    L19:
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).Q(r0);
        return;
    L6:
        r6 = 0;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ boolean s(androidx.lifecycle.t r1, com.yy.hiyo.im.session.interfaces.h r2, int r3, AdapterView r4, View r5, int r6, long r7) {
        int r8 = r6 - ((ListView) this.b.getRefreshableView()).getHeaderViewsCount();
        List r9 = (List) r1.f();
        if (r6 >= ((ListView) this.b.getRefreshableView()).getHeaderViewsCount()) goto L5;
    L11:
        return true;
    L5:
        if (com.yy.base.utils.r.f(r9) == true) goto L11;
        if (r8 >= r9.size()) goto L11;
        if (r2 == null) goto L11;
        ChatSession r10 = (ChatSession) r9.get(r8);
        com.yy.hiyo.im.session.report.b.a.i(r10);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).t0(r10, r5, r6, r3);
        goto L11
    }

    private /* synthetic */ void t(ChatSession r1, int r2, View r3) {
        if (r1 == null) goto L14;
        if (r2 == 0) goto L5;
        return;
    L5:
        if (r1.E() >= 10) goto L7;
        return;
    L7:
        if (this.h != null) goto L9;
        return;
    L9:
        if (Boolean.TRUE.equals(this.i.f()) == true) goto L11;
        return;
    L11:
        if (this.g != null) goto L19;
        SessionOperateGuideHandler r4 = new SessionOperateGuideHandler(this.h, r3);
        this.g = r4;
        r4.g();
        return;
    L19:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void u(Boolean r5) {
        Boolean r0 = Boolean.FALSE;
        if (r0.equals(r5) == false) goto L8;
        SessionOperateGuideHandler r1 = this.g;
        if (r1 == null) goto L8;
        r1.f();
    L8:
        if (r0.equals(r5) == false) goto L13;
        long r2 = System.currentTimeMillis() - this.k;
        this.k = System.currentTimeMillis();
        if (r2 >= 1000) goto L12;
        return;
    L12:
        p(((ListView) this.b.getRefreshableView()).getFirstVisiblePosition(), ((ListView) this.b.getRefreshableView()).getLastVisiblePosition(), ((ListView) this.b.getRefreshableView()).getHeaderViewsCount());
    L14:
        this.m.clear();
        return;
    L13:
        r(((ListView) this.b.getRefreshableView()).getFirstVisiblePosition(), ((ListView) this.b.getRefreshableView()).getLastVisiblePosition(), ((ListView) this.b.getRefreshableView()).getHeaderViewsCount(), ((ListView) this.b.getRefreshableView()).getFooterViewsCount());
        goto L14
    }

    private int v(e0 r4) {
        int r0 = r4.P0();
        if (r0 > 0) goto L14;
        int r5 = r4.N0();
        if (r5 != 1) goto L7;
        return 4;
    L7:
        if (r5 == 2) goto L11;
        if (r5 != 3) goto L17;
        return 3;
    L17:
        return r0;
    L11:
        return 5;
    L14:
        return r0;
    }

    private void w(ChatSession r19) {
        int r3 = 2;
        if ((r19 instanceof com.yy.hiyo.im.session.model.q) == false) goto L12;
        com.yy.hiyo.im.session.model.q r2 = (com.yy.hiyo.im.session.model.q) r19;
        boolean r9 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).R();
        if (r9 == false) goto L7;
        int r10 = 2;
    L9:
        if (r2.q() == null) goto L156;
        com.yy.hiyo.im.base.p.a.e(r2.q().getReserve1(), r2.q().getReserve3(), "1", r9, r10, r2.q().getJumpType(), r19.E());
    L156:
        return;
    L7:
        r10 = 1;
        goto L9
    L12:
        if ((r19 instanceof com.yy.hiyo.im.session.model.v) == false) goto L31;
        boolean r1 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).Z();
        if (r1 == true) goto L17;
        r3 = 1;
    L17:
        ImMessageDBBean r4 = ((com.yy.hiyo.im.session.model.v) r19).q();
        if (r4 == null) goto L156;
        int r13 = r4.getJumpType();
        int r5 = r4.getReserveInt1();
        String r7 = r4.getReserve1();
        if (r5 == 3) goto L22;
    L24:
        boolean r11 = r1;
        int r12 = r3;
    L25:
        com.yy.hiyo.im.base.p r6 = com.yy.hiyo.im.base.p.a;
        if (r5 != 3) goto L28;
        String r8 = r7;
    L29:
        r6.e(r8, r4.getExtra(), String.valueOf(r4.getReserveInt1()), r11, r12, r13, r19.E());
        goto L156
    L28:
        r8 = r4.getReserve5();
        goto L29
    L22:
        if (r19.E() <= 0) goto L24;
        r11 = false;
        r12 = 5;
        goto L25
    L31:
        if ((r19 instanceof com.yy.hiyo.im.session.model.t) == false) goto L40;
        ChatSession r14 = (com.yy.hiyo.im.session.model.t) r19;
        if (((ImMessageDBBean) r14.q()).getFromType() != 2) goto L35;
        String r15 = "6";
    L36:
        com.yy.yylite.commonbase.hiido.a r16 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, r15);
    L37:
        com.yy.yylite.commonbase.hiido.i.P(r16.p("message_id", ((ImMessageDBBean) r14.q()).getReserve3()).p("message_uit_amount_unread", String.valueOf(r19.E())).p("is_include_no_action_strategy", "0"));
        goto L156
    L35:
        r15 = "5";
        goto L36
    L40:
        if ((r19 instanceof com.yy.hiyo.im.session.model.k) == false) goto L48;
        r14 = (com.yy.hiyo.im.session.model.k) r19;
        ImMessageDBBean r17 = (ImMessageDBBean) r14.q();
        String r18 = String.valueOf(com.yy.hiyo.im.session.localpush.a.a(r17.getReserve1()));
        String r20 = r17.getReserve5();
        if (p1.G(r20) == true) goto L44;
    L46:
        r16 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, r18);
        goto L37
    L44:
        if (p1.S(r20) == false) goto L46;
        r18 = "7";
        goto L46
    L48:
        if ((r19 instanceof com.yy.hiyo.im.session.model.u) == false) goto L50;
        com.yy.hiyo.im.session.report.h.c((com.yy.hiyo.im.session.model.u) r19);
        goto L156
    L50:
        String r110 = "1";
        if ((r19 instanceof e0) == false) goto L97;
        e0 r111 = (e0) r19;
        com.yy.hiyo.im.session.report.b.a.p(r19.getUid(), r19.E(), v(r111));
        UserOnlineDBBean r21 = r19.H();
        String r22 = "3";
        if (r21 != null) goto L55;
    L68:
        String r23 = "";
    L69:
        com.yy.hiyo.relation.base.a r24 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r24 == null) goto L78;
        Relation r25 = r24.zE(r19.getUid()).getRelation();
        if (r25 != Relation.FOLLOW) goto L75;
        r22 = "2";
    L80:
        if ((r19.q() instanceof ImMessageDBBean) == false) goto L82;
        boolean r26 = !com.yy.base.utils.r.f(((ImMessageDBBean) r19.q()).getTags());
    L83:
        com.yy.yylite.commonbase.hiido.a r27 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "2");
        if (r19.N() == false) goto L86;
        String r28 = "1";
    L87:
        com.yy.yylite.commonbase.hiido.a r0 = r27.p("match_mark", r28).p("message_uit_amount_unread", String.valueOf(r19.E()));
        if (r111.P0() <= 0) goto L90;
        String r29 = "1";
    L91:
        com.yy.yylite.commonbase.hiido.a r30 = r0.p("is_include_no_action_strategy", r29).p("new_guide_strategy_type", String.valueOf(r111.N0())).p("single_status", r23).p("user_indentity", r22);
        if (r26 == true) goto L95;
        r110 = "2";
    L95:
        com.yy.yylite.commonbase.hiido.a r31 = r30.p("match_mark", r110);
    L99:
        com.yy.yylite.commonbase.hiido.i.P(r31);
        return;
    L90:
        r29 = "0";
        goto L91
    L86:
        r28 = "2";
        goto L87
    L82:
        r26 = false;
        goto L83
    L75:
        if (r25 == Relation.FRIEND) goto L80;
        r22 = "1";
        goto L80
    L78:
        r22 = "";
        goto L80
    L55:
        if (r21.isOnline() == false) goto L68;
        if (r21.isInRoom() == false) goto L63;
        if ("radio_video".equals(r21.getChannelPlugin()) == false) goto L63;
        r23 = "3";
    L63:
        if (r21.isInRoom() == true) goto L65;
    L67:
        r23 = "1";
        goto L69
    L65:
        if ("radio_video".equals(r21.getChannelPlugin()) == false) goto L67;
        r23 = "2";
        goto L69
    L97:
        if ((r19 instanceof f0) == false) goto L101;
        r31 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "9").p("message_uit_amount_unread", String.valueOf(r19.E())).p("is_include_no_action_strategy", "0");
        goto L99
    L101:
        if ((r19 instanceof l0) == false) goto L105;
        com.yy.yylite.commonbase.hiido.a r32 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show");
        String r33 = "10";
    L103:
        r31 = r32.p(RemoteMessageConst.MSGTYPE, r33).p("message_uit_amount_unread", String.valueOf(r19.E()));
        goto L99
    L105:
        if ((r19 instanceof ChannelEntranceSession) == false) goto L144;
        com.yy.hiyo.im.session.model.e r34 = (com.yy.hiyo.im.session.model.e) r19.q();
        if (r34 == null) goto L158;
        MyJoinChannelItem r35 = r34.a();
        if (r35 != null) goto L111;
        return;
    L111:
        if (r35.source.equals("hago.game") == false) goto L114;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_group_imtab_show").p("gameid", r35.indieGameId));
    L114:
        if (r35.source.equals("hago.channel") == false) goto L160;
        ChannelPluginData r36 = r35.mPluginData;
        if (r36 != null) goto L118;
        return;
    L118:
        if (r36.getPluginId().equals("base") == false) goto L162;
        String r37 = ((ChannelEntranceSession) r19).L0();
        r37.hashCode();
        switch(r37.hashCode()) {
            case -2128349150: goto L134;
            case -595039942: goto L130;
            case 3052376: goto L127;
            case 106437350: goto L123;
            default: goto L121;
        };
    L121:
        r3 = -1;
    L137:
        switch(r3) {
            case 0: goto L142;
            case 1: goto L141;
            case 2: goto L140;
            case 3: goto L139;
            default: goto L138;
        };
    L138:
        String r38 = "";
    L143:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "1").p("im_expose_type", r38).p("message_uit_amount_unread", String.valueOf(r19.E())));
        return;
    L139:
        r38 = "party";
        goto L143
    L140:
        r38 = "voice chat";
        goto L143
    L141:
        r38 = "draw&guess";
        goto L143
    L142:
        r38 = "ludo";
        goto L143
    L123:
        if (r37.equals("party") == false) goto L121;
        r3 = 3;
        goto L137
    L127:
        if (r37.equals("chat") == true) goto L137;
    L130:
        if (r37.equals("nihuawocai_yn") == false) goto L121;
        r3 = 1;
        goto L137
    L134:
        if (r37.equals("ludoyuyinfang") == false) goto L121;
        r3 = 0;
        goto L137
    L162:
        return;
    L160:
        return;
    L158:
        return;
    L144:
        r33 = "13";
        if ((r19 instanceof w) == false) goto L148;
    L146:
        r32 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show");
        goto L103
    L148:
        if ((r19 instanceof com.yy.hiyo.im.session.model.c) == false) goto L151;
        r32 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show");
        r33 = "11";
        goto L103
    L151:
        if ((r19 instanceof com.yy.hiyo.im.session.model.j) == false) goto L154;
        r32 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show");
        r33 = "12";
        goto L103
    L154:
        if ((r19 instanceof com.yy.hiyo.im.session.model.p) == true) goto L146;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x() {
        ListAdapter r0 = ((ListView) this.b.getRefreshableView()).getAdapter();
        if (r0 != null) goto L6;
        return;
    L6:
        if (this.d != r0.getCount()) goto L8;
        return;
    L8:
        this.d = r0.getCount();
        int r1 = r0.getCount();
        int r3 = 0;
        int r4 = 0;
    L9:
        if (r3 >= r1) goto L11;
        View r5 = r0.getView(r3, null, this.b);
        r5.measure(0, 0);
        r4 = r4 + r5.getMeasuredHeight();
        r3 = r3 + 1;
        goto L9
    L11:
        ViewGroup.LayoutParams r2 = this.b.getLayoutParams();
        r2.height = r4 + (((ListView) this.b.getRefreshableView()).getDividerHeight() * (r0.getCount() - 1));
        this.b.setLayoutParams(r2);
    }

    @Override // com.yy.hiyo.im.session.ui.adapter.a.InterfaceC1964a
    public void a(final View r3, final ChatSession r4, final int r5) {
        LiveData<Boolean> r0 = this.i;
        if (r0 != null) goto L5;
        return;
    L5:
        if (Boolean.TRUE.equals(r0.f()) == true) goto L7;
        return;
    L7:
        if (this.m.add(r4.getSessionId()) == false) goto L9;
        w(r4);
    L9:
        r3.post(new l(this, r4, r5, r3));
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public View getRoot() {
        return this.a;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i1() {
        com.yy.hiyo.im.session.ui.adapter.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.h();
        return;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i3() {
        com.yy.hiyo.im.session.ui.adapter.a r0 = this.c;
        if (r0 == null) goto L6;
        r0.j();
        return;
    }

    public PullToRefreshListView q() {
        return this.b;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void setPageCallback(LiveData<Boolean> r2) {
        this.i = r2;
        r2.k(new n(this));
    }

    public void y(d r1) {
        this.p = r1;
    }
}
