package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public o() {
    }

    private final com.yy.hiyo.channel.base.bean.e s(boolean r8) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_bottom_add_flip);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_bottom_add_flip)");
        r6.C(r0);
        if (r8 == false) goto L5;
        int r1 = R.drawable.icon_bottom_add_flip;
    L6:
        r6.s(r1);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        Boolean r9 = Boolean.valueOf(r8);
        r6.b().put("flip_click", r9);
        return r6;
    L5:
        r1 = R.drawable.icon_bottom_add_flip_disable;
        goto L6
    }

    private final void t() {
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).switchCamera();
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.FLIP;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if (i().R2().yf().mode != 15) goto L9;
        if (i().T2().W8() == false) goto L19;
        boolean r5 = com.yy.hiyo.channel.base.e0.i(i().T2().H(com.yy.appbase.account.b.n()));
    L7:
        r4.onSuccess(s(r5));
        return;
    L19:
        return;
    L9:
        if (n(r3) == true) goto L17;
        if (m() == false) goto L13;
        return;
    L13:
        if (i().t3().d4() == 15) goto L15;
        return;
    L15:
        if (i().t().baseInfo.isGroupParty() == false) goto L17;
        return;
    L17:
        if (i().R2().yf().isVideoMode() == false) goto L24;
        r5 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        if (i().R2().yf().mode == 15) goto L5;
        t();
        boolean r4 = i().R2().yf().isVideoMode();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M0(7, r4);
        return;
    L5:
        if ((r3.b().get("flip_click") instanceof Boolean) == false) goto L11;
        Object r5 = r3.b().get("flip_click");
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r5).booleanValue() == false) goto L12;
        l();
        com.yy.hiyo.channel.cbase.channelhiido.c.a.m(((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).rf());
        return;
    L12:
        return;
    }
}
