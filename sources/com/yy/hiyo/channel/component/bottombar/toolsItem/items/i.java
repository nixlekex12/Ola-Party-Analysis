package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.plugintools.IPlayToolsManager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public i() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_voice_room_menu_calculator);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_voice_room_menu_calculator)");
        r6.C(r0);
        r6.s(R.drawable.voice_count_action);
        return r6;
    }

    private final boolean t() {
        if (com.yy.appbase.unifyconfig.config.z0.b.a() == false) goto L11;
        d1 r0 = i().t3();
        if (r0 != null) goto L7;
    L9:
        return false;
    L7:
        if (r0.S1() != true) goto L9;
        return true;
    L11:
        d1 r1 = i().t3();
        if (r1 != null) goto L14;
    L16:
        boolean r2 = false;
    L17:
        if (r2 == true) goto L21;
        if (i().t3().J() == true) goto L21;
    L23:
        if (i().t3().d4() == 10) goto L25;
    L27:
        return false;
    L25:
        if (i().T2().g6().isInFirstSeat(com.yy.appbase.account.b.n()) == false) goto L27;
        return true;
    L21:
        if (i().T2().Fa(com.yy.appbase.account.b.n()) == false) goto L23;
        return true;
    L14:
        if (r1.N() != true) goto L16;
        r2 = true;
        goto L17
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.CALCULATOR;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (t() == false) goto L6;
        r3.onSuccess(s());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        l();
        ((IPlayToolsManager) k(IPlayToolsManager.class)).jf();
    }
}
