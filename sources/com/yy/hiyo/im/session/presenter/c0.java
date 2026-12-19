package com.yy.hiyo.im.session.presenter;

import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.notify.NotifyPushToastInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class c0 extends f {
    private com.yy.hiyo.im.session.bean.f d;
    private com.yy.hiyo.im.session.bean.e f;

    public c0() {
        this.d = new com.yy.hiyo.im.session.bean.f(0, 0);
        this.f = new com.yy.hiyo.im.session.bean.e(12, ImMessageDBBean.class, com.yy.hiyo.im.session.model.k.class);
    }

    public static /* synthetic */ void D(ChatSession r0) {
        F(r0);
    }

    public static /* synthetic */ void E(ChatSession r0) {
        G(r0);
    }

    private static /* synthetic */ void F(ChatSession r2) {
        com.yy.hiyo.im.session.report.b.a.j(r2, "1");
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w(r2.getSessionId());
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.a(com.yy.hiyo.im.session.constant.b.b));
    }

    private static /* synthetic */ void G(ChatSession r2) {
        com.yy.hiyo.im.session.report.b.a.j(r2, "2");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.i, r2.getSessionId()));
    }

    private boolean H(Object r3) {
        if ((r3 instanceof ImMessageDBBean) == true) goto L5;
        return true;
    L5:
        if (((ImMessageDBBean) r3).getMsgType() != 48) goto L10;
        return false;
    L10:
        return true;
    }

    private void I(ImMessageDBBean r7) {
        if (H(r7) == false) goto L5;
        return;
    L5:
        ImMessageDBBean r0 = ImMessageDBBean.copy(r7);
        if (TextUtils.isEmpty(r0.getSessionId()) == false) goto L9;
        return;
    L9:
        if (com.yy.base.utils.r.e(r7.getReserve1()) == false) goto L12;
        com.yy.base.logger.m.d("CommonMsgPushPresenter", "onReceiveImMessage but jumpUrl is null!!!!", new Object[0]);
        return;
    L12:
        String r1 = r0.getSessionId();
        com.yy.base.logger.m.l("CommonMsgPushPresenter", "onReceiveImMessage sessionId %s", new Object[]{r1});
        ChatSession r2 = v(r1);
        if (r2 != null) goto L15;
        r2 = new com.yy.hiyo.im.session.model.k(r0);
    L16:
        this.b.q(r2);
        if (com.yy.base.g.t == true) goto L19;
    L21:
        com.yy.hiyo.im.session.report.b.a.b(r2);
        return;
    L19:
        if (com.yy.base.utils.p1.K(r7.getReserve4(), false) == false) goto L21;
        J(r7);
        goto L21
    L15:
        r2.D0(r0);
        goto L16
    }

    private void J(ImMessageDBBean r4) {
        com.yy.base.logger.m.l("CommonMsgPushPresenter", "need showFloatView!!!!", new Object[0]);
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.MSG_SHOW_NOTIFY_TOAST;
        NotifyPushToastInfo r1 = new NotifyPushToastInfo();
        r1.setJumpType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r1.setPushType(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        r1.setJumpUri(r4.getReserve1());
        r1.setImgUrl(r4.getImageUrl());
        r1.setPushTittle(r4.getReserve2());
        r1.setPushContent(r4.getContent());
        r1.setButtonText(com.yy.base.utils.x0.k(R.string.im_push_join));
        r1.setSource(r4.getSource());
        Bundle r5 = new Bundle();
        r5.putSerializable("base_toast_info_type", r1);
        r0.setData(r5);
        com.yy.framework.core.v.r().v(r0);
    }

    @Override // com.yy.hiyo.im.session.presenter.f
    public void C(com.yy.framework.core.m r1, com.yy.hiyo.im.session.h.a r2) {
        super.C(r1, r2);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.a, this);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.c, this);
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.e c() {
        return this.f;
    }

    @Override // com.yy.hiyo.im.session.h
    public long f(ChatSession r3) {
        return 0;
    }

    @Override // com.yy.hiyo.im.session.h
    public com.yy.hiyo.im.session.bean.f i() {
        return this.d;
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void j(ChatSession r8, View r9, int r10, int r11) {
        super.j(r8, r9, r10, r11);
        r8.x0(0);
        com.yy.hiyo.im.session.model.k r12 = (com.yy.hiyo.im.session.model.k) r8;
        r12.q().setRead(true);
        r12.E0();
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).m(r8);
        String r13 = r12.q().getReserve1();
        com.yy.base.logger.m.l("CommonMsgPushPresenter", "handleClickItem to jump Url: %s", new Object[]{r13});
        ((com.yy.appbase.service.i0) ServiceManagerProxy.d().U(com.yy.appbase.service.i0.class)).nO(r13);
        com.yy.yylite.commonbase.hiido.i.P(com.yy.yylite.commonbase.hiido.a.o().d("20023781").p("function_id", "message_click").p(RemoteMessageConst.MSGTYPE, String.valueOf(com.yy.hiyo.im.session.localpush.a.a(r13))).p("message_id", r12.q().getReserve3()));
        String r14 = Uri.parse(r13).getQueryParameter(RemoteMessageConst.Notification.CHANNEL_ID);     // Catch: Exception -> L11
        if (com.yy.base.utils.p1.G(r14) == false) goto L15;
        SharedPreferences r15 = com.yy.base.utils.g1.d();     // Catch: Exception -> L11
        if (r15 == null) goto L16;
        String r16 = r15.getString("im_recom_channels", "");     // Catch: Exception -> L11
        com.yy.base.logger.m.l("CommonMsgPushPresenter", "channel:%s, cache:%s", new Object[]{r14, r16});     // Catch: Exception -> L11
        if (r16.contains(r14) == false) goto L17;
        r15.edit().putString("im_recom_channels", "").apply();     // Catch: Exception -> L11
        return;
    L17:
        return;
    L16:
        return;
    L15:
        return;
    L11:
        com.yy.base.logger.m.d("CommonMsgPushPresenter", "parse uri exception", new Object[0]);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.hiyo.im.session.h
    public void m(final ChatSession r4, View r5, int r6, int r7) {
        ArrayList r8 = new ArrayList();
        com.yy.framework.core.ui.dialog.popmenu.a r9 = u(new a0(r4));
        com.yy.framework.core.ui.dialog.popmenu.a r10 = new com.yy.framework.core.ui.dialog.popmenu.a(com.yy.base.utils.x0.k(R.string.tips_ignore), 4, new b0(r4));
        if (r4.E() <= 0) goto L5;
        r8.add(r10);
    L5:
        r8.add(r9);
        A(r8);
    }

    @Override // com.yy.hiyo.im.session.presenter.f, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        int r0 = r3.a;
        if (r0 != com.yy.hiyo.im.q.a) goto L16;
        Object r4 = r3.b;
        if ((r4 instanceof ImMessageDBBean) == false) goto L8;
    L19:
        I((ImMessageDBBean) r4);
        return;
    L8:
        if ((r4 instanceof List) == false) goto L22;
        List r5 = (List) r4;
        if (r5.isEmpty() == true) goto L23;
        Iterator r6 = r5.iterator();
    L13:
        if (r6.hasNext() == false) goto L26;
        I((ImMessageDBBean) r6.next());
        goto L13
    L26:
        return;
    L23:
        return;
    L22:
        return;
    L16:
        if (r0 != com.yy.hiyo.im.session.constant.b.c) goto L24;
        r4 = r3.b;
        if ((r4 instanceof ImMessageDBBean) == true) goto L19;
        return;
    }
}
