package com.yy.hiyo.relation.fanslist;

import android.os.Bundle;
import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.relation.fanslist.ui.FansListWindow;

/* JADX INFO: loaded from: classes9.dex */
public class a extends k implements com.yy.hiyo.relation.base.widget.a {
    private FansListWindow a;

    public a(m r1) {
        super(r1);
    }

    private void tO(long r8, String r10) {
        FansListWindow r6 = new FansListWindow(PageMvpContext.k.a(getActivity()), this, r8, r10);
        this.a = r6;
        r6.Fc();
        this.mWindowMgr.r(this.a, true);
    }

    @Override // com.yy.hiyo.relation.base.widget.a
    public void E4(AbstractWindow r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.mWindowMgr.p(true, r3);
    }

    @Override // com.yy.hiyo.relation.base.widget.a
    public String Hg() {
        return x0.k(R.string.short_title_fans_list_title);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        if (r5.what != com.yy.hiyo.relation.base.follow.a.b) goto L9;
        long r0 = com.yy.appbase.account.b.n();
        Bundle r6 = r5.getData();
        String r2 = "";
        if (r6 == null) goto L7;
        r0 = r6.getLong("uid", com.yy.appbase.account.b.n());
        r2 = r6.getString("room_id", "");
    L7:
        tO(r0, r2);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        if (this.a == null) goto L6;
        this.a = null;
        return;
    }
}
