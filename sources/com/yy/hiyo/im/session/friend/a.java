package com.yy.hiyo.im.session.friend;

import android.os.Bundle;
import android.os.Message;
import android.view.View;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.thirdreport.h;
import com.yy.base.utils.d1;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.im.session.viewmodel.BizViewModel;
import com.yy.hiyo.im.session.viewmodel.ChatSessionViewModel;
import com.yy.hiyo.im.session.viewmodel.FriendListViewModel;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l implements com.yy.hiyo.im.base.f {
    private FriendListViewModel a;
    private ChatSessionViewModel b;
    FriendsListPageWindow c;
    private int d;

    public a(m r4) {
        super(r4);
        this.a = (FriendListViewModel) BizViewModel.bf(getActivity(), FriendListViewModel.class, getServiceManager(), this.mDialogLinkManager);
        this.b = (ChatSessionViewModel) BizViewModel.bf(getActivity(), ChatSessionViewModel.class, getServiceManager(), this.mDialogLinkManager);
    }

    private void tO() {
        if (d1.g("key_follow_guide", false) == false) goto L5;
        return;
    L5:
        d1.u("key_follow_guide", true);
        ((ImModule) com.yy.appbase.kvomodule.e.i(ImModule.class)).w("-1");
    }

    private void uO(Message r2) {
        Bundle r3 = (Bundle) r2.obj;
        if (r3 == null) goto L6;
        this.d = r3.getInt("tab_type");
        return;
    }

    private void vO() {
        FriendsListPageWindow r0 = this.c;
        if (r0 == null) goto L12;
        int r1 = this.d;
        if (r1 > 0) goto L7;
        return;
    L7:
        if (r1 < r0.getSize()) goto L9;
        return;
    L9:
        if (this.c.getSlidingTabLayout() == null) goto L15;
        com.yy.hiyo.im.session.utils.d.a(this.c.getViewPager(), this.c.getTabAdapter(), this.d);
        this.c.getSlidingTabLayout().setCurrentTab(this.d);
        this.c.getSlidingTabLayout().D(this.d);
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.im.base.f
    public void Cu(View r3) {
        FriendsListPageWindow r4 = this.c;
        if (r4 == null) goto L6;
        this.mWindowMgr.p(true, r4);
        return;
    }

    @Override // com.yy.hiyo.im.base.f
    public void Ud(View r1) {
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r8) {
        super.handleMessage(r8);
        int r0 = r8.what;
        if (r0 != com.yy.hiyo.im.m.h) goto L9;
        this.d = 0;
        uO(r8);
        if (this.c != null) goto L7;
        this.c = new FriendsListPageWindow(this.mContext, this, this, this.b, this.a, this.d);
    L7:
        this.mWindowMgr.r(this.c, true);
        tO();
        h.a.f(new ThirdTrackEvent().a("Click_Friends"));
        return;
    L9:
        if (r0 != com.yy.hiyo.im.session.constant.a.d) goto L15;
        Object r9 = r8.obj;
        if ((r9 instanceof com.yy.hiyo.im.session.base.data.f) == false) goto L16;
        this.a.mf((com.yy.hiyo.im.session.base.data.f) r9);
        return;
    L16:
        return;
    }

    @Override // com.yy.framework.core.b
    public Object handleMessageSync(Message r3) {
        int r0 = r3.what;
        if (r0 != com.yy.hiyo.im.session.constant.a.b) goto L7;
        return this.a.wf();
    L7:
        if (r0 != com.yy.hiyo.im.session.constant.a.c) goto L11;
        return this.a.vf();
    L11:
        return super.handleMessageSync(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        if (r2 != null) goto L6;
        return;
    L6:
        if (r2.a != com.yy.hiyo.im.session.constant.b.n) goto L9;
        sendMessage(com.yy.hiyo.im.m.h);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
        FriendListViewModel r2 = this.a;
        if (r2 == null) goto L5;
        r2.onWindowAttach();
    L5:
        vO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        FriendListViewModel r2 = this.a;
        if (r2 == null) goto L5;
        r2.onWindowDetach();
    L5:
        this.c = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r3) {
        super.onWindowShown(r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023789").p("function_id", "show"));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60086380").p("function_id", "contracts_page_show").p("get_friend_num", this.a.vf().size() + ""));
    }
}
