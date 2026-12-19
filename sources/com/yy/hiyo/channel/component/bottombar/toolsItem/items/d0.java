package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<com.yy.hiyo.channel.base.bean.b1> {
        final /* synthetic */ d0 a;
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> b;

        b(d0 r1, com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.base.bean.b1 r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull com.yy.hiyo.channel.base.bean.b1 r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r4, "ext");
            com.yy.hiyo.channel.cbase.channelhiido.d r5 = com.yy.hiyo.channel.cbase.channelhiido.d.a;
            String r6 = this.a.i().e();
            Intrinsics.checkNotNullExpressionValue(r6, "channel.channelId");
            r5.v(r6, this.a.i().R2().yf().isPaidLive());
            this.b.onSuccess(d0.s(this.a, !d1.g("key_paid_live_guide_show", false)));
        }
    }

    static {
        e = new a(null);
    }

    public d0() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(d0 r0, boolean r1) {
        return r0.t(r1);
    }

    private final com.yy.hiyo.channel.base.bean.e t(boolean r8) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.title_paid_live);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_paid_live)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_paidlive);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        r6.v(r8);
        Boolean r9 = Boolean.valueOf(r8);
        r6.b().put("paid_live_red_point", r9);
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.PAID_LIVE;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if (m() == false) goto L5;
        return;
    L5:
        if (i().t3().d4() == 15) goto L7;
        return;
    L7:
        if (i().R2().yf().isVideoMode() == false) goto L12;
        com.yy.hiyo.channel.base.service.a1 r5 = (com.yy.hiyo.channel.base.service.a1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.a1.class);
        String r0 = i().e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        r5.c7(r0, new b(this, r4));
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r5) {
        Intrinsics.checkNotNullParameter(r5, "bottomItemBean");
        super.f(r5);
        l();
        if (((IRadioModulePresenter) k(IRadioModulePresenter.class)).sf() == false) goto L6;
        ToastUtils.l(j().getContext(), R.string.tips_unable_to_switch_to_pay_live);
        return;
    L6:
        com.yy.hiyo.channel.base.service.a1 r1 = (com.yy.hiyo.channel.base.service.a1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.a1.class);
        String r2 = i().e();
        Intrinsics.checkNotNullExpressionValue(r2, "channel.channelId");
        com.yy.hiyo.channel.base.bean.b1 r3 = r1.zI(r2).getConfig();
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).Gf(r3, 1);
        if ((r5.b().get("paid_live_red_point") instanceof Boolean) == false) goto L11;
        Object r6 = r5.b().get("paid_live_red_point");
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r6).booleanValue() == false) goto L11;
        d1.u("key_paid_live_guide_show", true);
    L11:
        com.yy.hiyo.channel.cbase.channelhiido.d r7 = com.yy.hiyo.channel.cbase.channelhiido.d.a;
        String r0 = i().e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        r7.u(r0, i().R2().yf().isPaidLive());
    }
}
