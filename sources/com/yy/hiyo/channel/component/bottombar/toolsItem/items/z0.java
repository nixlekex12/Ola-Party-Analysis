package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.general.IGeneralModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public z0() {
    }

    public static /* synthetic */ void s(z0 r0) {
        u(r0);
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.title_voice_call);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_voice_call)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_voice_call_gray);
        return r6;
    }

    private static final void u(z0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.l();
    }

    private final boolean v() {
        return false;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.CALL;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (v() == false) goto L6;
        r3.onSuccess(t());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        ((IGeneralModulePresenter) k(IGeneralModulePresenter.class)).kf(new y0(this));
    }
}
