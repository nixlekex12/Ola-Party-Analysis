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
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.im.session.databinding.y0;
import com.yy.hiyo.im.session.guide.SessionOperateGuideHandler;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import com.yy.hiyo.im.session.model.f0;
import com.yy.hiyo.im.session.model.l0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class v implements com.yy.hiyo.im.session.interfaces.c, com.yy.hiyo.im.session.ui.adapter.a.InterfaceC1964a {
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
    private AbsListView.OnScrollListener m;

    class a implements AdapterView.OnItemClickListener {
        final /* synthetic */ androidx.lifecycle.t a;
        final /* synthetic */ com.yy.hiyo.im.session.interfaces.g b;
        final /* synthetic */ int c;
        final /* synthetic */ v d;

        a(v r1, androidx.lifecycle.t r2, com.yy.hiyo.im.session.interfaces.g r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> r2, View r3, int r4, long r5) {
            if (r4 >= ((ListView) v.e(this.d).getRefreshableView()).getHeaderViewsCount()) goto L5;
            return;
        L5:
            int r6 = r4 - ((ListView) v.e(this.d).getRefreshableView()).getHeaderViewsCount();
            if (v.f(this.d).b.get() == false) goto L8;
            List r7 = v.f(this.d).c();
        L10:
            if (com.yy.base.utils.r.f(r7) == false) goto L12;
            return;
        L12:
            if (r6 >= com.yy.base.utils.r.t(r7)) goto L31;
            ChatSession r8 = (ChatSession) r7.get(r6);
            if (v.f(this.d).b.get() == false) goto L22;
            if (r8.x() == false) goto L18;
            v.g(this.d).remove(r8);
        L19:
            r8.m0(!r8.x());
            return;
        L18:
            v.g(this.d).add(r8);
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
            r8.x0(0);
            z.i().l(y.a(com.yy.hiyo.im.session.constant.b.b));
            if ((r8 instanceof com.yy.hiyo.im.session.model.c) == false) goto L33;
            z.i().l(y.a(com.yy.appbase.notify.a.j0));
            z.i().l(y.a(com.yy.appbase.notify.a.t0));
            return;
        L33:
            return;
        L31:
            return;
        L8:
            r7 = (List) this.a.f();
            goto L10
        }
    }

    class b implements androidx.lifecycle.u<List<ChatSession>> {
        final /* synthetic */ v a;

        b(v r1) {
            this.a = r1;
        }

        public void a(@Nullable List<ChatSession> r1) {
            v.h(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<ChatSession> r1) {
            a(r1);
        }
    }

    class c implements AbsListView.OnScrollListener {
        final /* synthetic */ v a;

        c(v r1) {
            this.a = r1;
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView r1, int r2, int r3, int r4) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView r5, int r6) {
            if (r6 == 0) goto L4;
            return;
        L4:
            if ((System.currentTimeMillis() - v.i(this.a)) >= 1000) goto L7;
            v.j(this.a, System.currentTimeMillis());
            return;
        L7:
            v.j(this.a, System.currentTimeMillis());
            v.k(this.a, r5.getFirstVisiblePosition(), r5.getLastVisiblePosition(), ((ListView) v.e(this.a).getRefreshableView()).getHeaderViewsCount());
            v.l(this.a, r5.getFirstVisiblePosition(), r5.getLastVisiblePosition(), ((ListView) v.e(this.a).getRefreshableView()).getHeaderViewsCount(), ((ListView) v.e(this.a).getRefreshableView()).getFooterViewsCount());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public v(Context r4, ViewGroup r5, com.yy.hiyo.im.session.interfaces.g r6, final androidx.lifecycle.t<List<ChatSession>> r7, final com.yy.hiyo.im.session.interfaces.h r8, com.yy.appbase.kvomodule.module.a r9, final int r10) {
        this.l = new LinkedList();
        this.m = new c(this);
        this.f = r10;
        y0 r11 = (y0) androidx.databinding.g.e(LayoutInflater.from(r4), R.layout.im_session_list, r5, false);
        HashMap r12 = new HashMap();
        r12.put(0, Integer.valueOf(R.layout.im_session_new_strange));
        com.yy.hiyo.im.session.ui.adapter.a r0 = new com.yy.hiyo.im.session.ui.adapter.a(r7, r12);
        this.c = r0;
        r11.M(r0);
        this.a = r11.getRoot();
        PullToRefreshListView r13 = r11.A;
        this.b = r13;
        r13.setPullToRefreshEnabled(false);
        ((ListView) this.b.getRefreshableView()).setSelector(x0.e(R.drawable.bg_item_transparent_selector));
        ((ListView) this.b.getRefreshableView()).setOnScrollListener(this.m);
        ((ListView) this.b.getRefreshableView()).setOnItemClickListener(new a(this, r7, r6, r10));
        ((ListView) this.b.getRefreshableView()).setOnItemLongClickListener(new u(this, r7, r8, r10));
        if (r9 != null) goto L5;
    L7:
        this.c.n(this);
        return;
    L5:
        if (r9.getType() != 0) goto L7;
        r7.k(new b(this));
        goto L7
    }

    public static /* synthetic */ void b(v r0, Boolean r1) {
        r0.r(r1);
    }

    public static /* synthetic */ void c(v r0, ChatSession r1, int r2, View r3) {
        r0.q(r1, r2, r3);
    }

    public static /* synthetic */ boolean d(v r0, androidx.lifecycle.t r1, com.yy.hiyo.im.session.interfaces.h r2, int r3, AdapterView r4, View r5, int r6, long r7) {
        return r0.p(r1, r2, r3, r4, r5, r6, r7);
    }

    static /* synthetic */ PullToRefreshListView e(v r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.im.session.ui.adapter.a f(v r0) {
        return r0.c;
    }

    static /* synthetic */ List g(v r0) {
        return r0.l;
    }

    static /* synthetic */ void h(v r0) {
        r0.u();
    }

    static /* synthetic */ long i(v r2) {
        return r2.j;
    }

    static /* synthetic */ long j(v r0, long r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ void k(v r0, int r1, int r2, int r3) {
        r0.m(r1, r2, r3);
    }

    static /* synthetic */ void l(v r0, int r1, int r2, int r3, int r4) {
        r0.o(r1, r2, r3, r4);
    }

    private void m(int r2, int r3, int r4) {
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

    private void o(int r2, int r3, int r4, int r5) {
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
    private /* synthetic */ boolean p(androidx.lifecycle.t r1, com.yy.hiyo.im.session.interfaces.h r2, int r3, AdapterView r4, View r5, int r6, long r7) {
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

    private /* synthetic */ void q(ChatSession r1, int r2, View r3) {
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
    private /* synthetic */ void r(Boolean r5) {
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
        m(((ListView) this.b.getRefreshableView()).getFirstVisiblePosition(), ((ListView) this.b.getRefreshableView()).getLastVisiblePosition(), ((ListView) this.b.getRefreshableView()).getHeaderViewsCount());
        return;
    L13:
        o(((ListView) this.b.getRefreshableView()).getFirstVisiblePosition(), ((ListView) this.b.getRefreshableView()).getLastVisiblePosition(), ((ListView) this.b.getRefreshableView()).getHeaderViewsCount(), ((ListView) this.b.getRefreshableView()).getFooterViewsCount());
    }

    private int s(e0 r4) {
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

    private void t(ChatSession r15) {
        int r2 = 1;
        if ((r15 instanceof com.yy.hiyo.im.session.model.q) == false) goto L12;
        com.yy.hiyo.im.session.model.q r1 = (com.yy.hiyo.im.session.model.q) r15;
        boolean r8 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).R();
        if (r8 == false) goto L7;
        int r9 = 2;
    L9:
        if (r1.q() == null) goto L100;
        int r10 = r1.q().getJumpType();
        com.yy.hiyo.im.base.p.a.e(r1.q().getReserve1(), r1.q().getReserve3(), "1", r8, r9, r10, r15.E());
        return;
    L100:
        return;
    L7:
        r9 = 1;
        goto L9
    L12:
        if ((r15 instanceof com.yy.hiyo.im.session.model.v) == false) goto L29;
        boolean r0 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).Z();
        if (r0 == false) goto L16;
        r2 = 2;
    L16:
        ImMessageDBBean r3 = ((com.yy.hiyo.im.session.model.v) r15).q();
        if (r3 == null) goto L102;
        int r12 = r3.getJumpType();
        int r4 = r3.getReserveInt1();
        String r6 = r3.getReserve1();
        if (r4 == 3) goto L21;
    L23:
        boolean r11 = r0;
        int r13 = r2;
    L24:
        com.yy.hiyo.im.base.p r5 = com.yy.hiyo.im.base.p.a;
        if (r4 != 3) goto L27;
        String r7 = r6;
    L28:
        r5.e(r7, r3.getExtra(), String.valueOf(r3.getReserveInt1()), r11, r13, r12, r15.E());
        return;
    L27:
        r7 = r3.getReserve5();
        goto L28
    L21:
        if (r15.E() <= 0) goto L23;
        r11 = false;
        r13 = 5;
        goto L24
    L102:
        return;
    L29:
        String r14 = "0";
        if ((r15 instanceof com.yy.hiyo.im.session.model.t) == false) goto L40;
        ChatSession r16 = (com.yy.hiyo.im.session.model.t) r15;
        if (((ImMessageDBBean) r16.q()).getFromType() != 2) goto L34;
        String r17 = "6";
    L35:
        com.yy.yylite.commonbase.hiido.a r18 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, r17);
    L36:
        com.yy.yylite.commonbase.hiido.a r19 = r18.p("message_id", ((ImMessageDBBean) r16.q()).getReserve3());
    L37:
        com.yy.yylite.commonbase.hiido.a r110 = r19.p("message_uit_amount_unread", String.valueOf(r15.E())).p("is_include_no_action_strategy", "0");
    L38:
        com.yy.yylite.commonbase.hiido.i.P(r110);
        return;
    L34:
        r17 = "5";
        goto L35
    L40:
        if ((r15 instanceof com.yy.hiyo.im.session.model.k) == false) goto L48;
        r16 = (com.yy.hiyo.im.session.model.k) r15;
        ImMessageDBBean r20 = (ImMessageDBBean) r16.q();
        String r21 = String.valueOf(com.yy.hiyo.im.session.localpush.a.a(r20.getReserve1()));
        String r22 = r20.getReserve5();
        if (p1.G(r22) == true) goto L44;
    L46:
        r18 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, r21);
        goto L36
    L44:
        if (p1.S(r22) == false) goto L46;
        r21 = "7";
        goto L46
    L48:
        if ((r15 instanceof com.yy.hiyo.im.session.model.u) == false) goto L51;
        com.yy.hiyo.im.session.report.h.c((com.yy.hiyo.im.session.model.u) r15);
        return;
    L51:
        if ((r15 instanceof e0) == false) goto L57;
        e0 r23 = (e0) r15;
        com.yy.hiyo.im.session.report.b.a.p(r15.getUid(), r15.E(), s(r23));
        com.yy.yylite.commonbase.hiido.a r111 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "2").p("message_uit_amount_unread", String.valueOf(r15.E()));
        if (r23.P0() <= 0) goto L55;
        r14 = "1";
    L55:
        r110 = r111.p("is_include_no_action_strategy", r14).p("new_guide_strategy_type", String.valueOf(r23.N0()));
        goto L38
    L57:
        if ((r15 instanceof f0) == false) goto L60;
        r19 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "9");
        goto L37
    L60:
        if ((r15 instanceof l0) == false) goto L63;
        r110 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "10").p("message_uit_amount_unread", String.valueOf(r15.E()));
        goto L38
    L63:
        if ((r15 instanceof ChannelEntranceSession) == false) goto L106;
        com.yy.hiyo.im.session.model.e r24 = (com.yy.hiyo.im.session.model.e) r15.q();
        if (r24 == null) goto L107;
        MyJoinChannelItem r25 = r24.a();
        if (r25 != null) goto L69;
        return;
    L69:
        if (r25.source.equals("hago.game") == false) goto L72;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_group_imtab_show").p("gameid", r25.indieGameId));
    L72:
        if (r25.source.equals("hago.channel") == true) goto L74;
        return;
    L74:
        if (r25.mPluginData.getPluginId().equals("base") == false) goto L110;
        String r26 = ((ChannelEntranceSession) r15).L0();
        r26.hashCode();
        String r112 = "party";
        switch(r26.hashCode()) {
            case -2128349150: goto L90;
            case -595039942: goto L87;
            case 3052376: goto L83;
            case 106437350: goto L79;
            default: goto L77;
        };
    L77:
        r2 = -1;
    L93:
        switch(r2) {
            case 0: goto L97;
            case 1: goto L96;
            case 2: goto L95;
            case 3: goto L98;
            default: goto L94;
        };
    L94:
        r112 = "";
        goto L98
    L95:
        r112 = "voice chat";
        goto L98
    L96:
        r112 = "draw&guess";
        goto L98
    L97:
        r112 = "ludo";
    L98:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "1").p("im_expose_type", r112).p("message_uit_amount_unread", String.valueOf(r15.E())));
        return;
    L79:
        if (r26.equals("party") == false) goto L77;
        r2 = 3;
        goto L93
    L83:
        if (r26.equals("chat") == false) goto L77;
        r2 = 2;
        goto L93
    L87:
        if (r26.equals("nihuawocai_yn") == true) goto L93;
    L90:
        if (r26.equals("ludoyuyinfang") == false) goto L77;
        r2 = 0;
        goto L93
    L110:
        return;
    L107:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u() {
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
        if (Boolean.TRUE.equals(r0.f()) == false) goto L9;
        t(r4);
        r3.post(new s(this, r4, r5, r3));
        return;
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

    public List<ChatSession> n() {
        return this.l;
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void setPageCallback(LiveData<Boolean> r2) {
        this.i = r2;
        r2.k(new t(this));
    }

    public void v(boolean r4, boolean r5) {
        if (r4 == false) goto L7;
        Iterator<ChatSession> r0 = this.c.c().iterator();
    L5:
        if (r0.hasNext() == false) goto L7;
        ChatSession r1 = r0.next();
        r1.m0(true);
        this.l.add(r1);
    L7:
        this.c.b.set(r4);
        if (this.c.b.get() == false) goto L10;
        this.c.l();
    L11:
        if (r4 == true) goto L22;
        if (r5 == false) goto L18;
        ArrayList r6 = new ArrayList(this.l.size());
        Iterator<ChatSession> r7 = this.l.iterator();
    L15:
        if (r7.hasNext() == false) goto L17;
        r6.add(r7.next().getSessionId());
        goto L15
    L17:
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).i0(r6);
        return;
    L18:
        this.l.clear();
        return;
    L22:
        return;
    L10:
        this.c.k();
        goto L11
    }
}
