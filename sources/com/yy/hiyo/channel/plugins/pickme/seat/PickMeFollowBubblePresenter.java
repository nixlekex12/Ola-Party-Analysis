package com.yy.hiyo.channel.plugins.pickme.seat;

import com.live.party.R;
import com.yy.appbase.unifyconfig.config.e1;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.plugins.pickme.PickMePresenter;
import com.yy.hiyo.channel.plugins.pickme.bean.PlayerUpdateData;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class PickMeFollowBubblePresenter extends SeatFollowPresenter {

    @NotNull
    private final String u;

    public PickMeFollowBubblePresenter() {
        String r0 = x0.k(R.string.short_tips_seat_follow);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.short_tips_seat_follow)");
        this.u = r0;
    }

    public static /* synthetic */ void Gf(com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r0, PickMeFollowBubblePresenter r1, PlayerUpdateData r2) {
        Jf(r0, r1, r2);
    }

    public static final /* synthetic */ void Hf(PickMeFollowBubblePresenter r0, long r1) {
        r0.Ff(r1);
    }

    private final void If(final com.yy.hiyo.channel.plugins.pickme.bean.d r4) {
        m.l("PickMeFollowBubble", "onChoiceChanged " + r4, new Object[0]);
        pf(new PickMeFollowBubblePresenter$onChoiceChanged$1(r4, this));
    }

    private static final void Jf(com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r5, PickMeFollowBubblePresenter r6, PlayerUpdateData r7) {
        Intrinsics.checkNotNullParameter(r5, "$this_apply");
        Intrinsics.checkNotNullParameter(r6, "this$0");
        boolean r0 = false;
        if (r7 != null) goto L5;
    L7:
        if (r0 == false) goto L12;
        com.yy.hiyo.channel.plugins.pickme.bean.d r8 = r5.u(com.yy.appbase.account.b.n());
        if (r8 == null) goto L13;
        r6.If(r8);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (r7.b() != com.yy.appbase.account.b.n()) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter, com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.c
    @NotNull
    public String getFollowText() {
        return this.u;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    protected boolean nf(@NotNull e1.b r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "config");
        e1.f r4 = r2.d();
        if (r4.c() == true) goto L5;
    L9:
        return false;
    L5:
        if (r3 >= r4.b()) goto L9;
        if (rf() >= r4.a()) goto L9;
        return true;
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    @NotNull
    public String sf() {
        return "pickme";
    }

    @Override // com.yy.hiyo.channel.plugins.voiceroom.plugin.common.followbubble.SeatFollowPresenter
    public void zf(@NotNull e1.b r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "config");
        final com.yy.hiyo.channel.plugins.pickme.business.dataprovider.a r5 = ((PickMePresenter) getPresenter(PickMePresenter.class)).Df();
        if (r5 == null) goto L6;
        r5.s().j(mo770getLifeCycleOwner(), new a(r5, this));
        return;
    }
}
