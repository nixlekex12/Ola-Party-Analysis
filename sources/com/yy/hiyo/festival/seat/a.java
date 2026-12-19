package com.yy.hiyo.festival.seat;

import android.view.View;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends h<SeatItem> {

    @NotNull
    private final com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> M;

    public a(@NotNull View r2, @NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r2, r3);
        this.M = r3;
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.h
    protected int J(@Nullable SeatItem r1) {
        return (w0.i() / 360) * 94;
    }
}
