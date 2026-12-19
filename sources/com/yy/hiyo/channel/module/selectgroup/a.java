package com.yy.hiyo.channel.module.selectgroup;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.create.ChannelCreatorControllerEnter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.mvp.base.r;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends r implements com.yy.hiyo.channel.module.selectgroup.callback.d, com.yy.hiyo.channel.module.selectgroup.callback.c, com.yy.hiyo.channel.module.selectgroup.callback.a {

    @Nullable
    private SelectChannelWindow b;

    @NotNull
    private e c;

    public a(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
        this.c = new e();
        z.i().p(com.yy.appbase.notify.a.x0, this);
    }

    private final void requestData() {
        com.yy.base.logger.m.l("SelectChannelController", "requestData", new Object[0]);
        this.c.b(com.yy.appbase.account.b.n(), "", true, this);
    }

    @Override // com.yy.hiyo.channel.module.selectgroup.callback.c
    public void K() {
        com.yy.hiyo.channel.base.bean.create.a r0 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.l);
        r0.t = 11;
        r0.E = false;
        Intrinsics.checkNotNullExpressionValue(r0, "params");
        ChannelCreatorControllerEnter.e(r0, false, 2, null);
    }

    @Override // com.yy.hiyo.channel.module.selectgroup.callback.d
    public void b(long r2, @Nullable String r4) {
        com.yy.base.logger.m.l("SelectChannelController", "onFail, code:%s, msg:%s", new Object[]{Long.valueOf(r2), r4});
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L11;
        com.yy.base.logger.m.l("SelectChannelController", "open channel select", new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "choose_show_group_page_show"));
        h r1 = vO();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext");
        SelectChannelWindow r6 = new SelectChannelWindow(r1, this, this);
        this.b = r6;
        this.mWindowMgr.r(r6, true);
        requestData();
        return;
    L11:
        return;
    L5:
        if (r4.what != com.yy.hiyo.channel.b.h) goto L7;
        r5 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.module.selectgroup.callback.a
    public void iq(long r3, @Nullable String r5) {
        getDialogLinkManager().a();
        if (((int) r3) != 1840) goto L5;
        ToastUtils.l(this.mContext, R.string.tips_select_max_count);
    L5:
        com.yy.base.logger.m.l("SelectChannelController", "onChannelChooseFail onFail, code:%s, msg:%s", new Object[]{Long.valueOf(r3), r5});
    }

    @Override // com.yy.hiyo.channel.module.selectgroup.callback.c
    public void kM(int r3, @NotNull com.yy.hiyo.channel.module.selectgroup.data.a r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "item");
        m0 r0 = new m0();
        getDialogLinkManager().x(r0);
        ArrayList r1 = new ArrayList();
        r1.add(r4.c());
        this.c.c(r3, r1, r5, this);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        requestData();
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.appbase.notify.a.x0) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.hiyo.channel.module.selectgroup.callback.d
    public void onSuccess(@NotNull List<com.yy.hiyo.channel.module.selectgroup.data.a> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        SelectChannelWindow r0 = this.b;
        if (r0 == null) goto L6;
        r0.Cc(r2);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.b = null;
    }

    @Override // com.yy.hiyo.channel.module.selectgroup.callback.a
    public void p7(int r4, boolean r5) {
        com.yy.base.logger.m.l("SelectChannelController", "onChannelChooseSuccess", new Object[0]);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "choose_show_group_page_click");
        if (r5 == false) goto L5;
        String r1 = "1";
    L6:
        i.O(r0.p("group_page_switch", r1));
        SelectChannelWindow r2 = this.b;
        if (r2 == null) goto L9;
        r2.Ec(r4, r5);
    L9:
        getDialogLinkManager().a();
        return;
    L5:
        r1 = "2";
        goto L6
    }
}
