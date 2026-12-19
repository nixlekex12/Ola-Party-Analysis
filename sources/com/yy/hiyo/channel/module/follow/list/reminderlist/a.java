package com.yy.hiyo.channel.module.follow.list.reminderlist;

import android.os.Message;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.channel.module.follow.list.reminderlist.ui.ReminderListWindow;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.hiyo.mvp.base.r;

/* JADX INFO: loaded from: classes7.dex */
public class a extends r implements com.yy.hiyo.relation.base.widget.a {
    public a(m r1) {
        super(r1);
    }

    private void xO() {
        ReminderListWindow r0 = new ReminderListWindow(PageMvpContext.k.a(this.mContext), this);
        r0.Fc();
        this.mWindowMgr.r(r0, true);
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
        return x0.k(R.string.short_title_reminder_list_title);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r2) {
        if (r2.what != com.yy.hiyo.relation.base.follow.a.c) goto L6;
        xO();
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
    }
}
