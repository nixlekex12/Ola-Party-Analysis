package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.module.radio.IRadioModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.appbase.callback.b<com.yy.hiyo.channel.cbase.module.radio.b> {
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> a;
        final /* synthetic */ h0 b;

        a(com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r1, h0 r2) {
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
            if (r4 == false) goto L11;
            this.a.onSuccess(h0.s(this.b));
            return;
        L11:
            return;
        L5:
            if (r2.h() != true) goto L7;
            goto L7
        }
    }

    public h0() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(h0 r0) {
        return r0.t();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.title_screen_record);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_screen_record)");
        r6.C(r0);
        r6.s(R.drawable.icon_channel_capture_screen);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.SCREEN_RECORD;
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
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        l();
        ((IRadioModulePresenter) k(IRadioModulePresenter.class)).Bf();
        boolean r4 = i().R2().yf().isVideoMode();
        com.yy.hiyo.channel.cbase.channelhiido.f.a.M0(12, r4);
    }
}
