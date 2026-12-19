package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {
    public t() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.btn_bottom_add_income_new);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.btn_bottom_add_income_new)");
        r6.C(r0);
        r6.s(R.drawable.icon_bottom_add_income);
        r6.D(com.yy.base.utils.i.e("#80ffffff"));
        return r6;
    }

    private final void t(String r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = com.yy.base.utils.x0.b(R.color.transparent);
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        com.yy.appbase.service.h0 r4 = (com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class);
        if (r4 == null) goto L6;
        r4.loadUrl(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.INCOME;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r4, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r5) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r5, "callback");
        super.e(r4, r5);
        if (i().R2().yf().mode != 14) goto L17;
        boolean r0 = false;
        if (n(r4) == false) goto L8;
    L6:
        r0 = true;
    L14:
        if (r0 == false) goto L24;
    L22:
        r5.onSuccess(s());
        return;
    L24:
        return;
    L8:
        if (m() == true) goto L14;
        if (i().t3().d4() != 15) goto L14;
        if (i().t().baseInfo.isGroupParty() == true) goto L14;
    L17:
        if (i().R2().yf().mode != 400) goto L22;
        if (i().t3().O(com.yy.appbase.account.b.n()) == true) goto L22;
        if (i().t3().N() == true) goto L22;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r3) {
        Intrinsics.checkNotNullParameter(r3, "bottomItemBean");
        super.f(r3);
        l();
        String r4 = UriProvider.K0(com.yy.appbase.account.b.n(), i().e());
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.Notification.URL);
        t(r4);
        com.yy.hiyo.channel.base.service.plugin.a r5 = i().R2();
        if (r5 == null) goto L7;
        ChannelPluginData r6 = r5.yf();
        if (r6 == null) goto L7;
        boolean r7 = r6.isVideoMode();
    L8:
        com.yy.hiyo.channel.cbase.channelhiido.f r0 = com.yy.hiyo.channel.cbase.channelhiido.f.a;
        r0.M0(10, r7);
        r0.J();
        return;
    L7:
        r7 = false;
        goto L8
    }
}
