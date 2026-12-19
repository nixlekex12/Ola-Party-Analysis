package com.yy.hiyo.channel.plugins.radio.lunmic;

import biz.ChannelCarouselType;
import biz.UserInfo;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter;
import com.yy.hiyo.channel.plugins.radio.lunmic.seat.LoopMicSeatPresenter;

/* JADX INFO: loaded from: classes7.dex */
public final class LoopMicModulePresenter extends ILunMicPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
    public LoopMicModulePresenter() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter
    public boolean jf() {
        if (((ChannelPageContext) getMvpContext()).Eb(LoopMicSeatPresenter.class) == true) goto L5;
        return false;
    L5:
        return !getChannel().T2().T9();
    }

    @Override // com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter
    public boolean kf() {
        m1 r0 = getChannel().T2().g6().getSeatByIndex(1);
        UserInfo r2 = ((com.yy.hiyo.channel.plugins.radio.lunmic.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.plugins.radio.lunmic.service.c.class)).W2(e()).getNextAnchor();
        if (r0 == null) goto L7;
        if (r0.b != com.yy.appbase.account.b.n()) goto L7;
    L19:
        return true;
    L7:
        if (r0 != null) goto L9;
    L10:
        if (r2 == null) goto L17;
        Long r1 = r2.uid;
        long r4 = com.yy.appbase.account.b.n();
        if (r1 == null) goto L17;
        if (r1.longValue() != r4) goto L17;
        boolean r3 = true;
    L18:
        if (r3 == true) goto L19;
    L20:
        return false;
    L17:
        r3 = false;
        goto L18
    L9:
        if (r0.b != 0) goto L20;
        goto L10
    }

    @Override // com.yy.hiyo.channel.cbase.module.lunmic.ILunMicPresenter
    public boolean lf() {
        int r0 = getChannel().t().baseInfo.carouselType;
        if (getChannel().R2().yf().getMode() == 14) goto L5;
    L9:
        return false;
    L5:
        if (r0 != ChannelCarouselType.CCT_OFFICIAL.getValue()) goto L7;
    L8:
        return true;
    L7:
        if (r0 != ChannelCarouselType.CCT_UNION.getValue()) goto L9;
        goto L8
    }
}
