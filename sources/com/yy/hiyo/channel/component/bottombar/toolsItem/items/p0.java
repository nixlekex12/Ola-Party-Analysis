package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class p0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public p0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_channel_radio_sound);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_channel_radio_sound)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_audio_effect);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.SOUND;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (n(r2) == true) goto L11;
        if (m() == false) goto L7;
        return;
    L7:
        if (i().t3().d4() == 15) goto L9;
        return;
    L9:
        if (i().t().baseInfo.isGroupParty() == false) goto L11;
        return;
    L11:
        if (i().R2().yf().isVideoMode() == false) goto L17;
        r3.onSuccess(s());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        l();
        if (j().Eb(IRadioModulePresenter.class) == false) goto L5;
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).Df();
    L5:
        boolean r4 = i().R2().yf().isVideoMode();
        com.yy.hiyo.channel.cbase.channelhiido.f r0 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        r0.M0(9, r4);
        String r5 = i().e();
        Intrinsics.checkNotNullExpressionValue(r5, "channel.channelId");
        r0.X(r5);
    }
}
