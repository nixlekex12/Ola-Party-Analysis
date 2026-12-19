package com.yy.hiyo.channel.plugins.general.teamup;

import android.content.Context;
import android.view.View;
import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.general.teamup.ui.MoreTeamUpCardBtnView;
import com.yy.weight.YYPlaceHolderView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class MakeTeamUpEntPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @Nullable
    private MoreTeamUpCardBtnView h;

    public MakeTeamUpEntPresenter() {
    }

    public static /* synthetic */ void jf(MakeTeamUpEntPresenter r0, View r1) {
        kf(r0, r1);
    }

    private static final void kf(MakeTeamUpEntPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ((MakeTeamUpCardPanelPresenter) r0.getPresenter(MakeTeamUpCardPanelPresenter.class)).sf();
    }

    public final void lf(@Nullable Integer r5) {
        if (r5 != null) goto L4;
    L9:
        MoreTeamUpCardBtnView r6 = this.h;
        if (r6 == null) goto L15;
        String r0 = x0.k(R.string.tips_create_team_up_room_channel_title);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.tips_…am_up_room_channel_title)");
        r6.setText(r0);
        return;
    L15:
        return;
    L4:
        if (r5.intValue() == 0) goto L9;
        MoreTeamUpCardBtnView r1 = this.h;
        if (r1 == null) goto L13;
        String r7 = x0.l(R.string.tips_have_team_up_room_channel, new Object[]{r5});
        Intrinsics.checkNotNullExpressionValue(r7, "getString(R.string.tips_…am_up_room_channel, size)");
        r1.setText(r7);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == false) goto L6;
        YYPlaceHolderView r5 = (YYPlaceHolderView) r4;
        Context r1 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "container.context");
        MoreTeamUpCardBtnView r0 = new MoreTeamUpCardBtnView(r1);
        this.h = r0;
        Intrinsics.e(r0);
        r5.c(r0);
        MoreTeamUpCardBtnView r6 = this.h;
        Intrinsics.e(r6);
        r6.setMoreCardListener(new f(this));
        return;
    }
}
