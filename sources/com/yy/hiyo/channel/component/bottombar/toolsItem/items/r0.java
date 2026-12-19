package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.content.Context;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class r0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public r0() {
    }

    private final boolean s() {
        if (((IRadioModulePresenter) k(IRadioModulePresenter.class)).xf() == false) goto L8;
        Context r0 = com.yy.base.g.b;
        int r1 = R.string.tips_radio_video_pk_can_not_use;
    L5:
        ToastUtils.m(r0, r1, 0);
        return true;
    L8:
        if (((IRadioModulePresenter) k(IRadioModulePresenter.class)).sf() == false) goto L10;
        r0 = com.yy.base.g.b;
        r1 = R.string.tips_radio_link_mic_can_not_use;
        goto L5
    L10:
        return false;
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.cbase.channelhiido.f.a.I0();
        com.yy.hiyo.channel.base.bean.e r0 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r1 = com.yy.base.utils.x0.k(R.string.btn_sticker);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.btn_sticker)");
        r0.C(r1);
        r0.s(R.drawable.icon_sticker_entrance);
        r0.D(com.yy.base.utils.i.e("#80ffffff"));
        return r0;
    }

    private final void u() {
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).If();
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.STICKER;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (n(r2) == false) goto L6;
    L4:
        r3.onSuccess(t());
        return;
    L6:
        if (m() == false) goto L8;
        return;
    L8:
        if (i().t3().d4() == 15) goto L10;
        return;
    L10:
        if (i().t().baseInfo.isGroupParty() == false) goto L4;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        if (s() == true) goto L6;
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M0(11, i().R2().yf().isVideoMode());
        l();
        u();
        return;
    }
}
