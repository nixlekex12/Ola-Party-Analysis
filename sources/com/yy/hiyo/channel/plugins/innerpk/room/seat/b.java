package com.yy.hiyo.channel.plugins.innerpk.room.seat;

import android.content.Context;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends k {
    public b(@NotNull Context r2, @NotNull com.yy.hiyo.channel.component.seat.b r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.k
    public int getLayoutId() {
        return R.layout.layout_channel_inner_pk_seat;
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.k, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
