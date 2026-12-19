package com.yy.hiyo.channel.plugins.bocai;

import com.yy.hiyo.channel.component.seat.SeatLocationPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class BocaiSeatLocationPresenter extends SeatLocationPresenter {
    public BocaiSeatLocationPresenter() {
    }

    @Override // com.yy.hiyo.channel.component.seat.SeatLocationPresenter, com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        ((WealthPlayPresenter) getPresenter(WealthPlayPresenter.class)).Cf(this);
        return;
    }
}
