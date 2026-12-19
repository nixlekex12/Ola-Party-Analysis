package com.yy.hiyo.channel.plugins.voiceroom.base;

import com.yy.hiyo.channel.base.bean.g;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.b;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.AbsPluginPresenter;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbsRoomSeatPresenter<T extends b> extends SeatPresenter<T> {
    public AbsRoomSeatPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter, com.yy.hiyo.channel.base.callback.b
    public void T9(long r2, String r4, g r5) {
        ((IRevenueToolsModulePresenter) getPresenter(IRevenueToolsModulePresenter.class)).Pf(r2, r4, r5);
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected boolean hg() {
        return ((AbsPluginPresenter) getPresenter(AbsPluginPresenter.class)).mf();
    }
}
