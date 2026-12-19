package com.yy.hiyo.channel.plugins.teamup.screenlive.top;

import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.f {
    private int d;

    public f() {
        this.d = 8;
    }

    public final void c(int r2) {
        this.d = r2;
        List<SeatItem> r3 = this.c;
        Intrinsics.checkNotNullExpressionValue(r3, "mItems");
        la(r3);
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.assistgame.seat.f, com.yy.hiyo.channel.component.seat.k
    public void la(@NotNull List<SeatItem> r3) {
        Intrinsics.checkNotNullParameter(r3, "seatItems");
        int r0 = r3.size();
        int r1 = this.d;
        if (r0 <= r1) goto L5;
        r3 = r3.subList(0, r1);
    L5:
        super.la(r3);
    }
}
