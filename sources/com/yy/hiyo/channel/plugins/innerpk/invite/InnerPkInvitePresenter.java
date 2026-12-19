package com.yy.hiyo.channel.plugins.innerpk.invite;

import androidx.fragment.app.FragmentActivity;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.service.pluginservice.a;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.plugins.audiopk.invite.data.l;
import com.yy.hiyo.channel.plugins.innerpk.invite.ui.InnerPkInvitePanel;
import com.yy.hiyo.channel.plugins.innerpk.invite.ui.g;
import com.yy.hiyo.channel.plugins.voiceroom.b;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class InnerPkInvitePresenter extends BaseChannelPresenter<b, ChannelPageContext<b>> implements g {

    @Nullable
    private l h;
    private long i;

    @Nullable
    private InnerPkInvitePanel j;

    public InnerPkInvitePresenter() {
    }

    public static final /* synthetic */ InnerPkInvitePanel jf(InnerPkInvitePresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ void kf(InnerPkInvitePresenter r0, long r1) {
        r0.i = r1;
    }

    private final com.yy.hiyo.channel.plugins.innerpk.services.b lf() {
        a r0 = getChannel().c3(com.yy.hiyo.channel.plugins.innerpk.services.b.class);
        Intrinsics.checkNotNullExpressionValue(r0, "channel.getPluginService…nerPkService::class.java)");
        return (com.yy.hiyo.channel.plugins.innerpk.services.b) r0;
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.invite.ui.g
    public void A0(long r1) {
        this.i = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.invite.ui.g
    public void D() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.t0();
        r0.disablePullRefresh = true;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L8;
        h0 r2 = (h0) r1.U(h0.class);
        if (r2 == null) goto L9;
        r2.loadUrl(r0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.invite.ui.g
    public void I() {
        if (this.h != null) goto L7;
        m.d("InnerPkInvitePresenter", "惩罚文案为空，请检查配置！", new Object[0]);
        return;
    L7:
        if (this.i > 0) goto L10;
        m.d("InnerPkInvitePresenter", "未选择时长，请检查配置！", new Object[0]);
        return;
    L10:
        InnerPkInvitePanel r0 = this.j;
        if (r0 == null) goto L13;
        ef().getPanelLayer().jc(r0, true);
    L13:
        com.yy.hiyo.channel.plugins.innerpk.services.b r3 = lf();
        String r4 = e();
        l r1 = this.h;
        Intrinsics.e(r1);
        String r5 = r1.b();
        long r6 = this.i;
        l r2 = this.h;
        Intrinsics.e(r2);
        r3.bi(r4, r5, r6, r2.a(), false, InnerPkInvitePresenter$onStartClick$2.INSTANCE);
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.invite.ui.g
    public void O0(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "punish");
        this.h = r2;
    }

    @Override // com.yy.hiyo.channel.plugins.innerpk.invite.ui.g
    public void m() {
        this.j = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showInvitePanel() {
        InnerPkInvitePanel r0 = this.j;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L12;
        m.d("InnerPkInvitePresenter", "showInvitePanel is showing", new Object[0]);
        return;
    L12:
        if (this.j != null) goto L14;
        FragmentActivity r2 = ((ChannelPageContext) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mvpContext.context");
        this.j = new InnerPkInvitePanel(r2, this);
    L14:
        lf().Wh(e(), new AnonymousClass1(this));
        ef().getPanelLayer().xc(this.j, true);
        return;
    L5:
        if (r0.isShowing() != true) goto L7;
        r1 = true;
        goto L8
    }
}
