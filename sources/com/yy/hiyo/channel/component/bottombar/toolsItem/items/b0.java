package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public b0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        if (u() == false) goto L5;
        String r0 = com.yy.base.utils.x0.k(R.string.title_video_on);
        String r1 = "getString(R.string.title_video_on)";
    L6:
        Intrinsics.checkNotNullExpressionValue(r0, r1);
        r6.C(r0);
        if (u() == false) goto L9;
        int r2 = R.drawable.icon_bottom_add_video_on;
    L10:
        r6.s(r2);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    L9:
        r2 = R.drawable.icon_bottom_add_video_off;
        goto L10
    L5:
        r0 = com.yy.base.utils.x0.k(R.string.title_video_off);
        r1 = "getString(\n             …R.string.title_video_off)";
        goto L6
    }

    private final boolean t() {
        return com.yy.hiyo.channel.base.e0.h(i().T2().H(com.yy.appbase.account.b.n()));
    }

    private final boolean u() {
        return com.yy.hiyo.channel.base.e0.i(i().T2().H(com.yy.appbase.account.b.n()));
    }

    private final void v(boolean r9) {
        ((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).nf(i().T2().Eb(com.yy.appbase.account.b.n()), com.yy.appbase.account.b.n(), r9, true, null);
    }

    private final void w() {
        com.yy.appbase.ui.toast.h.j(com.yy.base.utils.x0.k(R.string.teenager_age_limit_open_camera_tip), com.yy.base.utils.x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.MULTI_VIDEO;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (i().T2().W8() == false) goto L6;
        r3.onSuccess(s());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        if (i().t().baseInfo.forbidAge == false) goto L7;
        w();
        return;
    L7:
        if (u() == false) goto L11;
        boolean r3 = false;
    L9:
        v(r3);
        com.yy.hiyo.channel.cbase.channelhiido.c.a.P(r3);
        return;
    L11:
        if (t() == false) goto L13;
        ToastUtils.l(j().getContext(), R.string.tips_open_video_forbid);
        return;
    L13:
        r3 = true;
        goto L9
    }
}
