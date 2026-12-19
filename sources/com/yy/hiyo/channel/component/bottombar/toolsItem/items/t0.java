package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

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

    public t0() {
    }

    private final com.yy.hiyo.channel.base.bean.e s(boolean r8) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        r6.C("debugInfo");
        r6.s(R.drawable.ic_radio_image_debug_btn);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        Boolean r9 = Boolean.valueOf(r8);
        r6.b().put("debug_key", r9);
        return r6;
    }

    private final boolean t() {
        return ((IRadioModulePresenter) k(IRadioModulePresenter.class)).vf();
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.RADIO_DEBUG;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super.e(r4, r5);
        if (n(r4) == true) goto L29;
        if (m() == true) goto L12;
        if (i().t3().d4() != 15) goto L12;
        if (i().t().baseInfo.isGroupParty() == false) goto L29;
    L12:
        if (t() == false) goto L14;
    L27:
        com.yy.base.logger.m.l("BaseToolEvent", "initList, audience can not switch quality!", new Object[0]);
        return;
    L14:
        if (i().R2().yf().isVideoMode() == false) goto L27;
        if (com.yy.hiyo.channel.cbase.module.radio.config.a.a.a() == true) goto L23;
        com.yy.mediaservice.g r6 = i().D3().h();
        if (r6 == null) goto L20;
        com.yy.hiyo.voice.base.mediav1.bean.c r7 = r6.l();
    L21:
        if (r7 == null) goto L27;
    L20:
        r7 = null;
    L23:
        if (com.yy.base.g.f == true) goto L25;
        return;
    L25:
        if (d1.g("show_live_open_video_debug_info", false) == false) goto L38;
        com.yy.hiyo.channel.base.bean.e r8 = s(false);
    L35:
        r5.onSuccess(r8);
        return;
    L38:
        return;
    L29:
        if (i().R2().yf().isVideoMode() == true) goto L31;
        return;
    L31:
        if (com.yy.base.g.f == true) goto L33;
        return;
    L33:
        if (d1.g("show_live_open_video_debug_info", false) == false) goto L42;
        r8 = s(true);
        goto L35
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        l();
        if ((r3.b().get("debug_key") instanceof Boolean) == false) goto L5;
        Object r4 = r3.b().get("debug_key");
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.Boolean");
        boolean r5 = ((Boolean) r4).booleanValue();
    L6:
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).lf(r5);
        return;
    L5:
        r5 = false;
        goto L6
    }
}
