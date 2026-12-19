package com.yy.hiyo.tools.revenue.redpacket;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.component.invite.InvitePanelFrom;
import com.yy.hiyo.channel.component.invite.InvitePresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.wallet.base.q;

/* JADX INFO: loaded from: classes9.dex */
public class RoomRedPacketPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.wallet.base.revenue.redpacket.room.a {
    private com.yy.hiyo.wallet.base.revenue.redpacket.room.b h;
    private final com.yy.base.event.kvo.helper.a i;

    public RoomRedPacketPresenter() {
        this.i = new com.yy.base.event.kvo.helper.a(this);
    }

    private void jf(String r4) {
        if (this.h != null) goto L5;
        return;
    L5:
        if (Ze().baseInfo.tag.getFirstTag() == null) goto L7;
        String r0 = Ze().baseInfo.tag.getFirstTag().getTagId();
    L8:
        this.h.f(new com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.c(r0, r4), null);
        return;
    L7:
        r0 = null;
        goto L8
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.a
    public boolean Ea() {
        if (Ze().baseInfo != null) goto L5;
    L7:
        return false;
    L5:
        if (Ze().baseInfo.isLock() == false) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(com.yy.hiyo.channel.cbase.c r1, boolean r2) {
        super.Fc(r1, r2);
        this.h.o(ef().getExtLayer());
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.a
    public long W4() {
        return Ze().baseInfo.ownerUid;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.a
    public e0 a() {
        return bf().r().getPanelLayer();
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.a
    public String h4() {
        return Ze().baseInfo.name;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(com.yy.hiyo.channel.cbase.context.c r4) {
        super.mo751if(r4);
        ChannelPluginData r5 = getChannel().R2().yf();
        this.i.d(r5);
        com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d r0 = new com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d(getChannel().e(), this);
        this.h = ((q) ServiceManagerProxy.d().U(q.class)).vG(r0);
        jf(r5.getId());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        com.yy.hiyo.wallet.base.revenue.redpacket.room.b r2 = this.h;
        if (r2 == null) goto L6;
        r2.pause();
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.a
    public void m9(com.yy.hiyo.wallet.base.revenue.redpacket.room.c r9) {
        if (r9 != null) goto L5;
        return;
    L5:
        if (isDestroyed() == true) goto L17;
        long r5 = r9.g();
        int r7 = getChannel().t3().H1(r5);
        com.yy.hiyo.channel.cbase.publicscreen.c r1 = (com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class);
        if (r1 == null) goto L16;
        int r2 = r9.f();
        j r0 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r2 != 3) goto L12;
        BaseImMsg r10 = r1.i8().P(getChannel().e(), r9, r5, r7);
    L13:
        r0.b8(r10);
        return;
    L12:
        r10 = r1.i8().U(getChannel().e(), r9, r5, r7);
        goto L13
    L16:
        return;
    }

    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.a
    public String o7() {
        return getChannel().R2().yf().getId();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.i.a();
        com.yy.hiyo.wallet.base.revenue.redpacket.room.b r0 = this.h;
        if (r0 == null) goto L6;
        r0.destroy();
        return;
    }

    @KvoMethodAnnotation(name = "id", sourceClass = ChannelPluginData.class)
    public void onGameIdChanged(com.yy.base.event.kvo.b r2) {
        if (r2.i() == false) goto L5;
        return;
    L5:
        jf((String) r2.o());
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.yy.hiyo.mvp.base.h] */
    @Override // com.yy.hiyo.wallet.base.revenue.redpacket.room.a
    public void z8(com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.a r4) {
        ((InvitePresenter) getPresenter(InvitePresenter.class)).Uf(new d(getMvpContext(), r4), null, InvitePanelFrom.UNKNOWN_1);
    }
}
