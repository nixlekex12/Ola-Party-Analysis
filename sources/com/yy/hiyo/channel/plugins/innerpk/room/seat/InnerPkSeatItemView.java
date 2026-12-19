package com.yy.hiyo.channel.plugins.innerpk.room.seat;

import android.content.Context;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatItemView;
import com.yy.hiyo.channel.plugins.audiopk.room.seat.SeatWeaponHelper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkSeatItemView extends AudioPkSeatItemView {
    public InnerPkSeatItemView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3);
    }

    public InnerPkSeatItemView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attributeSet");
        super(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatItemView
    @Nullable
    public String H3(int r2) {
        return SeatWeaponHelper.a.e(r2);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatItemView
    @Nullable
    public String J3(int r2, int r3, boolean r4) {
        return SeatWeaponHelper.a.f(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatItemView, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.plugins.audiopk.room.seat.AudioPkSeatItemView
    protected void setSeatIndex(@NotNull SeatItem r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (r5.hasUser() == false) goto L5;
        YYTextView r0 = getSeatIndexTv();
        String r6 = String.valueOf(D3(r5.index % 10));
    L6:
        r0.setText(r6);
        return;
    L5:
        r0 = getSeatIndexTv();
        r6 = x0.l(R.string.short_tips_seat_index, new Object[]{Integer.valueOf(D3(r5.index % 10))});
        goto L6
    }
}
