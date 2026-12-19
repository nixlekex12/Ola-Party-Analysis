package com.yy.hiyo.channel.component.compat;

import com.live.party.R;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.appbase.ui.dialog.k0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.e5;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class GroupOptPresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    public static final class a implements h0 {
        final /* synthetic */ GroupOptPresenter a;

        a(GroupOptPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            ((TopPresenter) this.a.getPresenter(TopPresenter.class)).ag();
        }
    }

    public GroupOptPresenter() {
    }

    public static /* synthetic */ void jf(com.yy.base.callback.a r0) {
        mf(r0);
    }

    private static final void mf(com.yy.base.callback.a r1) {
        if (r1 == null) goto L5;
        r1.onResponse("");
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r8) {
        Intrinsics.checkNotNullParameter(r8, "mvpContext");
        super.mo751if(r8);
        e0 r0 = getChannel();
        if (r0 == null) goto L9;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        if (r1.S1() != true) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L19;
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_OPT_COMPAT_GUIDE);
        if ((r3 instanceof e5) == true) goto L14;
        return;
    L14:
        if (((e5) r3).b() == true) goto L16;
        return;
    L16:
        if (com.yy.base.utils.d1.g("owner_first_enter_group_dialog", true) == false) goto L22;
        com.yy.base.utils.d1.u("owner_first_enter_group_dialog", false);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_party_upgrade_admin_show"));
        new h(r8.getContext()).x(new f0(x0.k(R.string.tips_channel_update), x0.k(R.string.btn_owner_enter_group_guide_yes), x0.k(R.string.btn_owner_enter_group_guide_no), true, new a(this)));
        return;
    L22:
        return;
    L19:
        return;
    L9:
        r2 = false;
        goto L10
    }

    public final boolean kf() {
        if (getChannel().t3().d4() != 5) goto L5;
    L6:
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GROUP_OPT_COMPAT_GUIDE);
        if ((r0 instanceof e5) == true) goto L9;
        return false;
    L9:
        if (((e5) r0).a() == true) goto L11;
        return false;
    L11:
        return com.yy.base.utils.d1.g("member_first_click_party_dialog", true);
    L5:
        if (getChannel().t3().d4() == 10) goto L6;
        return false;
    }

    public final void lf(@Nullable final com.yy.base.callback.a<Object> r10) {
        com.yy.base.utils.d1.u("member_first_click_party_dialog", false);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "group_party_upgrade_menber_show"));
        h r0 = new h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        k0 r2 = new k0(x0.k(R.string.tips_channel_update_owner_member), x0.k(R.string.btn_owner_enter_group_guide_no), 0, false, new com.yy.hiyo.channel.component.compat.a(r10));
        r2.f(false);
        r0.x(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
