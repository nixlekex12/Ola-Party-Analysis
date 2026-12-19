package com.yy.hiyo.channel.component.seat.seattip;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.mvp.base.callback.n;

/* JADX INFO: loaded from: classes6.dex */
public class SeatTipsPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {
    private boolean h;
    private GuideFollowBubbleStrategy i;

    public SeatTipsPresenter() {
    }

    public static /* synthetic */ void jf(SeatTipsPresenter r0) {
        r0.lf();
    }

    public static /* synthetic */ void kf(SeatTipsPresenter r0, long r1) {
        r0.nf(r1);
    }

    private void lf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        GuideFollowBubbleStrategy r0 = new GuideFollowBubbleStrategy(this);
        this.i = r0;
        int r3 = 0;
        e[] r2 = {r0, new b(this), new i(this), new d(this), new h(this)};
    L6:
        if (r3 >= 5) goto L11;
        if (r2[r3].a() == true) goto L14;
        r3 = r3 + 1;
        goto L6
    L14:
        return;
    }

    private void mf() {
        final long r3 = ((Long) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).F7().getExtra("SHOW_SEAT_I_AM_HERE_TIPS_AT_UID", 0L)).longValue();
        if (r3 <= 0) goto L6;
        u.X(n.f(this, new g(this, r3)), 2000);
        return;
    }

    private /* synthetic */ void nf(long r2) {
        rf(r2, x0.k(R.string.tips_social_match_seat));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NonNull com.yy.hiyo.channel.cbase.c r3, boolean r4) {
        super.Fc(r3, r4);
        if (this.h == true) goto L8;
        this.h = true;
        u.X(n.f(this, new f(this)), 1000);
        if (r4 == true) goto L9;
        mf();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r1) {
        super.la(r1);
        GuideFollowBubbleStrategy r2 = this.i;
        if (r2 == null) goto L6;
        r2.i();
        return;
    }

    public boolean pf(int r2, String r3) {
        return qf(r2, r3, 4);
    }

    public boolean qf(int r13, String r14, int r15) {
        SeatPresenter r0 = (SeatPresenter) getPresenter(SeatPresenter.class);
        if (r0 == null) goto L18;
        View r2 = r0.Kf(r13);
        if (r2 != null) goto L9;
        m.l("SeatTipsPresenter", "seat View is null. index:" + r13, new Object[0]);
        return false;
    L9:
        if (getChannel().R2() != null) goto L11;
    L15:
        int r11 = 1;
    L16:
        com.yy.appbase.ui.widget.bubble.a.b(r2, ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r14, com.yy.base.utils.i.e("#fec200"), 3000, 0, w0.d(5.0f), r15, r11);
        return true;
    L11:
        if (getChannel().R2().yf().mode != 300) goto L13;
    L14:
        r11 = 2;
        goto L16
    L13:
        if (getChannel().R2().yf().mode != 102) goto L15;
    L18:
        return false;
    }

    public boolean rf(long r2, String r4) {
        if (isDestroyed() == false) goto L7;
        return false;
    L7:
        return sf(r2, r4, 4);
    }

    public boolean sf(long r5, String r7, int r8) {
        if (r5 > 0) goto L6;
        m.l("SeatTipsPresenter", "show tip uid less and equal 0, return.", new Object[0]);
        return false;
    L6:
        SeatPresenter r1 = (SeatPresenter) getPresenter(SeatPresenter.class);
        h1 r2 = getChannel().T2();
        if (r2.Fa(r5) == false) goto L11;
        if (r1 == null) goto L11;
        return qf(r2.Eb(r5) - 1, r7, r8);
    L11:
        return false;
    }
}
