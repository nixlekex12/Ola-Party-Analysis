package com.yy.hiyo.share.invite;

import android.os.Message;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.ed;
import com.yy.base.utils.e0;
import com.yy.base.utils.g;
import com.yy.base.utils.r;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.share.base.f;
import com.yy.hiyo.share.sharetype.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c extends l implements a, f {
    private ShareSelectListWindow a;

    public c(m r1) {
        super(r1);
    }

    private void tO() {
        ShareSelectListWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        ShareSelectListWindow r1 = new ShareSelectListWindow(this.mContext, this, this);
        this.a = r1;
        this.mWindowMgr.r(r1, true);
    }

    @Override // com.yy.hiyo.share.invite.a
    public List<com.yy.hiyo.share.base.a> EA(List<com.yy.hiyo.share.base.a> r7) {
        if (r.f(r7) == false) goto L5;
        return r7;
    L5:
        int r1 = 0;
    L7:
        if (r1 >= r7.size()) goto L35;
        com.yy.hiyo.share.base.a r2 = r7.get(r1);
        int r3 = r2.b();
        if (r3 != 0) goto L11;
        r2.e(0);
    L34:
        r1 = r1 + 1;
        goto L7
    L11:
        if (r3 != 1) goto L13;
        int r4 = 95;
    L32:
        r2.e(r4);
        goto L34
    L13:
        if (r3 != 2) goto L15;
        r4 = 97;
        goto L32
    L15:
        if (r3 != 3) goto L17;
        r4 = 96;
        goto L32
    L17:
        if (r3 != 5) goto L19;
        r4 = 100;
        goto L32
    L19:
        if (r3 != 6) goto L21;
        r4 = 99;
        goto L32
    L21:
        if (r3 != 10) goto L23;
        r2.e(1);
        goto L34
    L23:
        if (r3 == 11) goto L25;
        r4 = 50;
        goto L32
    L25:
        r4 = 98;
        goto L32
    L35:
        Collections.sort(r7);
        return r7;
    }

    @Override // com.yy.hiyo.share.invite.a
    public List<String> Fz() {
        ed r0 = (ed) UnifyConfig.INSTANCE.getConfigData(BssCode.VIETNAM_INVITE_FRIEND);
        if (r0 != null) goto L5;
    L8:
        ArrayList r1 = new ArrayList(1);
        r1.add("Facebook");
        return r1;
    L5:
        if (r.f(r0.a()) == true) goto L8;
        return r0.a();
    }

    @Override // com.yy.hiyo.share.invite.a
    public boolean Pq() {
        return e0.k();
    }

    @Override // com.yy.hiyo.share.invite.a
    public List<com.yy.hiyo.share.base.a> RG() {
        return ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).FN(this);
    }

    @Override // com.yy.hiyo.share.base.f
    public String cE() {
        return "left_drawer_invite_friends";
    }

    @Override // com.yy.hiyo.share.invite.a
    public List<com.yy.hiyo.share.base.a> gi() {
        return ((com.yy.hiyo.share.base.c) getServiceManager().U(com.yy.hiyo.share.base.c.class)).r0(this);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        super.handleMessage(r2);
        if (r2.what != com.yy.framework.core.d.MSG_SHARE_LIST) goto L6;
        tO();
        return;
    }

    @Override // com.yy.hiyo.share.invite.a
    public String kF() {
        ed r0 = (ed) UnifyConfig.INSTANCE.getConfigData(BssCode.VIETNAM_INVITE_FRIEND);
        if (r0 != null) goto L5;
        return "Facebook";
    L5:
        if (r.e(r0.d()) == false) goto L7;
        return "Facebook";
    L7:
        return r0.d();
    }

    @Override // com.yy.hiyo.share.invite.a
    public void onBack() {
        ShareSelectListWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }

    @Override // com.yy.hiyo.share.invite.a
    public void xq(int r3, String r4) {
        if (r3 == 12) goto L6;
        Message r5 = Message.obtain();
        r5.what = com.yy.framework.core.d.MSG_SHARE_INVITE_FRIEND;
        q r0 = new q();
        r0.a = Pq();
        r0.b = r3;
        r5.obj = r0;
        r5.arg1 = 1;
        sendMessage(r5);
        return;
    L6:
        if (g.e() == true) goto L9;
        return;
    L9:
        throw new IllegalStateException("已经移除 xender 分享");
    }
}
