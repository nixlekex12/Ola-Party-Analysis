package com.yy.hiyo.channel.plugins.voiceroom.plugin.chessgame.seat;

import com.yy.hiyo.channel.cbase.context.c;
import com.yy.hiyo.channel.component.seat.b;
import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;

/* JADX INFO: loaded from: classes7.dex */
public class ChessSeatPresenter extends AbsRoomSeatPresenter<a> {
    public ChessSeatPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    protected /* bridge */ /* synthetic */ b If() {
        return Tg();
    }

    protected a Tg() {
        return new a((c) getMvpContext());
    }
}
