package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.session.bean.StartShowNoticeBean;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends ChatSession<StartShowNoticeBean> {
    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        StartShowNoticeBean r0 = q();
        w0(true);
        T(1);
        v0(x0.k(R.string.im_notice_anchor_start_show_title));
        o0("-12");
        t0(x0.l(R.string.im_notice_anchor_start_show, new Object[]{r0.getNick()}));
        long r3 = 1000;
        u0(r0.getTs() * r3);
        l0(r0.getTs() * r3);
        Z(R.drawable.icon_start_show_notice);
    }
}
