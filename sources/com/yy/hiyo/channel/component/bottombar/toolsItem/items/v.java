package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.cbase.module.multivideo.IMultiVideoModulePresenter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ v a;

        a(v r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.framework.core.ui.dialog.frame.h r0 = this.a.j().getDialogLinkManager();
            if (r0 == null) goto L6;
            r0.a();
            return;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            com.yy.appbase.ui.dialog.g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            com.yy.appbase.ui.dialog.g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            ((IMultiVideoModulePresenter) this.a.k(IMultiVideoModulePresenter.class)).lf(true);
            this.a.l();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "owner_room_lock_click").p("islock", "1"));
        }
    }

    public v() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        boolean r0 = i().t().dynamicInfo.mIsAllSeatLock;
        com.yy.hiyo.channel.base.bean.e r7 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        if (r0 == false) goto L5;
        int r1 = R.string.btn_bottom_add_unlock;
    L6:
        String r2 = com.yy.base.utils.x0.k(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(\n             …ring.btn_bottom_add_lock)");
        r7.C(r2);
        r7.s(R.drawable.icon_bottom_add_lock);
        r7.D(com.yy.base.utils.i.e("#80ffffff"));
        return r7;
    L5:
        r1 = R.string.btn_bottom_add_lock;
        goto L6
    }

    private final void t() {
        com.yy.appbase.ui.dialog.f0 r0 = new com.yy.appbase.ui.dialog.f0.e().e(com.yy.base.utils.x0.k(R.string.tips_lock_confirm)).c(true).g(true).h(com.yy.base.utils.x0.k(R.string.dialog_btn_no)).f(com.yy.base.utils.x0.k(R.string.dialog_btn_yes)).d(new a(this)).a();
        com.yy.framework.core.ui.dialog.frame.h r1 = j().getDialogLinkManager();
        if (r1 == null) goto L6;
        r1.x(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.LOCK;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r3, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r4) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        Intrinsics.checkNotNullParameter(r4, "callback");
        super.e(r3, r4);
        if (i().t3().O(com.yy.appbase.account.b.n()) == true) goto L11;
        d1 r5 = i().t3();
        boolean r0 = true;
        if (r5 != null) goto L7;
    L9:
        r0 = false;
    L10:
        if (r0 == true) goto L11;
        return;
    L7:
        if (r5.N() != true) goto L9;
    L11:
        r4.onSuccess(s());
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        if (i().t().dynamicInfo.mIsAllSeatLock == true) goto L5;
        t();
        return;
    L5:
        ((IMultiVideoModulePresenter) k(IMultiVideoModulePresenter.class)).lf(!i().t().dynamicInfo.mIsAllSeatLock);
        l();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20045047").p("function_id", "owner_room_lock_click").p("islock", "0"));
    }
}
