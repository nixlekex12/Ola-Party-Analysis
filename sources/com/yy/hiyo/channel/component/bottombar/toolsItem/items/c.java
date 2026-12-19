package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public c() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r1 = i().R2().yf().getId();
        Intrinsics.checkNotNullExpressionValue(r1, "channel.pluginService.curPluginData.id");
        r0.v3(r1);
        com.yy.hiyo.channel.base.bean.e r2 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r3 = com.yy.base.utils.x0.k(R.string.title_atmosphere);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.title_atmosphere)");
        r2.C(r3);
        r2.s(R.drawable.icon_background_setting);
        return r2;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.ATMOSPHERE;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r5, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r6) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, "callback");
        super.e(r5, r6);
        if (i().R2().yf().mode != 12) goto L5;
        return;
    L5:
        if (i().R2().yf().mode != 13) goto L7;
        return;
    L7:
        if (i().R2().yf().mode != 14) goto L9;
        return;
    L9:
        if (i().R2().yf().mode != 300) goto L11;
        return;
    L11:
        if (i().R2().yf().mode != 11) goto L13;
        return;
    L13:
        if (i().R2().yf().mode == 102) goto L36;
        d1 r7 = i().t3();
        boolean r0 = true;
        if (r7 != null) goto L18;
    L20:
        r0 = false;
    L21:
        if (r0 == false) goto L33;
        com.yy.appbase.unifyconfig.config.a r8 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r8 instanceof q2) == true) goto L25;
        return;
    L25:
        if (((q2) r8).a().W1 == false) goto L35;
        r6.onSuccess(s());
        return;
    L35:
        return;
    L33:
        return;
    L18:
        if (r7.I8(com.yy.appbase.account.b.n()) != true) goto L20;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        l();
        com.yy.hiyo.channel.cbase.channelhiido.a r4 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r0 = i().R2().yf().getId();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.pluginService.curPluginData.id");
        r4.u3(r0);
        ((IRevenueToolsModulePresenter) k(IRevenueToolsModulePresenter.class)).wf();
    }
}
