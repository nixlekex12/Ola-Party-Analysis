package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.component.bottombar.toolsItem.turntable.TurnTablePresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class s0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public s0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.cbase.channelhiido.a.a.d5();
        com.yy.hiyo.channel.base.bean.e r0 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r1 = com.yy.base.utils.x0.k(R.string.short_tips_tools_turn_table);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.short_tips_tools_turn_table)");
        r0.C(r1);
        r0.s(R.drawable.icon_turn_table);
        r0.D(com.yy.base.utils.i.e("#80ffffff"));
        return r0;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.TurnTable;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if (i().t3().O(com.yy.appbase.account.b.n()) == true) goto L9;
        if (i().t3().N() == true) goto L9;
        if (i().t3().J() == true) goto L9;
        return;
    L9:
        if (((TurnTablePresenter) k(TurnTablePresenter.class)).nf() == false) goto L13;
        r4.onSuccess(s());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        String r3 = ((TurnTablePresenter) k(TurnTablePresenter.class)).lf();
        ((com.yy.appbase.service.i0) ServiceManagerProxy.getService(com.yy.appbase.service.i0.class)).nO(r3);
        com.yy.hiyo.channel.cbase.channelhiido.a.a.c5();
    }
}
