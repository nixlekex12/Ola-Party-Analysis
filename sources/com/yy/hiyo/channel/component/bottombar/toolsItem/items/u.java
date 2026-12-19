package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class u extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public u() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_bottom_add_light);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_bottom_add_light)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_light);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    private final void t() {
        ((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).mf();
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.LIGHTING;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r6) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super.e(r5, r6);
        if (((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).jf() == false) goto L13;
        t();
        d1 r7 = i().t3();
        boolean r0 = true;
        if (r7 != null) goto L7;
    L9:
        r0 = false;
    L10:
        if (r0 == false) goto L14;
        r6.onSuccess(s());
        return;
    L14:
        return;
    L7:
        if (r7.O(com.yy.appbase.account.b.n()) != true) goto L9;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        ((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).pf();
        com.yy.hiyo.channel.cbase.channelhiido.c.a.s();
    }
}
