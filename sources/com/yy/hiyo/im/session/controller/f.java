package com.yy.hiyo.im.session.controller;

import android.os.Message;
import android.view.View;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.im.q;
import com.yy.hiyo.im.session.ui.window.SearchFriendWindow;
import com.yy.hiyo.im.session.viewmodel.BizViewModel;
import com.yy.hiyo.im.session.viewmodel.FriendListViewModel;
import com.yy.hiyo.im.session.viewmodel.SearchFriendViewModel;

/* JADX INFO: loaded from: classes8.dex */
public class f extends l implements com.yy.hiyo.im.session.interfaces.e {
    private SearchFriendViewModel a;
    private FriendListViewModel b;
    private SearchFriendWindow c;
    private boolean d;

    public f(m r4) {
        super(r4);
        this.d = true;
        this.b = (FriendListViewModel) BizViewModel.bf(getActivity(), FriendListViewModel.class, getServiceManager(), this.mDialogLinkManager);
        SearchFriendViewModel r5 = (SearchFriendViewModel) BizViewModel.bf(getActivity(), SearchFriendViewModel.class, getServiceManager(), this.mDialogLinkManager);
        this.a = r5;
        r5.Lf(this.b);
    }

    @Override // com.yy.hiyo.im.session.interfaces.e
    public void ZD(View r3) {
        SearchFriendWindow r4 = this.c;
        if (r4 == null) goto L6;
        this.mWindowMgr.p(this.d, r4);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r4) {
        super.handleMessage(r4);
        int r5 = r4.what;
        boolean r1 = false;
        if (r5 != com.yy.hiyo.im.m.j) goto L10;
        SearchFriendWindow r6 = this.c;
        if (r6 == null) goto L7;
        this.mWindowMgr.p(false, r6);
    L7:
        SearchFriendWindow r7 = new SearchFriendWindow(this.mContext, this.a, this, this);
        this.c = r7;
        com.yy.framework.core.ui.f r0 = this.mWindowMgr;
        r1 = true;
    L8:
        r0.r(r7, r1);
        this.d = r1;
        return;
    L10:
        if (r5 != com.yy.hiyo.im.session.constant.a.e) goto L16;
        SearchFriendWindow r8 = this.c;
        if (r8 == null) goto L14;
        this.mWindowMgr.p(false, r8);
    L14:
        r7 = new SearchFriendWindow(this.mContext, this.a, this, this);
        this.c = r7;
        r0 = this.mWindowMgr;
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        int r3 = r2.a;
        if (r3 != com.yy.hiyo.im.session.constant.b.m) goto L7;
        int r4 = com.yy.hiyo.im.m.j;
    L5:
        sendMessage(r4);
        return;
    L7:
        if (r3 != q.l) goto L10;
        r4 = com.yy.hiyo.im.session.constant.a.e;
        goto L5
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r1) {
        super.onWindowAttach(r1);
        SearchFriendViewModel r2 = this.a;
        if (r2 == null) goto L5;
        r2.onWindowAttach();
    L5:
        FriendListViewModel r3 = this.b;
        if (r3 == null) goto L9;
        r3.onWindowAttach();
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        SearchFriendWindow r0 = this.c;
        if (r0 == null) goto L7;
        this.mWindowMgr.p(this.d, r0);
        return true;
    L7:
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        SearchFriendViewModel r2 = this.a;
        if (r2 == null) goto L5;
        r2.onWindowDetach();
    L5:
        FriendListViewModel r3 = this.b;
        if (r3 == null) goto L8;
        r3.onWindowDetach();
    L8:
        this.c = null;
    }
}
