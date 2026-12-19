package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.cbase.tools.IRevenueToolsModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.hiyo.channel.base.l.e {
        final /* synthetic */ l a;
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> b;

        a(l r1, com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void a(int r1, @Nullable String r2, @Nullable Exception r3) {
            l.s(this.a, null, this.b);
        }

        @Override // com.yy.hiyo.channel.base.l.e
        public void b(@Nullable MyChannelControlConfig r3) {
            l.s(this.a, r3, this.b);
        }
    }

    public l() {
    }

    public static final /* synthetic */ void s(l r0, MyChannelControlConfig r1, com.yy.appbase.push.pushhiido.a r2) {
        r0.v(r1, r2);
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.radio_live_diy_push_name);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.radio_live_diy_push_name)");
        r6.C(r0);
        r6.s(R.drawable.bottom_add_diy_push);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    private final void u(com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L9;
        r1.SJ(new a(this, r3));
        return;
    L9:
        return;
    }

    private final void v(MyChannelControlConfig r3, com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.enableDiyPush == true) goto L6;
        return;
    L6:
        if (i().R2().yf().mode == 400) goto L8;
    L11:
        r4.onSuccess(t());
        return;
    L8:
        if (i().t3().O(com.yy.appbase.account.b.n()) == true) goto L11;
        if (i().t3().N() == true) goto L11;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.DIY_PUSH;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        u(r3);
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        ((IRevenueToolsModulePresenter) k(IRevenueToolsModulePresenter.class)).lf();
    }
}
