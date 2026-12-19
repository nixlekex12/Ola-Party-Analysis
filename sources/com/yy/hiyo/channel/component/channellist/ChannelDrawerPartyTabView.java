package com.yy.hiyo.channel.component.channellist;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.component.channelactivity.view.activity.ActModuleView;
import com.yy.hiyo.channel.component.channellist.ui.PartyListTitleBehavior;
import com.yy.hiyo.channel.plugins.family.base.n;
import com.yy.hiyo.channel.plugins.family.base.q;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.subpage.module.channelinfo.DrawerChannelInfoLayer;
import com.yy.hiyo.channel.subpage.module.channeltoplayer.DrawerChannelOnlineUserLayer;
import com.yy.hiyo.im.session.base.view.PartySource;
import com.yy.weight.YYPlaceHolderView;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelDrawerPartyTabView extends YYFrameLayout implements ChannelDrawerOuterLayerLayout.b {

    @NotNull
    private final ChannelDrawerContext a;

    @Nullable
    private final g b;

    @Nullable
    private DrawerChannelOnlineUserLayer c;

    @Nullable
    private DrawerChannelInfoLayer d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @NotNull
    private final j j;

    @Nullable
    private com.yy.hiyo.im.session.base.view.a k;

    @NotNull
    private final j l;

    @NotNull
    private String m;
    private boolean n;

    public static final class a implements com.yy.appbase.callback.b<q> {
        final /* synthetic */ ChannelDrawerPartyTabView a;
        final /* synthetic */ Function1<String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(ChannelDrawerPartyTabView r1, Function1<? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(q r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            m.l("ChannelDrawerPartyTabView", "getUserFamilyInfo code = " + r1, new Object[0]);
            Function1<String, Unit> r4 = this.b;
            ChannelDetailInfo r5 = this.a.getDrawerContext().g().x().a1();
            if (r5 == null) goto L7;
            ChannelInfo r6 = r5.baseInfo;
            if (r6 == null) goto L7;
            String r7 = r6.pid;
        L8:
            r4.invoke(r7);
            return;
        L7:
            r7 = null;
            goto L8
        }

        public void a(@NotNull q r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2.b() == true) goto L5;
        L7:
            Function1<String, Unit> r4 = this.b;
            ChannelDetailInfo r5 = this.a.getDrawerContext().g().x().a1();
            if (r5 == null) goto L12;
            ChannelInfo r6 = r5.baseInfo;
            if (r6 == null) goto L12;
            String r7 = r6.pid;
        L13:
            r4.invoke(r7);
            return;
        L12:
            r7 = null;
            goto L13
        L5:
            if (r2.f() == false) goto L7;
            ChannelDrawerPartyTabView.wc(this.a, true);
            Function1<String, Unit> r8 = this.b;
            com.yy.hiyo.channel.plugins.family.base.c r9 = r2.a();
            Intrinsics.e(r9);
            r8.invoke(r9.b());
        }
    }

    @JvmOverloads
    public ChannelDrawerPartyTabView(@NotNull ChannelDrawerContext r2, @Nullable g r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "drawerContext");
        super(r2.getContext(), r4, r5);
        this.a = r2;
        this.b = r3;
        this.f = k.b(new ChannelDrawerPartyTabView$mTopPlaceHolder$2(this));
        this.g = k.b(new ChannelDrawerPartyTabView$mChannelInfoPlaceHolder$2(this));
        this.h = k.b(new ChannelDrawerPartyTabView$mChannelGameHolder$2(this));
        this.i = k.b(new ChannelDrawerPartyTabView$mChannelPartyListHolder$2(this));
        this.j = k.b(new ChannelDrawerPartyTabView$mListContentLayout$2(this));
        this.l = k.b(new ChannelDrawerPartyTabView$actModuleView$2(this));
        this.m = "";
        View.inflate(getContext(), R.layout.layout_channel_drawer_party, this);
        Bc(new AnonymousClass1(this));
    }

    public /* synthetic */ ChannelDrawerPartyTabView(ChannelDrawerContext r1, g r2, AttributeSet r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 4) == 0) goto L6;
        r3 = null;
    L6:
        if ((r5 & 8) == 0) goto L8;
        r4 = 0;
    L8:
        this(r1, r2, r3, r4);
    }

    private final void Ac() {
        View r0 = findViewById(R.id.callBackView);
        final int r1 = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(com.yy.base.g.b);
        ViewGroup.LayoutParams r2 = r0.getLayoutParams();
        Intrinsics.f(r2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.d) r2).o(new PartyListTitleBehavior(new ChannelDrawerPartyTabView$adapterPartyListTitleMargin$1(this, r1)));
    }

    private final void Bc(Function1<? super String, Unit> r5) {
        if (this.a.l() == false) goto L11;
        ChannelDetailInfo r0 = this.a.g().x().a1();
        if (r0 == null) goto L9;
        ChannelInfo r1 = r0.baseInfo;
        if (r1 == null) goto L9;
        String r2 = r1.pid;
    L10:
        r5.invoke(r2);
        return;
    L9:
        r2 = null;
        goto L10
    L11:
        n r3 = (n) ServiceManagerProxy.getService(n.class);
        ChannelDetailInfo r4 = this.a.g().x().a1();
        if (r4 == null) goto L16;
        ChannelInfo r6 = r4.baseInfo;
        if (r6 == null) goto L16;
        long r7 = r6.ownerUid;
    L17:
        r3.Kj(r7, new a(this, r5));
        return;
    L16:
        r7 = 0;
        goto L17
    }

    private final void Cc() {
        this.d = new DrawerChannelInfoLayer(this.m, this.a, this.b, new ChannelDrawerPartyTabView$inflateChannelInfoLayer$1(this), null, 0, 48, null);
        YYPlaceHolderView r0 = getMChannelInfoPlaceHolder();
        DrawerChannelInfoLayer r1 = this.d;
        Intrinsics.e(r1);
        r0.c(r1);
    }

    private final void Ec() {
        this.c = new DrawerChannelOnlineUserLayer(this.a, this.b, null, 0, 12, null);
        YYPlaceHolderView r0 = getMTopPlaceHolder();
        DrawerChannelOnlineUserLayer r1 = this.c;
        Intrinsics.e(r1);
        r0.c(r1);
    }

    private final void Fc() {
        if (com.yy.base.env.a.e() == false) goto L5;
        return;
    L5:
        View r0 = ((GameLobbyPresenter) this.a.k().getPresenter(GameLobbyPresenter.class)).Mf();
        getMChannelGameHolder().c(r0);
    }

    private final void Ic() {
        String r0 = this.m;
        if (this.a.l() == false) goto L5;
        PartySource r1 = PartySource.CHANNEL;
    L6:
        com.yy.hiyo.im.session.base.view.a r2 = ((com.yy.hiyo.im.session.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.a.class)).qi(this.a, r0, r1, true);
        if (getMChannelPartyListHolder().getParent() == null) goto L10;
        ViewStub r3 = getMChannelPartyListHolder();
        Intrinsics.checkNotNullExpressionValue(r3, "mChannelPartyListHolder");
        r2.a(r3);
    L10:
        if (this.a.l() == false) goto L12;
        Ac();
    L12:
        r2.onShow();
        this.k = r2;
        return;
    L5:
        r1 = PartySource.VOICE_ROOM;
        goto L6
    }

    private final void Sc() {
        if (this.a.l() == false) goto L5;
        d.a.h(this.a.h());
        return;
    L5:
        d.a.l(this.a.h(), this.n, this.m);
    }

    private final void Tc() {
        com.yy.hiyo.im.session.base.view.a r0 = this.k;
        if (r0 == null) goto L8;
        final View r1 = r0.b();
        if (r1 == null) goto L9;
        com.yy.hiyo.highlight.a.C1941a r2 = com.yy.hiyo.highlight.a.b;
        Context r3 = getContext();
        Intrinsics.f(r3, "null cannot be cast to non-null type android.app.Activity");
        com.yy.hiyo.highlight.a.C1941a.c(r2, (Activity) r3, false, 2, null).d(new ChannelDrawerPartyTabView$showPartyListGuide$1$1(r1, this)).c(Color.parseColor("#80000000")).f(ChannelDrawerPartyTabView$showPartyListGuide$1$2.INSTANCE).b(true).h();
        return;
    L9:
        return;
    }

    public static final /* synthetic */ ActModuleView gc(ChannelDrawerPartyTabView r0) {
        return r0.getActModuleView();
    }

    private final ActModuleView getActModuleView() {
        Object r0 = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-actModuleView>(...)");
        return (ActModuleView) r0;
    }

    private final YYPlaceHolderView getMChannelGameHolder() {
        return (YYPlaceHolderView) this.h.getValue();
    }

    private final YYPlaceHolderView getMChannelInfoPlaceHolder() {
        return (YYPlaceHolderView) this.g.getValue();
    }

    private final ViewStub getMChannelPartyListHolder() {
        return (ViewStub) this.i.getValue();
    }

    private final View getMListContentLayout() {
        return (View) this.j.getValue();
    }

    private final YYPlaceHolderView getMTopPlaceHolder() {
        return (YYPlaceHolderView) this.f.getValue();
    }

    public static final /* synthetic */ String hc(ChannelDrawerPartyTabView r0) {
        return r0.m;
    }

    public static final /* synthetic */ View jc(ChannelDrawerPartyTabView r0) {
        return r0.getMListContentLayout();
    }

    public static final /* synthetic */ void lc(ChannelDrawerPartyTabView r0) {
        r0.Cc();
    }

    public static final /* synthetic */ void mc(ChannelDrawerPartyTabView r0) {
        r0.Ec();
    }

    public static final /* synthetic */ void pc(ChannelDrawerPartyTabView r0) {
        r0.Fc();
    }

    public static final /* synthetic */ void qc(ChannelDrawerPartyTabView r0) {
        r0.Ic();
    }

    public static final /* synthetic */ void uc(ChannelDrawerPartyTabView r0, String r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void wc(ChannelDrawerPartyTabView r0, boolean r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void xc(ChannelDrawerPartyTabView r0) {
        r0.Tc();
    }

    public final void Jc() {
        DrawerChannelOnlineUserLayer r0 = this.c;
        if (r0 == null) goto L5;
        r0.Ac();
    L5:
        DrawerChannelInfoLayer r1 = this.d;
        if (r1 == null) goto L8;
        r1.Oc();
    L8:
        com.yy.hiyo.im.session.base.view.a r2 = this.k;
        if (r2 == null) goto L11;
        r2.onHide();
    L11:
        getActModuleView().onHide();
    }

    public final void Kc() {
    }

    public void Mc() {
        ChannelDrawerOuterLayerLayout.b.a.a(this);
        DrawerChannelInfoLayer r0 = this.d;
        if (r0 == null) goto L5;
        r0.Mc();
    L5:
        com.yy.hiyo.im.session.base.view.a r1 = this.k;
        if (r1 == null) goto L9;
        r1.onShow();
    L9:
        if (this.m.length() <= 0) goto L11;
        boolean r2 = true;
    L12:
        if (r2 == false) goto L14;
        getActModuleView().lc(this.m);
    L14:
        Sc();
        return;
    L11:
        r2 = false;
        goto L12
    }

    public void Nc() {
        ChannelDrawerOuterLayerLayout.b.a.b(this);
        DrawerChannelInfoLayer r0 = this.d;
        if (r0 == null) goto L6;
        r0.Nc();
        return;
    }

    public final void Oc() {
        DrawerChannelOnlineUserLayer r0 = this.c;
        if (r0 == null) goto L5;
        r0.Bc();
    L5:
        DrawerChannelInfoLayer r1 = this.d;
        if (r1 == null) goto L8;
        r1.Sc();
    L8:
        com.yy.hiyo.im.session.base.view.a r2 = this.k;
        if (r2 == null) goto L12;
        r2.onShow();
    L12:
        if (this.m.length() <= 0) goto L14;
        boolean r3 = true;
    L15:
        if (r3 == false) goto L17;
        getActModuleView().lc(this.m);
    L17:
        Sc();
        return;
    L14:
        r3 = false;
        goto L15
    }

    @NotNull
    public final ChannelDrawerContext getDrawerContext() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setTargetFamilyBannerIds(@Nullable String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        DrawerChannelInfoLayer r0 = this.d;
        if (r0 == null) goto L8;
        r0.setTargetFamilyBannerIds(r2);
        return;
    }
}
