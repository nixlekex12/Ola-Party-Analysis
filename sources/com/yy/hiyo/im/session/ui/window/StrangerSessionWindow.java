package com.yy.hiyo.im.session.ui.window;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.t;
import androidx.lifecycle.u;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import com.yy.hiyo.im.session.ui.component.EmptySessionComponent;
import com.yy.hiyo.im.session.ui.component.v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.base.srv.strategy.GetUserStatusRes;
import net.ihago.base.srv.strategy.UserStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class StrangerSessionWindow extends DefaultWindow {
    private v a;
    private EmptySessionComponent b;
    private final String c;
    private t<List<ChatSession>> d;
    private YYFrameLayout f;
    private final SimpleTitleBar g;
    private t<Boolean> h;
    View.OnClickListener i;
    View.OnClickListener j;
    private u<List<ChatSession>> k;
    private Map<Long, Long> l;

    class a implements View.OnClickListener {
        final /* synthetic */ g0 a;
        final /* synthetic */ StrangerSessionWindow b;

        a(StrangerSessionWindow r1, g0 r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            g0 r3 = this.a;
            if (r3 == null) goto L6;
            r3.onWindowExitEvent(true);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ StrangerSessionWindow a;

        b(StrangerSessionWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (StrangerSessionWindow.uc(this.a).n().size() <= 0) goto L5;
            StrangerSessionWindow.wc(this.a);
            return;
        L5:
            StrangerSessionWindow.uc(this.a).v(false, false);
            StrangerSessionWindow.xc(this.a).D3(R.drawable.icon_nav_delete, this.a.j);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ StrangerSessionWindow a;

        c(StrangerSessionWindow r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (StrangerSessionWindow.Ac(this.a).f() != 0) goto L5;
            return;
        L5:
            if (((List) StrangerSessionWindow.Ac(this.a).f()).size() <= 0) goto L10;
            StrangerSessionWindow.xc(this.a).H3(x0.k(R.string.btn_stranger_delete_done), this.a.i);
            StrangerSessionWindow.uc(this.a).v(true, false);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "delete_click"));
            return;
        }
    }

    class d implements u<List<ChatSession>> {
        final /* synthetic */ StrangerSessionWindow a;

        d(StrangerSessionWindow r1) {
            this.a = r1;
        }

        public void a(@Nullable List<ChatSession> r2) {
            if (StrangerSessionWindow.Bc(this.a) != null) goto L5;
            return;
        L5:
            StrangerSessionWindow.Bc(this.a).removeAllViews();
            if (r2 != null) goto L8;
        L11:
            StrangerSessionWindow.Bc(this.a).addView(StrangerSessionWindow.Cc(this.a).getRoot());
            return;
        L8:
            if (r2.isEmpty() == true) goto L11;
            StrangerSessionWindow.Bc(this.a).addView(StrangerSessionWindow.uc(this.a).getRoot());
            StrangerSessionWindow.Ec(this.a);
        }

        @Override // androidx.lifecycle.u
        public /* bridge */ /* synthetic */ void onChanged(@Nullable List<ChatSession> r1) {
            a(r1);
        }
    }

    class e extends com.yy.hiyo.proto.callback.k<GetUserStatusRes> {
        final /* synthetic */ List g;
        final /* synthetic */ Map h;
        final /* synthetic */ StrangerSessionWindow i;

        e(StrangerSessionWindow r1, List r2, Map r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull @NotNull Object r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull @NotNull AndroidMessage r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        public void x(@NonNull @NotNull GetUserStatusRes r11, long r12, String r14) {
            super.w(r11, r12, r14);
            com.yy.base.logger.m.l("StrangerSessionWindow", "getUserDistanceOnline : " + r11.toString(), new Object[0]);
            if (r11.users.size() > 0) goto L5;
            return;
        L5:
            com.yy.base.utils.m.e(((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).birthday);
            int r13 = 0;
        L19:
            if (r13 >= r11.users.size()) goto L24;
            UserStatus r15 = r11.users.get(r13);     // Catch: Exception -> L17
            long r2 = ((Long) this.g.get(r13)).longValue();     // Catch: Exception -> L17
            ChatSession r4 = (ChatSession) this.h.get(Long.valueOf(r2));     // Catch: Exception -> L17
            if (r4 != null) goto L12;
            com.yy.base.logger.m.d("StrangerSessionWindow", "getUserDistanceOnline chatSession is null, uid: " + r2, new Object[0]);     // Catch: Exception -> L17
        L16:
            r13 = r13 + 1;
            goto L19
        L12:
            if (r15.offline_at.longValue() <= 0) goto L14;
            r4.j0(com.yy.hiyo.bbs.base.f.a.d(r15.offline_at));     // Catch: Exception -> L17
        L15:
            StrangerSessionWindow.Fc(this.i).put(Long.valueOf(r2), Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L17
            r4.setDistance("");     // Catch: Exception -> L17
            goto L16
        L14:
            r4.j0("");     // Catch: Exception -> L17
            goto L15
        L24:
            return;
        L17:
            com.yy.base.logger.m.d("StrangerSessionWindow", "", new Object[0]);
        }
    }

    class f implements com.yy.hiyo.im.session.ui.widget.d {
        final /* synthetic */ StrangerSessionWindow a;

        f(StrangerSessionWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.ui.widget.d
        public void a() {
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "delete_confirm_no").p("delete_num", String.valueOf(StrangerSessionWindow.uc(this.a).n().size())));
            StrangerSessionWindow.uc(this.a).v(false, false);
            StrangerSessionWindow.xc(this.a).D3(R.drawable.icon_nav_delete, this.a.j);
        }

        @Override // com.yy.hiyo.im.session.ui.widget.d
        public void b() {
            StrangerSessionWindow.uc(this.a).v(false, true);
            StrangerSessionWindow.xc(this.a).D3(R.drawable.icon_nav_delete, this.a.j);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "delete_confirm_yes").p("delete_num", String.valueOf(StrangerSessionWindow.uc(this.a).n().size())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StrangerSessionWindow(Context r9, g0 r10, com.yy.hiyo.im.session.interfaces.g r11, t<List<ChatSession>> r12, com.yy.hiyo.im.session.interfaces.h r13) {
        super(r9, r10, "StrangerSessionWindow");
        this.c = "StrangerSessionWindow";
        this.h = new t();
        this.i = new b(this);
        this.j = new c(this);
        this.k = new d(this);
        this.l = new HashMap();
        LayoutInflater.from(r9).inflate(R.layout.im_stranger_session_window, getBaseLayer());
        SimpleTitleBar r0 = (SimpleTitleBar) findViewById(R.id.stb);
        this.g = r0;
        r0.C3(R.drawable.icon_nav_back, new a(this, r10));
        r0.setLeftTitle(x0.k(R.string.title_stranger_message));
        this.d = r12;
        YYFrameLayout r2 = (YYFrameLayout) findViewById(R.id.fl_container);
        this.f = r2;
        v r14 = new v(r9, r2, r11, this.d, r13, ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).M(2), 2);
        this.a = r14;
        r14.setPageCallback(this.h);
        EmptySessionComponent r15 = new EmptySessionComponent(r9, this.f, null);
        this.b = r15;
        r15.c(w0.d(80.0f)).b(R.drawable.icon_connect_facebook).d(false).e(w0.d(20.0f)).f(w0.d(14.0f)).g(x0.k(R.string.friends_tips1)).h(x0.k(R.string.no_match_tips)).a(0);
        this.d.j((androidx.lifecycle.n) r9, this.k);
    }

    static /* synthetic */ t Ac(StrangerSessionWindow r0) {
        return r0.d;
    }

    static /* synthetic */ YYFrameLayout Bc(StrangerSessionWindow r0) {
        return r0.f;
    }

    static /* synthetic */ EmptySessionComponent Cc(StrangerSessionWindow r0) {
        return r0.b;
    }

    static /* synthetic */ void Ec(StrangerSessionWindow r0) {
        r0.getUserDistanceOnline();
    }

    static /* synthetic */ Map Fc(StrangerSessionWindow r0) {
        return r0.l;
    }

    private int Ic(e0 r4) {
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

    private void Jc(List<ChatSession> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        Iterator<ChatSession> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L15;
        ChatSession r0 = r7.next();
        if ((r0 instanceof e0) == false) goto L6;
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_show").p(RemoteMessageConst.MSGTYPE, "2").p("message_uit_amount_unread", String.valueOf(r0.E()));
        e0 r2 = (e0) r0;
        if (r2.P0() <= 0) goto L13;
        String r3 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.i.P(r1.p("is_include_no_action_strategy", r3).p("new_guide_strategy_type", String.valueOf(r2.N0())));
        com.yy.hiyo.im.session.report.b.a.p(r0.getUid(), r0.E(), Ic(r2));
        goto L6
    L13:
        r3 = "0";
        goto L14
    }

    private void Kc(List<ChatSession> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        StringBuffer r0 = new StringBuffer();
        Iterator<ChatSession> r9 = r8.iterator();
        String r1 = "0";
        String r2 = "0";
    L6:
        if (r9.hasNext() == false) goto L20;
        ChatSession r3 = r9.next();
        boolean r4 = r3 instanceof e0;
        if (r4 == true) goto L10;
    L12:
        if (r4 == false) goto L17;
        if (((e0) r3).N0() <= 0) goto L17;
        r2 = "1";
    L17:
        if (r0.length() <= 0) goto L19;
        r0.append("#");
    L19:
        r0.append(r3.getUid());
        goto L6
    L10:
        if (((e0) r3).P0() <= 0) goto L12;
        r1 = "1";
        goto L12
    L20:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "stranger_msg_list_show").p("is_include_no_action_strategy", r1).p("is_new_guide_strategy_type", r2).p("stranger_list_uid", r0.toString()));
    }

    private void Mc() {
        getDialogLinkManager().x(new com.yy.hiyo.im.session.ui.widget.c(new f(this)));
    }

    private void getUserDistanceOnline() {
        ArrayList r0 = new ArrayList();
        HashMap r1 = new HashMap();
        Iterator<ChatSession> r2 = this.d.f().iterator();
    L4:
        if (r2.hasNext() == false) goto L15;
        ChatSession r3 = r2.next();
        if ((r3 instanceof e0) == false) goto L4;
        if (com.yy.appbase.account.b.n() == r3.getUid()) goto L4;
        Long r4 = this.l.get(Long.valueOf(r3.getUid()));
        if (r4 == null) goto L13;
        if ((System.currentTimeMillis() - r4.longValue()) <= 60000) goto L4;
    L13:
        r0.add(Long.valueOf(r3.getUid()));
        r1.put(Long.valueOf(r3.getUid()), r3);
        goto L4
    L15:
        if (r0.size() > 0) goto L17;
        return;
    L17:
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Hm(r0, new e(this, r0, r1));
    }

    static /* synthetic */ v uc(StrangerSessionWindow r0) {
        return r0.a;
    }

    static /* synthetic */ void wc(StrangerSessionWindow r0) {
        r0.Mc();
    }

    static /* synthetic */ SimpleTitleBar xc(StrangerSessionWindow r0) {
        return r0.g;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @Nullable
    public View getNeedOffsetView() {
        return getBaseLayer().findViewById(R.id.root);
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        v r0 = this.a;
        if (r0 == null) goto L5;
        r0.i3();
    L5:
        EmptySessionComponent r1 = this.b;
        if (r1 == null) goto L9;
        r1.i3();
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        this.l.clear();
        t<List<ChatSession>> r0 = this.d;
        if (r0 == null) goto L11;
        r0.o(this.k);
        if (this.d.f() == null) goto L10;
        Iterator<ChatSession> r1 = this.d.f().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().d0(false);
    L10:
        this.d = null;
    L11:
        v r2 = this.a;
        if (r2 == null) goto L14;
        r2.i1();
    L14:
        EmptySessionComponent r3 = this.b;
        if (r3 == null) goto L17;
        r3.i1();
    L17:
        this.f = null;
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        this.h.q(Boolean.FALSE);
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        this.h.q(Boolean.TRUE);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023783").p("function_id", "show"));
        t<List<ChatSession>> r0 = this.d;
        if (r0 == null) goto L6;
        Kc(r0.f());
        Jc(this.d.f());
        return;
    }
}
