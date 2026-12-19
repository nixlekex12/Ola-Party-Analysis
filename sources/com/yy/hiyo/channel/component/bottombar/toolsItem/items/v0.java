package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class v0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> a;
        final /* synthetic */ v0 b;

        a(com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r1, v0 r2) {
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

        public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            boolean r4 = true;
            if (r2 != null) goto L5;
        L7:
            r4 = false;
        L8:
            if (r4 == true) goto L10;
            return;
        L10:
            if (((com.yy.hiyo.pk.base.video.a) ServiceManagerProxy.c().U(com.yy.hiyo.pk.base.video.a.class)).Ow() == false) goto L14;
            com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r5 = this.a;
            v0 r6 = this.b;
            r5.onSuccess(v0.s(r6, v0.t(r6)));
            return;
        L14:
            return;
        L5:
            if (r2.f() != true) goto L7;
            goto L7
        }
    }

    public v0() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(v0 r0, boolean r1) {
        return r0.v(r1);
    }

    public static final /* synthetic */ boolean t(v0 r0) {
        return r0.x();
    }

    private final void u() {
        boolean r1 = ((IRadioModulePresenter) k(IRadioModulePresenter.class)).uf();
        com.yy.base.logger.m.l("BaseToolEvent", "onClick isInCloudGame: " + r1, new Object[0]);
        if (r1 == false) goto L7;
        ToastUtils.r(com.yy.base.utils.x0.k(R.string.tips_is_in_radio_cloud_gaming));
        return;
    L7:
        if (w() == false) goto L10;
        ToastUtils.l(j().getContext(), R.string.short_tips_is_linking);
        return;
    L10:
        l();
        boolean r2 = x();
        IRadioModulePresenter r0 = (IRadioModulePresenter) k(IRadioModulePresenter.class);
        if (r2 == false) goto L13;
        r0.Hf();
        return;
    L13:
        r0.Af();
    }

    private final com.yy.hiyo.channel.base.bean.e v(boolean r8) {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        if (r8 == false) goto L5;
        int r9 = R.string.btn_bottom_more_video_pk_close;
    L6:
        String r10 = com.yy.base.utils.x0.k(r9);
        Intrinsics.checkNotNullExpressionValue(r10, "getString(\n             …btn_bottom_more_video_pk)");
        r6.C(r10);
        r6.s(R.drawable.bottom_add_video_pk);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    L5:
        r9 = R.string.btn_bottom_more_video_pk;
        goto L6
    }

    private final boolean w() {
        return ((IRadioModulePresenter) k(IRadioModulePresenter.class)).sf();
    }

    private final boolean x() {
        return ((IRadioModulePresenter) k(IRadioModulePresenter.class)).xf();
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.VIDEO_PK;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (n(r2) == true) goto L11;
        if (m() == false) goto L7;
        return;
    L7:
        if (i().t3().d4() == 15) goto L9;
        return;
    L9:
        if (i().t().baseInfo.isGroupParty() == false) goto L11;
        return;
    L11:
        if (i().R2().yf().isVideoMode() == false) goto L17;
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).pf(new a(r3, this));
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        u();
    }
}
