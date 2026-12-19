package com.yy.hiyo.im.session.controller;

import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.t;
import biz.SourceEntry;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.j;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.o;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.logger.m;
import com.yy.base.sword.SwordHelper;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.im.session.model.ChatSession;
import com.yy.hiyo.im.session.model.e0;
import com.yy.hiyo.im.session.model.f0;
import com.yy.hiyo.im.session.model.l0;
import com.yy.hiyo.im.session.model.p;
import com.yy.hiyo.im.session.model.q;
import com.yy.hiyo.im.session.model.w;
import com.yy.hiyo.im.session.recommend.ChannelGroupRecommendViewModel;
import com.yy.hiyo.im.session.ui.gamehistory.GameHistorySessionWindow;
import com.yy.hiyo.im.session.ui.window.ActivieFriendsWindow;
import com.yy.hiyo.im.session.ui.window.GamePublicSessionWindow;
import com.yy.hiyo.im.session.ui.window.StrangerSessionWindow;
import com.yy.hiyo.im.session.viewmodel.ActiveFriendsViewModel;
import com.yy.hiyo.im.session.viewmodel.BizViewModel;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import com.yy.hiyo.im.session.viewmodel.SuggestedFriendViewModel;
import com.yy.hiyo.im.v;
import com.yy.hiyo.proto.r;
import ikxd.msg.PullType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.bbs.srv.mgr.GetNewPostsNoticeReq;
import net.ihago.bbs.srv.mgr.GetNewPostsNoticeRes;
import net.ihago.bbs.srv.mgr.PostsNotice;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class c extends l implements com.yy.hiyo.im.session.interfaces.g<ChatSession>, com.yy.hiyo.im.session.interfaces.h<ChatSession>, com.yy.hiyo.im.session.base.callback.a, com.yy.hiyo.im.session.base.interfaces.a, ActivieFriendsWindow.b {
    private ChatSessionViewModel a;
    private com.yy.hiyo.im.session.base.interfaces.b b;
    private SuggestedFriendViewModel c;
    private ChannelGroupRecommendViewModel d;
    private ActiveFriendsViewModel f;
    private StrangerSessionWindow g;
    private GameHistorySessionWindow h;
    private ActivieFriendsWindow i;
    private GamePublicSessionWindow j;
    private boolean k;

    class a extends com.yy.hiyo.proto.callback.d<GetNewPostsNoticeRes> {
        final /* synthetic */ c d;

        a(c r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.l("ChatSessionController", "querySquareEntrance retryWhenError code: %s  msg: %s", new Object[]{Integer.valueOf(r4), r3});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("ChatSessionController", "querySquareEntrance retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetNewPostsNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetNewPostsNoticeRes r6, long r7, String r9) {
            if (r.u(r7) == false) goto L9;
            PostsNotice r0 = r6.notice;
            if (r0 == null) goto L9;
            m.l("ChatSessionController", "querySquareEntrance onResponse id: %s content: %s  type: %s", new Object[]{r0.topic_id, r0.content, r0.type});
            if (c.vO(this.d) == null) goto L11;
            c.vO(this.d).fg(r6.notice);
            return;
        L11:
            return;
        L9:
            m.l("ChatSessionController", "querySquareEntrance onResponse error code: %s msg: %s", new Object[]{Long.valueOf(r7), r9});
        }
    }

    public c(com.yy.framework.core.m r2) {
        super(r2);
        this.k = true;
        z.i().p(com.yy.framework.core.e.r, this);
        CO();
    }

    private void AO() {
        if (this.a != null) goto L6;
        this.a = (ChatSessionViewModel) BizViewModel.bf(getActivity(), ChatSessionViewModel.class, getServiceManager(), this.mDialogLinkManager);
        return;
    }

    private void BO() {
        if (this.c != null) goto L6;
        this.c = (SuggestedFriendViewModel) BizViewModel.bf(getActivity(), SuggestedFriendViewModel.class, getServiceManager(), this.mDialogLinkManager);
        return;
    }

    private void CO() {
        AO();
        BO();
        zO();
        yO();
    }

    private static /* synthetic */ void DO(ImModule r4, String r5, j r6, ArrayList r7) {
        boolean r0 = false;
        if (r7 != null) goto L5;
    L29:
        m.l("ChatSessionController", "onLoaded dbList is null", new Object[0]);
        return;
    L5:
        if (r7.size() <= 0) goto L29;
        if (r4 == null) goto L43;
        Iterator r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L26;
        ImMessageDBBean r1 = (ImMessageDBBean) r8.next();
        if (r1 == null) goto L10;
        if (p1.k(r1.getSessionId(), r5) == false) goto L10;
        if (r1.getMsgType() == 8) goto L20;
        if (r1.getMsgType() == 10) goto L20;
    L24:
        r0 = true;
    L20:
        if (TextUtils.isEmpty(r1.getReportContent()) == true) goto L25;
        if (TextUtils.isEmpty(r1.getReportTitle()) == false) goto L24;
    L25:
        r6.z(r1);
        goto L10
    L26:
        if (r0 == true) goto L44;
        r4.w(r5);
        return;
    L44:
        return;
    }

    private /* synthetic */ void EO(com.yy.hiyo.im.r r2) {
        r2.kj().b(PullType.Default.getValue());
        if (this.k == false) goto L6;
        wO();
        this.k = false;
        return;
    }

    private void GO() {
        CO();
        ChatSessionViewModel r0 = this.a;
        if (r0 == null) goto L5;
        r0.t0();
    L5:
        SuggestedFriendViewModel r1 = this.c;
        if (r1 == null) goto L8;
        r1.t0();
    L8:
        com.yy.hiyo.im.session.base.interfaces.b r2 = this.b;
        if (r2 == null) goto L11;
        r2.onShow();
        SwordHelper.checkViewLevelAndOverDraw((ViewGroup) this.b, "HomeChatPage");
        SwordHelper.updateVisibleWindow("HomeChatPage");
    L11:
        JO();
        IO();
        com.yy.hiyo.im.session.report.a.a.a();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "show"));
        ImModule r3 = (ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class);
        com.yy.hiyo.im.session.report.b.a.g(r3.E(), r3.t(), r3.b0());
        ((com.yy.hiyo.im.session.base.b) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.b.class)).bn();
    }

    private int HO(e0 r4) {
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

    private void IO() {
        getServiceManager().d(com.yy.hiyo.im.r.class, new com.yy.hiyo.im.session.controller.a(this));
    }

    private void JO() {
        GetNewPostsNoticeReq r0 = new GetNewPostsNoticeReq.Builder().build();
        r.o().M(r0, new a(this));
    }

    public static /* synthetic */ void tO(ImModule r0, String r1, j r2, ArrayList r3) {
        DO(r0, r1, r2, r3);
    }

    public static /* synthetic */ void uO(c r0, com.yy.hiyo.im.r r1) {
        r0.EO(r1);
    }

    static /* synthetic */ ChatSessionViewModel vO(c r0) {
        return r0.a;
    }

    private void wO() {
        final j r0 = ((o) getServiceManager().U(o.class)).Pk(ImMessageDBBean.class);
        if (r0 != null) goto L5;
        return;
    L5:
        final ImModule r1 = (ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class);
        final String r2 = v.e(com.yy.appbase.account.b.n(), 10);
        r0.F(new b(r1, r2, r0));
    }

    private void xO() {
        if (this.b != null) goto L6;
        CO();
        this.b = new com.yy.hiyo.im.session.ui.window.m(this.mContext, this, this.a, this.d, this.f, this, this, this.mWindowMgr.e().getBaseLayer());
        return;
    }

    private void yO() {
        if (this.f != null) goto L6;
        this.f = (ActiveFriendsViewModel) BizViewModel.bf(getActivity(), ActiveFriendsViewModel.class, getServiceManager(), this.mDialogLinkManager);
        return;
    }

    private void zO() {
        if (this.d != null) goto L6;
        this.d = (ChannelGroupRecommendViewModel) BizViewModel.bf(getActivity(), ChannelGroupRecommendViewModel.class, getServiceManager(), this.mDialogLinkManager);
        return;
    }

    public void FO(View r18, ChatSession r19, int r20) {
        String r6 = "0";
        if ((r19 instanceof e0) == false) goto L45;
        ((e0) r19).W0(0);
        e0 r5 = (e0) r19;
        com.yy.hiyo.im.session.report.b.a.o(r19.getUid(), r19.E(), HO(r5));
        UserOnlineDBBean r0 = r19.H();
        if (r0 != null) goto L7;
    L21:
        String r16 = "3";
        String r1 = "";
    L22:
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L31;
        Relation r3 = r2.zE(r19.getUid()).getRelation();
        if (r3 != Relation.FOLLOW) goto L28;
        String r4 = "2";
    L33:
        if ((r19.q() instanceof ImMessageDBBean) == false) goto L35;
        boolean r7 = !com.yy.base.utils.r.f(((ImMessageDBBean) r19.q()).getTags());
    L36:
        com.yy.yylite.commonbase.hiido.a r8 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "2").p("message_uit_amount_unread", String.valueOf(r19.E()));
        if (r5.P0() <= 0) goto L39;
        r6 = "1";
    L39:
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("is_include_no_action_strategy", r6).p("new_guide_strategy_type", String.valueOf(r5.N0())).p("single_status", r1).p("user_indentity", r4).p("click_part", "2");
        if (r7 == false) goto L42;
        String r10 = "1";
    L43:
        com.yy.yylite.commonbase.hiido.a r11 = r9.p("match_mark", r10);
    L60:
        com.yy.yylite.commonbase.hiido.i.P(r11);
    L83:
        com.yy.hiyo.im.session.report.b.a.k(r19);
        return;
    L42:
        r10 = "2";
        goto L43
    L35:
        r7 = false;
        goto L36
    L28:
        if (r3 != Relation.FRIEND) goto L30;
        r4 = r16;
        goto L33
    L30:
        r4 = "1";
        goto L33
    L31:
        r4 = "";
        goto L33
    L7:
        if (r0.isOnline() == false) goto L21;
        if (r0.isInRoom() == false) goto L14;
        r16 = "3";
        if ("radio_video".equals(r0.getChannelPlugin()) == false) goto L16;
        r1 = r16;
    L16:
        if (r0.isInRoom() == true) goto L18;
    L20:
        r1 = "1";
        goto L22
    L18:
        if ("radio_video".equals(r0.getChannelPlugin()) == false) goto L20;
        r1 = "2";
        goto L22
    L14:
        r16 = "3";
        goto L16
    L45:
        if ((r19 instanceof w) == false) goto L48;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "13").p("message_uit_amount_unread", String.valueOf(r19.E())));
        goto L83
    L48:
        if ((r19 instanceof p) == false) goto L55;
        if (this.h != null) goto L52;
        this.h = new GameHistorySessionWindow(this.mContext, this);
    L52:
        com.yy.framework.core.ui.f r12 = this.mWindowMgr;
        AbstractWindow r13 = this.h;
    L53:
        r12.r(r13, true);
        goto L83
    L55:
        if ((r19 instanceof f0) == false) goto L62;
        t<List<?>> r14 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).a0();
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).k(r19.getSessionId());
        if (this.g != null) goto L59;
        this.g = new StrangerSessionWindow(this.mContext, this, this, r14, this);
    L59:
        this.mWindowMgr.r(this.g, true);
        r11 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, "9").p("message_uit_amount_unread", String.valueOf(r19.E())).p("is_include_no_action_strategy", "0");
        goto L60
    L62:
        if ((r19 instanceof q) == false) goto L65;
    L63:
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).k(r19.getSessionId());
        goto L83
    L65:
        if ((r19 instanceof com.yy.hiyo.im.session.model.r) == false) goto L71;
        t<List<?>> r15 = ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).u();
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).k(r19.getSessionId());
        if (this.j != null) goto L69;
        this.j = new GamePublicSessionWindow(this.mContext, this, this, r15, r19, this);
    L69:
        r12 = this.mWindowMgr;
        r13 = this.j;
        goto L53
    L71:
        if ((r19 instanceof com.yy.hiyo.im.session.model.v) == true) goto L63;
        if ((r19 instanceof l0) == false) goto L78;
        com.yy.yylite.commonbase.hiido.a r17 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click");
        String r21 = "10";
    L76:
        r11 = r17.p(RemoteMessageConst.MSGTYPE, r21).p("message_uit_amount_unread", String.valueOf(r19.E()));
        goto L60
    L78:
        if ((r19 instanceof com.yy.hiyo.im.session.model.c) == false) goto L81;
        r17 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click");
        r21 = "11";
        goto L76
    L81:
        if ((r19 instanceof com.yy.hiyo.im.session.model.j) == false) goto L83;
        r17 = com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click");
        r21 = "12";
        goto L76
    }

    @Override // com.yy.hiyo.im.session.base.callback.a
    public void N() {
        CO();
        ChatSessionViewModel r0 = this.a;
        if (r0 == null) goto L5;
        r0.onWindowAttach();
    L5:
        SuggestedFriendViewModel r1 = this.c;
        if (r1 == null) goto L8;
        r1.onWindowAttach();
    L8:
        ChannelGroupRecommendViewModel r2 = this.d;
        if (r2 == null) goto L12;
        r2.onWindowAttach();
        return;
    }

    @Override // com.yy.hiyo.im.session.interfaces.g
    public /* bridge */ /* synthetic */ void T3(View r1, ChatSession r2, int r3) {
        FO(r1, r2, r3);
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.a
    @NotNull
    public com.yy.hiyo.im.session.base.interfaces.b Tr() {
        xO();
        return this.b;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.a
    public View VI() {
        return new com.yy.hiyo.im.session.ui.window.m(this.mContext, this, this.a, this.d, this.f, this, this, this.mWindowMgr.e().getBaseLayer());
    }

    @Override // com.yy.hiyo.im.session.ui.window.ActivieFriendsWindow.b
    @NotNull
    public com.yy.base.event.kvo.list.a<com.yy.hiyo.im.session.viewmodel.a> Wm() {
        return this.f.m781if().getFriendsList();
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.a
    public void Xv() {
        com.yy.hiyo.im.session.base.interfaces.b r0 = this.b;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        this.b = null;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.a
    public IPanelView c0(com.yy.appbase.ui.panel.b r4) {
        CO();
        return new com.yy.hiyo.im.session.chatpanel.d(this.mContext, r4, this.a.If());
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what == com.yy.hiyo.im.m.q) goto L5;
        return;
    L5:
        if (this.i != null) goto L7;
        this.i = new ActivieFriendsWindow(this.mContext, this);
    L7:
        this.mWindowMgr.r(this.i, true);
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r2) {
        if (r2.what != com.yy.hiyo.im.m.f) goto L5;
        return this;
    L5:
        return null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r6) {
        super.notify(r6);
        int r0 = r6.a;
        if (r0 != com.yy.framework.core.e.r) goto L8;
        com.yy.hiyo.im.session.base.interfaces.b r7 = this.b;
        if (r7 == null) goto L41;
        r7.onLogout();
        return;
    L41:
        return;
    L8:
        if (r0 == com.yy.appbase.notify.a.H) goto L10;
        return;
    L10:
        if ((r6.b instanceof String) == true) goto L12;
        return;
    L12:
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r1 != null) goto L15;
        return;
    L15:
        com.yy.hiyo.channel.base.service.j r8 = r1.tm((String) r6.b);
        if (r8 != null) goto L18;
        return;
    L18:
        com.yy.hiyo.channel.base.service.plugin.a r2 = r8.R2();
        if (r2 != null) goto L21;
        return;
    L21:
        ChannelPluginData r3 = r2.yf();
        if (r3 != null) goto L25;
        return;
    L25:
        if (TextUtils.isEmpty(r3.getPluginId()) == false) goto L27;
        return;
    L27:
        boolean r4 = true;
        boolean r5 = false;
        if (r8.v() != null) goto L30;
        r4 = false;
    L39:
        com.yy.hiyo.im.session.recommend.a.a.b(r3.mode, r4);
        return;
    L30:
        if (r8.v().entry != SourceEntry.SE_SPECIFIC_TYPE_CHANNEL_DDL.getValue()) goto L32;
        r5 = true;
    L32:
        Object r9 = r8.v().getExtra("game_extend", null);
        if ((r9 instanceof String) == true) goto L35;
    L37:
        r4 = r5;
        goto L39
    L35:
        if ("gangup".equals(r9) == false) goto L37;
        d1.x("KEY_TIME_TO_ENTER_MBLL_FROM_DEEPLINK", System.currentTimeMillis());
        goto L39
    }

    @Override // com.yy.hiyo.im.session.ui.window.ActivieFriendsWindow.b
    public void onBack() {
        ActivieFriendsWindow r0 = this.i;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.hiyo.im.session.base.callback.a
    public void onDetached() {
        ChatSessionViewModel r0 = this.a;
        if (r0 == null) goto L5;
        r0.onWindowDetach();
    L5:
        SuggestedFriendViewModel r1 = this.c;
        if (r1 == null) goto L8;
        r1.onWindowDetach();
    L8:
        ChannelGroupRecommendViewModel r2 = this.d;
        if (r2 == null) goto L12;
        r2.onWindowDetach();
        return;
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.a
    public void onHide() {
        ChatSessionViewModel r0 = this.a;
        if (r0 == null) goto L5;
        r0.Ye();
    L5:
        SuggestedFriendViewModel r1 = this.c;
        if (r1 == null) goto L8;
        r1.Ye();
    L8:
        com.yy.hiyo.im.session.base.interfaces.b r2 = this.b;
        if (r2 == null) goto L11;
        r2.onHide();
        SwordHelper.detachViewLevelAndOverDraw((ViewGroup) this.b);
    L11:
        com.yy.hiyo.im.session.base.utils.b.a = false;
        ImModule r3 = (ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class);
        com.yy.hiyo.im.session.report.b.a.h(r3.E(), r3.t(), r3.b0());
    }

    @Override // com.yy.hiyo.im.session.base.interfaces.a
    public void onShow() {
        com.yy.hiyo.im.session.guide.a.a.a();
        GO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r2) {
        super.onWindowAttach(r2);
        if (r2 != this.g) goto L7;
        z r3 = z.i();
        int r0 = com.yy.hiyo.im.session.constant.b.h;
    L5:
        r3.l(y.a(r0));
        return;
    L7:
        if (r2 != this.j) goto L10;
        r3 = z.i();
        r0 = com.yy.hiyo.im.session.constant.b.k;
        goto L5
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r4) {
        super.onWindowDetach(r4);
        StrangerSessionWindow r0 = this.g;
        if (r0 == null) goto L6;
        if (r0 != r4) goto L6;
        this.g = null;
        z.i().l(y.a(com.yy.hiyo.im.session.constant.b.i));
    L6:
        GamePublicSessionWindow r1 = this.j;
        if (r1 == null) goto L10;
        if (r1 != r4) goto L10;
        this.j = null;
        z.i().l(y.a(com.yy.hiyo.im.session.constant.b.l));
    L10:
        ActivieFriendsWindow r2 = this.i;
        if (r2 == null) goto L14;
        if (r2 != r4) goto L14;
        this.i = null;
    L14:
        GameHistorySessionWindow r3 = this.h;
        if (r3 == null) goto L19;
        if (r3 != r4) goto L20;
        this.h = null;
        return;
    L20:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowHidden(AbstractWindow r1) {
        super.onWindowHidden(r1);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).onHide();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r2) {
        super.onWindowShown(r2);
        if (r2 != this.j) goto L6;
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).onShow();
        return;
    }
}
