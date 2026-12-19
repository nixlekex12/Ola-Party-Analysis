package com.yy.hiyo.channel.plugins.cp.room.seat;

import com.yy.hiyo.channel.plugins.voiceroom.base.AbsRoomSeatPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class CpSeatPresenter extends AbsRoomSeatPresenter<g> {
    public CpSeatPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatPresenter
    public /* bridge */ /* synthetic */ com.yy.hiyo.channel.component.seat.b If() {
        return Tg();
    }

    @NotNull
    protected g Tg() {
        T r1 = getMvpContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        g r0 = new g(this, (com.yy.hiyo.channel.cbase.context.c) r1);
        this.w = r0;
        r0.setPresenter(this);
        T r2 = this.w;
        Intrinsics.checkNotNullExpressionValue(r2, "mSeatViewWrapper");
        return (g) r2;
    }

    public final void Ug() {
        g r0 = (g) this.w;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }
}
