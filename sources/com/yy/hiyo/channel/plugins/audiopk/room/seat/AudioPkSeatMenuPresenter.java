package com.yy.hiyo.channel.plugins.audiopk.room.seat;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.component.seat.holder.SeatMenu;
import com.yy.hiyo.channel.component.seat.holder.SeatMenuPresenter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class AudioPkSeatMenuPresenter extends SeatMenuPresenter {
    public AudioPkSeatMenuPresenter() {
    }

    private final List<SeatMenu> kf(SeatItem r5) {
        ArrayList r0 = new ArrayList();
        if (r5.isLocked() == false) goto L6;
        SeatMenu r6 = new SeatMenu();
        r6.a = SeatMenu.MenuType.INVITE;
        r6.b = R.string.short_tips_seat_menu_invite;
        r6.c = R.drawable.icon_seat_invit;
        r0.add(r6);
        SeatMenu r7 = new SeatMenu();
        r7.a = SeatMenu.MenuType.UNLOCK;
        r7.b = R.string.short_tips_seat_menu_unlock;
        r7.c = R.drawable.icon_seat_unlock;
    L5:
        r0.add(r7);
        return r0;
    L6:
        SeatMenu r8 = new SeatMenu();
        r8.a = SeatMenu.MenuType.INVITE;
        r8.b = R.string.short_tips_seat_menu_invite;
        r8.c = R.drawable.icon_seat_invit;
        r0.add(r8);
        SeatMenu r9 = new SeatMenu();
        r9.a = SeatMenu.MenuType.LOCK;
        r9.b = R.string.short_tips_seat_menu_lock;
        r9.c = R.drawable.icon_seat_lock_white;
        r0.add(r9);
        r7 = new SeatMenu();
        r7.a = SeatMenu.MenuType.SEAT;
        r7.c = R.drawable.icon_seat;
        if (((SeatPresenter) getPresenter(SeatPresenter.class)).Qf().Fa(com.yy.appbase.account.b.n()) == false) goto L9;
        int r1 = R.string.btn_change_seat;
    L10:
        r7.b = r1;
        goto L5
    L9:
        r1 = R.string.btn_profile_card_sit;
        goto L10
    }

    @Override // com.yy.hiyo.channel.component.seat.holder.SeatMenuPresenter
    public void nf(@NotNull SeatItem r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.i = r4;
        this.h.q(new androidx.core.util.d(Boolean.TRUE, kf(r4)));
    }
}
