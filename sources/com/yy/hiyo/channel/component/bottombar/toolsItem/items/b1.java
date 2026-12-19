package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.yd;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.extbiz.GuestLimitPresenter;
import com.yy.hiyo.channel.component.youtubeshare.YouTubeSharePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public b1() {
    }

    private final void s() {
        l();
        if (((BottomPresenter) k(BottomPresenter.class)).La() == 1) goto L5;
    L8:
        ((YouTubeSharePresenter) k(YouTubeSharePresenter.class)).nf();
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20045757").p("function_id", "share_u_like_click");
        d1 r1 = i().t3();
        if (r1 == null) goto L11;
        Integer r2 = Integer.valueOf(r1.d4());
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("user_role", String.valueOf(r2)));
        return;
    L11:
        r2 = null;
        goto L12
    L5:
        if (((GuestLimitPresenter) k(GuestLimitPresenter.class)).qf() == false) goto L8;
        r();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.title_share_your_like);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_share_your_like)");
        r6.C(r0);
        r6.s(R.drawable.icon_share_your_like);
        return r6;
    }

    private final void u(com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.YOUTUBE_SHARE);
        if ((r0 instanceof yd) == false) goto L13;
        yd.a r1 = ((yd) r0).a();
        boolean r2 = true;
        if (r1 != null) goto L7;
    L9:
        r2 = false;
    L10:
        if (r2 == false) goto L14;
        r4.onSuccess(t());
        return;
    L14:
        return;
    L7:
        if (r1.b() != true) goto L9;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.LIKE;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        u(r3);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        s();
    }
}
