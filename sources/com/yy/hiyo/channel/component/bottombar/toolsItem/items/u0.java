package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.c1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ u0 a;
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> b;

        b(u0 r1, com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.yy.hiyo.channel.cbase.module.radio.b r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r8, @NotNull Object... r9) {
            Intrinsics.checkNotNullParameter(r9, "ext");
            if (r8 == null) goto L43;
            u0 r10 = this.a;
            com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r0 = this.b;
            com.yy.mediaservice.x r1 = (com.yy.mediaservice.x) ServiceManagerProxy.getService(com.yy.mediaservice.x.class);
            boolean r2 = false;
            if (r1 == null) goto L9;
            String r3 = r10.i().e();
            Intrinsics.checkNotNullExpressionValue(r3, "channel.channelId");
            com.yy.mediaservice.room.a r4 = com.yy.mediaservice.x.a.a(r1, r3, false, 2, null);
            if (r4 == null) goto L9;
            boolean r5 = r4.y();
        L11:
            if (r8.i() == true) goto L13;
            return;
        L13:
            if (com.yy.appbase.extension.a.a(Boolean.valueOf(r5)) == false) goto L45;
            boolean r6 = r10.i().R2().yf().isVideoMode();
            com.yy.base.logger.m.l("BaseToolEvent", "getRadioConfig inVideoMode: %b", new Object[]{Boolean.valueOf(r6)});
            d1 r7 = r10.i().t3();
            if (r7 != null) goto L17;
        L19:
            boolean r11 = false;
        L20:
            if (r11 == false) goto L22;
        L21:
            r2 = true;
        L32:
            if (r2 == true) goto L34;
            return;
        L34:
            if (r8.j() == false) goto L38;
            if (r6 == false) goto L37;
            int r12 = R.string.btn_bottom_more_video_sing_close;
        L41:
            String r13 = com.yy.base.utils.x0.k(r12);
            Intrinsics.checkNotNullExpressionValue(r13, "txt");
            r0.onSuccess(u0.s(r10, r13, true));
            return;
        L37:
            r12 = R.string.btn_bottom_more_video_sing_open;
            goto L41
        L38:
            if (r6 == false) goto L40;
            r12 = R.string.btn_bottom_more_video_close;
            goto L41
        L40:
            r12 = R.string.btn_bottom_more_video_open;
            goto L41
        L22:
            d1 r14 = r10.i().t3();
            if (r14 != null) goto L25;
        L27:
            boolean r15 = false;
        L28:
            if (r15 == false) goto L32;
            if (r10.i().t().baseInfo.isGroupParty() == true) goto L32;
        L25:
            if (r14.S1() != true) goto L27;
            r15 = true;
            goto L28
        L17:
            if (r7.N() != true) goto L19;
            r11 = true;
            goto L20
        L45:
            return;
        L9:
            r5 = false;
            goto L11
        }
    }

    static {
        e = new a(null);
    }

    public u0() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(u0 r0, String r1, boolean r2) {
        return r0.t(r1, r2);
    }

    private final com.yy.hiyo.channel.base.bean.e t(String r8, boolean r9) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        r6.C(r8);
        r6.s(R.drawable.channel_video_live);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        Boolean r10 = Boolean.valueOf(r9);
        r6.b().put("video_switch", r10);
        return r6;
    }

    private final void u() {
        com.yy.appbase.ui.toast.h.j(com.yy.base.utils.x0.k(R.string.teenager_age_limit_open_camera_tip), com.yy.base.utils.x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.SING_VIDEO;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super.e(r4, r5);
        boolean r1 = true;
        if (i().t().baseInfo.isLoopMicRoom() == false) goto L6;
    L4:
        r1 = false;
    L14:
        if (r1 == true) goto L16;
        return;
    L16:
        if (i().R2().yf().isVideoMode() == false) goto L18;
        String r6 = com.yy.base.utils.x0.k(R.string.btn_bottom_more_video_sing_close);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.btn_b…om_more_video_sing_close)");
        r5.onSuccess(t(r6, false));
        return;
    L18:
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).pf(new b(this, r5));
        return;
    L6:
        if (n(r4) == true) goto L14;
        if (m() == true) goto L4;
        if (i().t3().d4() != 15) goto L4;
        if (i().t().baseInfo.isGroupParty() == true) goto L4;
        goto L4
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r6) {
        Intrinsics.checkNotNullParameter(r6, "bottomItemBean");
        super.f(r6);
        boolean r1 = ((IRadioModulePresenter) k(IRadioModulePresenter.class)).uf();
        com.yy.base.logger.m.l("BaseToolEvent", "onClick isInCloudGame: " + r1, new Object[0]);
        if (r1 == false) goto L6;
        ToastUtils.r(com.yy.base.utils.x0.k(R.string.tips_is_in_radio_cloud_gaming));
        return;
    L6:
        l();
        if ((r6.b().get("video_switch") instanceof Boolean) == false) goto L20;
        Object r7 = r6.b().get("video_switch");
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) r7).booleanValue() == true) goto L11;
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).Ff();
        return;
    L11:
        if (i().t().baseInfo.forbidAge == false) goto L13;
        u();
        return;
    L13:
        Object r8 = i().v().extra.get("PAID_LIVE_SETTING");
        if ((r8 instanceof c1) == false) goto L16;
        c1 r9 = (c1) r8;
    L17:
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).Kf(true, r9);
        return;
    L16:
        r9 = null;
        goto L17
    }
}
