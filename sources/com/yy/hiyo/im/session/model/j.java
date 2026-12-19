package com.yy.hiyo.im.session.model;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.base.ChannelNoticeMessage;

/* JADX INFO: loaded from: classes8.dex */
public class j extends ChatSession<ChannelNoticeMessage> {
    public j(ChannelNoticeMessage r2) {
        super(6, r2);
    }

    @Override // com.yy.hiyo.im.session.model.ChatSession
    public void I() {
        ChannelNoticeMessage r0 = q();
        w0(true);
        T(1);
        v0(x0.k(R.string.title_channle_notice));
        o0(r0.getSessionId());
        t0(r0.getContent());
        x0(r0.getExtCounts());
        com.yy.base.featurelog.d.b("FTChannelNotice", "未读数:%s", new Object[]{Integer.valueOf(E())});
        u0(r0.getTs() * 1000);
        l0(r0.getTs() * 1000);
        Z(R.drawable.icon_channel_notic);
    }
}
