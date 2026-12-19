package com.yy.hiyo.component.publicscreen.msg;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class TopicJoinMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {
    public TopicJoinMsg() {
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    public boolean isDisposable(boolean r7) {
        if (com.yy.appbase.account.b.n() != getFrom()) goto L6;
        return false;
    L6:
        if (p1.E(getCid()) == false) goto L8;
        return true;
    L8:
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        if (r0 == null) goto L15;
        j r1 = r0.tm(getCid());
        if (r1 == null) goto L15;
        y r2 = r1.x();
        if (r2 == null) goto L15;
        ChannelDetailInfo r3 = r2.a1();
    L16:
        if (r3 != null) goto L18;
    L20:
        return true;
    L18:
        if (r3.baseInfo.ownerUid != com.yy.appbase.account.b.n()) goto L20;
        return false;
    L15:
        r3 = null;
        goto L16
    }
}
