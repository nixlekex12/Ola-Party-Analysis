package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.screenlive.base.ScreenLivePresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class l0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public l0() {
    }

    public static /* synthetic */ void s(l0 r0, com.yy.appbase.push.pushhiido.a r1, MyChannelControlConfig r2) {
        t(r0, r1, r2);
    }

    private static final void t(l0 r6, com.yy.appbase.push.pushhiido.a r7, MyChannelControlConfig r8) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$callback");
        if (r8.canScreenLive == true) goto L5;
        return;
    L5:
        if (r6.i().t3().N() == false) goto L9;
        com.yy.hiyo.channel.base.bean.e r9 = new com.yy.hiyo.channel.base.bean.e(r6, r6.c(), false, 4, null);
        String r10 = com.yy.base.utils.x0.k(R.string.channel_tools_item_screen_live);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.channel_tools_item_screen_live)");
        r9.C(r10);
        r9.s(R.drawable.icon_screen_live_event);
        r9.D(com.yy.base.utils.i.e("#80ffffff"));
        r7.onSuccess(r9);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.SCREEN_LIVE;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).SJ(new k0(this, r3));
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        ((ScreenLivePresenter) k(ScreenLivePresenter.class)).nf();
    }
}
