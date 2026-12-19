package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.FamilyData;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.component.familygroup.familycall.FamilyCallPresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements d1.f {
        final /* synthetic */ m a;
        final /* synthetic */ com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> b;

        a(m r1, com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d("BaseToolEvent", "get role error code: " + r2 + " ,msg: " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r4, int r5) {
            ChannelInfo r6 = this.a.i().t().baseInfo;
            if (r6 == null) goto L5;
            String r7 = r6.getChannelId();
        L7:
            if (Intrinsics.c(r4, r7) == true) goto L9;
            return;
        L9:
            d1 r8 = this.a.i().t3();
            boolean r9 = true;
            if (r8 != null) goto L12;
        L14:
            r9 = false;
        L15:
            if (r9 == false) goto L18;
            this.b.onSuccess(m.s(this.a));
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "entry_show"));
            return;
        L18:
            return;
        L12:
            if (r8.O(com.yy.appbase.account.b.n()) != true) goto L14;
        L5:
            r7 = null;
            goto L7
        }
    }

    public m() {
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.bean.e s(m r0) {
        return r0.t();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_launch_family_call);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_launch_family_call)");
        r6.C(r0);
        r6.s(R.drawable.icon_launch_family_call_basic);
        return r6;
    }

    private final void u() {
        l();
        ((FamilyCallPresenter) k(FamilyCallPresenter.class)).uf(0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080028").p("function_id", "entry_click"));
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.FAMILY_CALL;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        ChannelInfo r5 = i().t().baseInfo;
        boolean r0 = true;
        if (r5 != null) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r6 == false) goto L11;
        return;
    L11:
        if (com.yy.hiyo.channel.component.familygroup.familycall.a.a.a() == true) goto L13;
        return;
    L13:
        com.yy.hiyo.channel.base.service.g0 r7 = i().E3();
        if (r7 == null) goto L20;
        FamilyData r8 = r7.k0();
        if (r8 == null) goto L20;
        if (r8.getFuncCall() == true) goto L20;
    L21:
        if (r0 == false) goto L23;
        return;
    L23:
        d1 r9 = i().t3();
        if (r9 == null) goto L27;
        r9.wd(new a(this, r4));
        return;
    L27:
        return;
    L20:
        r0 = false;
        goto L21
    L5:
        if (r5.isFamily() == true) goto L7;
        r6 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.f(r2);
        u();
    }
}
