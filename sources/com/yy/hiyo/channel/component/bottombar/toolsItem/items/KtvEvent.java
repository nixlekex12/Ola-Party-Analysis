package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class KtvEvent extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ KtvEvent a;
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> b;

        a(KtvEvent r1, com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r2) {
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

        public void a(@Nullable com.yy.hiyo.channel.cbase.module.radio.b r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            boolean r5 = true;
            if (r3 != null) goto L5;
        L7:
            r5 = false;
        L8:
            if (r5 == true) goto L10;
            return;
        L10:
            if (r3.j() == true) goto L12;
        L13:
            this.b.onSuccess(KtvEvent.s(this.a));
            return;
        L12:
            if (this.a.i().R2().yf().isVideoMode() == true) goto L13;
            return;
        L5:
            if (r3.e() != true) goto L7;
            goto L7
        }
    }

    public KtvEvent() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(KtvEvent r0) {
        return r0.t();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_bottom_add_ktv);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_bottom_add_ktv)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_ktv);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.KTV;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull final com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if (i().R2().yf().mode != 15) goto L15;
        if (i().t3().O(com.yy.appbase.account.b.n()) == true) goto L13;
        d1 r5 = i().t3();
        boolean r0 = true;
        if (r5 != null) goto L9;
    L11:
        r0 = false;
    L12:
        if (r0 == true) goto L13;
        return;
    L9:
        if (r5.N() != true) goto L11;
    L13:
        ((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).kf(new KtvEvent$checkPermission$1(r4, this));
        return;
    L15:
        if (n(r3) == false) goto L17;
    L22:
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).pf(new a(this, r4));
        return;
    L17:
        if (m() == false) goto L19;
        return;
    L19:
        if (i().t3().d4() == 15) goto L21;
        return;
    L21:
        if (i().t().baseInfo.isGroupParty() == false) goto L22;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "bottomItemBean");
        super.f(r4);
        if (i().R2().yf().mode == 14) goto L5;
    L8:
        int r5 = i().R2().yf().mode;
        l();
        if (r5 != 15) goto L11;
        ((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).sf(true);
        com.yy.hiyo.channel.cbase.channelhiido.c r6 = com.yy.hiyo.channel.cbase.channelhiido.c.a;
        String r0 = i().e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        r6.o(r0);
        return;
    L11:
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).Jf(true);
        boolean r7 = i().R2().yf().isVideoMode();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M0(5, r7);
        return;
    L5:
        if (((IRadioModulePresenter) k(IRadioModulePresenter.class)).uf() == false) goto L8;
        ToastUtils.r(com.yy.base.utils.x0.k(R.string.tips_radio_cloud_game_can_not_ktv));
    }
}
