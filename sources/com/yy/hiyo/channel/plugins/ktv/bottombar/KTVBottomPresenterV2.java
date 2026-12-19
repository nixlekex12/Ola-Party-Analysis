package com.yy.hiyo.channel.plugins.ktv.bottombar;

import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.cbase.module.ktv.room.b;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.plugins.ktv.KTVPresenter;
import com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.v2.VoiceRoomBottomPresenterV2;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class KTVBottomPresenterV2 extends VoiceRoomBottomPresenterV2 {
    public KTVBottomPresenterV2() {
    }

    @Override // com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected boolean hh() {
        return false;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.base.bottombar.VoiceRoomBottomPresenter, com.yy.hiyo.channel.component.bottombar.BottomPresenter
    protected void j0() {
        if (((c) getMvpContext()).Eb(KTVPresenter.class) == true) goto L5;
        return;
    L5:
        if (((KTVPresenter) getPresenter(KTVPresenter.class)).Ff() == null) goto L9;
        b r0 = ((KTVPresenter) getPresenter(KTVPresenter.class)).Ff();
        Intrinsics.e(r0);
        long r1 = r0.getCurrentKTVRoomData().getCurrentSongInfo().getUid();
        ShowGiftPanelParam r2 = new ShowGiftPanelParam(1);
        r2.setSelectedUid(r.e(Long.valueOf(r1)));
        r2.setGiftCarouselAnim(sh());
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).zf(r2);
        return;
    }
}
