package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import com.yy.hiyo.channel.component.music.musicplayer.MusicPlayerPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class h extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public h() {
    }

    public static /* synthetic */ void s(com.yy.appbase.push.pushhiido.a r0, h r1, Boolean r2) {
        t(r0, r1, r2);
    }

    private static final void t(com.yy.appbase.push.pushhiido.a r1, h r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, "show");
        if (r3.booleanValue() == false) goto L6;
        r1.onSuccess(r2.v());
        return;
    }

    private final void u() {
        ((MusicPlayerPresenter) k(MusicPlayerPresenter.class)).fg();
    }

    private final com.yy.hiyo.channel.base.bean.e v() {
        boolean r1 = true;
        if (i().R2().yf().mode == 1) goto L6;
        r1 = false;
    L6:
        com.yy.hiyo.channel.base.bean.e r0 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r2 = com.yy.base.utils.x0.k(R.string.title_bottom_add_bgm);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.title_bottom_add_bgm)");
        r0.C(r2);
        if (r1 == false) goto L9;
        int r3 = R.drawable.icon_bottom_add_bgm_gray;
    L10:
        r0.s(r3);
        if (r1 == true) goto L13;
        r0.D(com.yy.base.utils.i.e("#80ffffff"));
    L13:
        return r0;
    L9:
        r3 = R.drawable.icon_bottom_add_bgm;
        goto L10
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.BGM;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        ((MusicPlayerPresenter) k(MusicPlayerPresenter.class)).Jf(new g(r3, this));
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        if (i().R2().yf().mode != 14) goto L9;
        if (((IRadioModulePresenter) k(IRadioModulePresenter.class)).uf() == false) goto L9;
        ToastUtils.r(com.yy.base.utils.x0.k(R.string.tips_radio_cloud_game_can_not_bgm));
        return;
    L9:
        if (i().R2().yf().mode != 15) goto L14;
        Object r4 = i().R2().yf().getExt("is_ktv_open", Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r4, "channel.pluginService.cu…                   false)");
        if (((Boolean) r4).booleanValue() == false) goto L13;
        ToastUtils.l(j().getContext(), R.string.tips_radio_ktv_open_bgm);
        return;
    L13:
        u();
        com.yy.hiyo.channel.cbase.channelhiido.c.a.e();
        return;
    L14:
        u();
    }
}
