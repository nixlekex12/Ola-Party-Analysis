package com.yy.hiyo.channel.component.socialmatch;

import com.live.party.R;
import com.yy.appbase.account.b;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.seat.seattip.SeatTipsPresenter;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.hiyo.mvp.base.h;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class SocialMatchPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {
    public SocialMatchPresenter() {
    }

    public static /* synthetic */ void jf(SocialMatchPresenter r0) {
        kf(r0);
    }

    private static final void kf(SocialMatchPresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        EnterParam r0 = r4.getChannel().v();
        int r1 = r0.entry;
        if (r1 != 125) goto L5;
    L6:
        ((SeatTipsPresenter) r4.getPresenter(SeatTipsPresenter.class)).rf(r0.matchedUid, x0.k(R.string.tips_social_match_seat));
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "match_bubble_show").p("uid", String.valueOf(b.n())).p("room_id", r4.e()));
        return;
    L5:
        if (r1 == 126) goto L6;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        u.X(n.f(this, new a(this)), 1000);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
