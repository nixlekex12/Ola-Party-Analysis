package com.yy.hiyo.channel.component.seat.holder;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.live.party.R;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.SeatTrack;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SeatMenuPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.plugins.voiceroom.b, ChannelPageContext<com.yy.hiyo.channel.plugins.voiceroom.b>> {
    protected t<androidx.core.util.d<Boolean, List<SeatMenu>>> h;
    protected SeatItem i;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SeatMenu.MenuType.values().length];
            a = r0;
            r0[SeatMenu.MenuType.LOCK.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[SeatMenu.MenuType.SEAT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[SeatMenu.MenuType.INVITE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[SeatMenu.MenuType.UNLOCK.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[SeatMenu.MenuType.NONE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public SeatMenuPresenter() {
        this.h = new com.yy.hiyo.channel.component.seat.d();
    }

    private List<SeatMenu> kf(SeatItem r7) {
        ArrayList r0 = new ArrayList();
        if (r7.isLocked() == false) goto L10;
        if (r7.index == 1) goto L7;
        SeatMenu r8 = new SeatMenu();
        r8.a = SeatMenu.MenuType.INVITE;
        r8.b = R.string.short_tips_seat_menu_invite;
        r8.c = R.drawable.icon_seat_invit;
        r0.add(r8);
    L7:
        SeatMenu r9 = new SeatMenu();
        r9.a = SeatMenu.MenuType.UNLOCK;
        r9.b = R.string.short_tips_seat_menu_unlock;
        r9.c = R.drawable.icon_seat_unlock;
    L8:
        r0.add(r9);
        return r0;
    L10:
        if (r7.index == 1) goto L13;
        SeatMenu r1 = new SeatMenu();
        r1.a = SeatMenu.MenuType.INVITE;
        r1.b = R.string.short_tips_seat_menu_invite;
        r1.c = R.drawable.icon_seat_invit;
        r0.add(r1);
    L13:
        if (r7.index == 1) goto L15;
        SeatMenu r10 = new SeatMenu();
        r10.a = SeatMenu.MenuType.LOCK;
        r10.b = R.string.short_tips_seat_menu_lock;
        r10.c = R.drawable.icon_seat_lock_white;
        r0.add(r10);
    L15:
        r9 = new SeatMenu();
        r9.a = SeatMenu.MenuType.SEAT;
        r9.c = R.drawable.icon_seat;
        if (getChannel().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L18;
        int r2 = R.string.btn_change_seat;
    L19:
        r9.b = r2;
        goto L8
    L18:
        r2 = R.string.btn_profile_card_sit;
        goto L19
    }

    public void hide() {
        this.h.q(new androidx.core.util.d(Boolean.FALSE, null));
    }

    public void jf() {
        this.h.q(null);
    }

    public LiveData<androidx.core.util.d<Boolean, List<SeatMenu>>> lf() {
        return this.h;
    }

    public void mf(SeatMenu r6) {
        com.yy.base.logger.m.l("SeatMenuPresenter", "onMenuItemClick %s", new Object[]{r6});
        hide();
        int r7 = a.a[r6.a.ordinal()];
        if (r7 != 1) goto L5;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).ng(this.i);
        SeatTrack.INSTANCE.hostLockClick(getChannel().e());
        return;
    L5:
        if (r7 != 2) goto L7;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).a9(this.i.index, null);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.k1();
        return;
    L7:
        if (r7 != 3) goto L9;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).og(this.i);
        SeatTrack.INSTANCE.onHostClickInvite(getChannel().e(), getChannel().R2().yf().getPluginId());
        return;
    L9:
        if (r7 != 4) goto L19;
        ((SeatPresenter) getPresenter(SeatPresenter.class)).qg(this.i);
        SeatTrack.INSTANCE.onHostClickUnlock(getChannel().e(), getChannel().R2().yf().getPluginId());
        return;
    }

    public void nf(SeatItem r4) {
        this.i = r4;
        this.h.q(new androidx.core.util.d(Boolean.TRUE, kf(r4)));
    }
}
