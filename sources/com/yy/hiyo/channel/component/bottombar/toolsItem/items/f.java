package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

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

    public f() {
    }

    public static /* synthetic */ void s(com.yy.appbase.push.pushhiido.a r0, f r1, Integer r2) {
        u(r0, r1, r2);
    }

    public static /* synthetic */ void t(com.yy.appbase.push.pushhiido.a r0, f r1, Integer r2) {
        v(r0, r1, r2);
    }

    private static final void u(com.yy.appbase.push.pushhiido.a r1, f r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        if (r3.intValue() >= 2) goto L6;
        r1.onSuccess(r2.w(false));
        return;
    }

    private static final void v(com.yy.appbase.push.pushhiido.a r1, f r2, Integer r3) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r1.onSuccess(r2.w(!d1.g("key_audience_mic_link_beauty_guide_show", false)));
    }

    private final com.yy.hiyo.channel.base.bean.e w(boolean r8) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_bottom_add_beauty);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_bottom_add_beauty)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_face);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        r6.v(r8);
        Boolean r9 = Boolean.valueOf(r8);
        r6.b().put("beauty_key", r9);
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.FACE;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if (n(r3) == true) goto L15;
        if (m() == true) goto L12;
        if (i().t3().d4() != 15) goto L12;
        if (i().t().baseInfo.isGroupParty() == false) goto L15;
    L12:
        if (p1.b.a() == true) goto L20;
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).kf(new e(r4, this));
        return;
    L20:
        return;
    L15:
        if (i().R2().yf().isVideoMode() == true) goto L17;
        return;
    L17:
        if (p1.b.a() == true) goto L23;
        ((com.yy.hiyo.channel.cbase.module.radio.config.c) r3.getPresenter(com.yy.hiyo.channel.cbase.module.radio.config.c.class)).af(new d(r4, this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "bottomItemBean");
        super.f(r4);
        l();
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).Ef();
        boolean r0 = i().R2().yf().isVideoMode();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M0(4, r0);
        if ((r4.b().get("beauty_key") instanceof Boolean) == false) goto L8;
        Object r5 = r4.b().get("beauty_key");
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r5).booleanValue() == false) goto L9;
        d1.u("key_audience_mic_link_beauty_guide_show", true);
        return;
    L9:
        return;
    }
}
