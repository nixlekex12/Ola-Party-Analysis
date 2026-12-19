package com.yy.hiyo.channel.component.channellist.ui;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.component.channellist.DrawerContext;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.webservice.WebEnvSettings;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.anchorlevel.StatType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class PartyDataVM extends BasePresenter<DrawerContext> implements j0 {

    @NotNull
    private final PartyDataModel a;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> b;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> c;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Integer> d;

    @NotNull
    private final com.yy.appbase.safelivedata.a<String> f;

    @NotNull
    private final kotlin.j g;

    public PartyDataVM() {
        this.a = new PartyDataModel();
        this.b = new com.yy.appbase.safelivedata.a();
        this.c = new com.yy.appbase.safelivedata.a();
        this.d = new com.yy.appbase.safelivedata.a();
        this.f = new com.yy.appbase.safelivedata.a();
        this.g = kotlin.k.b(PartyDataVM$hasRoomDataPermission$2.INSTANCE);
    }

    public static /* synthetic */ void Xe(Function1 r0, MyChannelControlConfig r1) {
        Ze(r0, r1);
    }

    private final void Ye(final Function1<? super Boolean, Unit> r3) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) r0.U(com.yy.hiyo.channel.base.l.class);
        if (r1 == null) goto L9;
        r1.SJ(new k0(r3));
        return;
    L9:
        return;
    }

    private static final void Ze(Function1 r1, MyChannelControlConfig r2) {
        Intrinsics.checkNotNullParameter(r1, "$next");
        if (r2 == null) goto L8;
        ChannelCommonConfig r3 = r2.commonConfig;
        if (r3 == null) goto L9;
        r1.invoke(Boolean.valueOf(r3.isDrawerDataEntryH5Enable()));
        return;
    L9:
        return;
    }

    private final void af() {
        Ye(new PartyDataVM$checkRoomDataPermission$1(this));
    }

    private final void bf() {
        this.a.a(StatType.StatTypeParty, getMvpContext().g(), new PartyDataVM$fetchData$1(this));
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        bf();
        af();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public /* bridge */ /* synthetic */ LiveData Ge() {
        return ff();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Integer> cf() {
        return this.c;
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public /* bridge */ /* synthetic */ LiveData d2() {
        return cf();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Integer> df() {
        return this.b;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Integer> ef() {
        return this.d;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Pair<Boolean, String>> ff() {
        return (com.yy.appbase.safelivedata.a) this.g.getValue();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public /* bridge */ /* synthetic */ LiveData getTimeZone() {
        return gf();
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<String> gf() {
        return this.f;
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public /* bridge */ /* synthetic */ LiveData ic() {
        return ef();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public void qe() {
        StringBuilder r0 = new StringBuilder();
        r0.append("openRoomDataUrl ");
        Pair<Boolean, String> r1 = ff().f();
        String r2 = null;
        if (r1 == null) goto L5;
        String r3 = r1.getSecond();
    L6:
        r0.append(r3);
        com.yy.base.logger.m.l("FTVoiceRoom.Drawer.PartyData", r0.toString(), new Object[0]);
        Pair<Boolean, String> r4 = ff().f();
        if (r4 == null) goto L9;
        r2 = r4.getSecond();
    L9:
        com.yy.appbase.service.h0 r5 = (com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class);
        if (r5 == null) goto L13;
        r5.sw(r2, "");
        return;
    L13:
        return;
    L5:
        r3 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public void ra() {
        com.yy.base.logger.m.l("FTVoiceRoom.Drawer.PartyData", "openFansClubUrl", new Object[0]);
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = UriProvider.Z();
        r1.isShowBackBtn = false;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r1.usePageTitle = false;
        r1.webViewBackgroundColor = x0.b(R.color.transparent);
        r1.webWindowAnimator = false;
        r1.hideLastWindow = false;
        com.yy.appbase.service.h0 r0 = (com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class);
        if (r0 == null) goto L6;
        r0.loadUrl(r1);
        return;
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public /* bridge */ /* synthetic */ LiveData s3() {
        return df();
    }

    @Override // com.yy.hiyo.channel.component.channellist.ui.j0
    public void x7() {
        com.yy.base.logger.m.l("FTVoiceRoom.Drawer.PartyData", "openIncomeUrl", new Object[0]);
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = UriProvider.K0(com.yy.appbase.account.b.n(), getMvpContext().g());
        r1.isShowBackBtn = false;
        r1.isFullScreen = true;
        r1.disablePullRefresh = true;
        r1.usePageTitle = false;
        r1.webViewBackgroundColor = x0.b(R.color.transparent);
        r1.webWindowAnimator = false;
        r1.hideLastWindow = false;
        com.yy.appbase.service.h0 r0 = (com.yy.appbase.service.h0) ServiceManagerProxy.getService(com.yy.appbase.service.h0.class);
        if (r0 == null) goto L6;
        r0.loadUrl(r1);
        return;
    }
}
