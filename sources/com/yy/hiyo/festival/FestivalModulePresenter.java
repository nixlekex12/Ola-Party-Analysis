package com.yy.hiyo.festival;

import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.festival.base.IFestivalModulePresenter;
import com.yy.hiyo.festival.screen.room.ScreenEditPresenter;
import com.yy.hiyo.festival.seat.FestivalSeatPresenter;

/* JADX INFO: loaded from: classes7.dex */
public final class FestivalModulePresenter extends IFestivalModulePresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
    public FestivalModulePresenter() {
    }

    @Override // com.yy.hiyo.festival.base.IFestivalModulePresenter
    public int jf() {
        return ((FestivalSeatPresenter) getPresenter(FestivalSeatPresenter.class)).Vg();
    }

    @Override // com.yy.hiyo.festival.base.IFestivalModulePresenter
    public void kf() {
        ((ScreenEditPresenter) getPresenter(ScreenEditPresenter.class)).mf();
    }
}
