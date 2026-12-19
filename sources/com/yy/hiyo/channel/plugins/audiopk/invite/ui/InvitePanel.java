package com.yy.hiyo.channel.plugins.audiopk.invite.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.dd;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.databinding.r;
import com.yy.hiyo.channel.base.databinding.v;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.PkHeadItem;
import com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.PkUserItem;
import com.yy.hiyo.channel.plugins.audiopk.pk.AudioPkReportTrack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.MatchInviteSwitch;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class InvitePanel extends com.yy.framework.core.ui.l {

    @NotNull
    private final m a;

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.databinding.f b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final View f;

    @NotNull
    private final kotlin.j g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final List<Integer> i;

    @NotNull
    private final com.yy.hiyo.channel.pk.f j;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.invite.data.g k;

    @Nullable
    private com.yy.hiyo.channel.plugins.audiopk.invite.data.f l;

    @NotNull
    private List<com.yy.hiyo.channel.plugins.audiopk.invite.data.d> m;
    private boolean n;
    private boolean o;

    public InvitePanel(@NotNull Context r4, @NotNull m r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "panelListener");
        super(r4);
        this.a = r5;
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.plugins.audiopk.databinding.f r7 = com.yy.hiyo.channel.plugins.audiopk.databinding.f.c(r1);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(LayoutAud…itePanelBinding::inflate)");
        this.b = r7;
        this.c = kotlin.k.b(new InvitePanel$invitePanelBinding$2(this));
        this.d = kotlin.k.b(new InvitePanel$timerPickerBinding$2(this));
        View r8 = r7.b();
        Intrinsics.checkNotNullExpressionValue(r8, "binding.root");
        this.f = r8;
        this.g = kotlin.k.b(InvitePanel$mConfigAdapter$2.INSTANCE);
        this.h = kotlin.k.b(InvitePanel$mUsersAdapter$2.INSTANCE);
        ArrayList r0 = new ArrayList();
        this.i = r0;
        this.j = new com.yy.hiyo.channel.pk.f(r4, r0);
        this.m = new ArrayList();
        setContent(r8);
        dd r9 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r9 == null) goto L10;
        this.o = r9.d();
    L10:
        ViewGroup.LayoutParams r10 = r8.getLayoutParams();
        Intrinsics.f(r10, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r11 = (RelativeLayout.LayoutParams) r10;
        r11.width = -1;
        if (this.o == false) goto L13;
        float r2 = 342.0f;
    L14:
        r11.height = w0.d(r2);
        r11.addRule(12);
        r8.setLayoutParams(r11);
        setShowAnim(createBottomShowAnimation());
        setHideAnim(createBottomHideAnimation());
        initView();
        return;
    L13:
        r2 = 267.0f;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r12 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r7 = com.yy.hiyo.channel.plugins.audiopk.databinding.f.c(r12);
        goto L7
    }

    public static /* synthetic */ void U(InvitePanel r0, com.scwang.smartrefresh.layout.api.i r1) {
        m0(r0, r1);
    }

    public static /* synthetic */ void V(InvitePanel r0, View r1) {
        n0(r0, r1);
    }

    public static /* synthetic */ void W(InvitePanel r0, View r1) {
        j0(r0, r1);
    }

    public static /* synthetic */ void X(InvitePanel r0, View r1) {
        o0(r0, r1);
    }

    public static /* synthetic */ void Y(InvitePanel r0, View r1) {
        i0(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.audiopk.databinding.f Z(InvitePanel r0) {
        return r0.b;
    }

    public static final /* synthetic */ r b0(InvitePanel r0) {
        return r0.getInvitePanelBinding();
    }

    private final void c0() {
        if (this.k != null) goto L6;
        return;
    L6:
        if (this.a.bb() == null) goto L8;
        com.yy.hiyo.channel.plugins.audiopk.invite.data.g r0 = this.k;
        Intrinsics.e(r0);
        MatchInviteSwitch r1 = this.a.bb();
        Intrinsics.e(r1);
        r0.l(r1);
    L8:
        ArrayList r2 = new ArrayList();
        com.yy.hiyo.channel.plugins.audiopk.invite.data.g r3 = this.k;
        Intrinsics.e(r3);
        r2.add(r3);
        getMConfigAdapter().y(r2);
        getMConfigAdapter().notifyDataSetChanged();
        com.yy.hiyo.channel.plugins.audiopk.invite.data.g r4 = this.k;
        Intrinsics.e(r4);
        MatchInviteSwitch r5 = r4.d();
        if (r5 == null) goto L11;
        Boolean r6 = r5.show;
    L13:
        if (com.yy.appbase.extension.a.a(r6) == false) goto L16;
        r0();
        return;
    L16:
        return;
    L11:
        r6 = null;
        goto L13
    }

    private final void d0() {
        com.yy.hiyo.channel.plugins.audiopk.invite.data.f r0 = this.l;
        if (r0 != null) goto L5;
        return;
    L5:
        Intrinsics.e(r0);
        if (r0.b().isEmpty() == false) goto L11;
        if (this.m.isEmpty() == false) goto L21;
        this.m.add(new com.yy.hiyo.channel.plugins.audiopk.invite.data.b());
    L21:
        getMUsersAdapter().y(this.m);
        getMUsersAdapter().notifyDataSetChanged();
        return;
    L11:
        if ((!this.m.isEmpty()) == true) goto L13;
    L15:
        com.yy.hiyo.channel.plugins.audiopk.invite.data.f r1 = this.l;
        Intrinsics.e(r1);
        Iterator<T> r2 = r1.b().iterator();
    L17:
        if (r2.hasNext() == false) goto L21;
        com.yy.hiyo.channel.plugins.audiopk.invite.data.k r3 = (com.yy.hiyo.channel.plugins.audiopk.invite.data.k) r2.next();
        if (p0(this.m, r3) == true) goto L17;
        this.m.add(r3);
        goto L17
    L13:
        if ((this.m.get(0) instanceof com.yy.hiyo.channel.plugins.audiopk.invite.data.b) == false) goto L15;
        this.m.clear();
        goto L15
    }

    private final void f0() {
        this.a.t8();
    }

    private final void g0() {
        YYRecyclerView r0 = this.b.b;
        r0.setLayoutManager(new LinearLayoutManager(r0.getContext(), 1, false));
        getMConfigAdapter().w(com.yy.hiyo.channel.plugins.audiopk.invite.data.g.class, PkHeadItem.j.a(this.a, this.o));
        this.b.b.setAdapter(getMConfigAdapter());
    }

    private final r getInvitePanelBinding() {
        return (r) this.c.getValue();
    }

    private final me.drakeet.multitype.f getMConfigAdapter() {
        return (me.drakeet.multitype.f) this.g.getValue();
    }

    private final me.drakeet.multitype.f getMUsersAdapter() {
        return (me.drakeet.multitype.f) this.h.getValue();
    }

    private final v getTimerPickerBinding() {
        return (v) this.d.getValue();
    }

    private final void h() {
        this.a.z4(new InvitePanel$onLoadMore$1(this));
    }

    private final void h0() {
        getTimerPickerBinding().c.setOnClickListener(new g(this));
        getTimerPickerBinding().d.setOnClickListener(new h(this));
        getTimerPickerBinding().b.setAdapter(this.j);
        getTimerPickerBinding().b.setClickable(false);
    }

    private static final void i0(InvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setTimePickerVisible(false);
    }

    private final void initView() {
        getInvitePanelBinding().j.setText(R.string.audio_pk_panel_select_room);
        getInvitePanelBinding().i.setImageResource(R.drawable.icon_pk_search);
        ViewGroup.LayoutParams r0 = getTimerPickerBinding().b.getLayoutParams();
        if ((r0 instanceof FrameLayout.LayoutParams) == false) goto L5;
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r0;
    L6:
        if (r1 == null) goto L8;
        r1.topMargin = CommonExtensionsKt.d(10).intValue();
        getTimerPickerBinding().b.setLayoutParams(r1);
    L8:
        g0();
        k0();
        h0();
        this.b.c.showLoading();
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void j0(InvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setTimePickerVisible(false);
        r0.q0();
    }

    private final void k0() {
        getInvitePanelBinding().b.setLayoutManager(new LinearLayoutManager(getInvitePanelBinding().b.getContext(), 1, false));
        getMUsersAdapter().w(com.yy.hiyo.channel.plugins.audiopk.invite.data.k.class, PkUserItem.d.a(this.a));
        getMUsersAdapter().w(com.yy.hiyo.channel.plugins.audiopk.invite.data.b.class, com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.a.b.a());
        getInvitePanelBinding().b.setAdapter(getMUsersAdapter());
        getInvitePanelBinding().c.R(new i(this));
        getInvitePanelBinding().g.setOnClickListener(new j(this));
        getInvitePanelBinding().i.setOnClickListener(new k(this));
    }

    private static final void m0(InvitePanel r1, com.scwang.smartrefresh.layout.api.i r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        if (com.yy.base.utils.network.g.N(r1.getContext()) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        r1.getInvitePanelBinding().c.r();
        return;
    L6:
        r1.h();
    }

    private static final void n0(InvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.setUserListVisible(false);
    }

    private static final void o0(InvitePanel r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f0();
    }

    private final boolean p0(List<com.yy.hiyo.channel.plugins.audiopk.invite.data.d> r6, com.yy.hiyo.channel.plugins.audiopk.invite.data.d r7) {
        if (r6 == null) goto L14;
        Iterator<T> r8 = r6.iterator();
    L5:
        if (r8.hasNext() == false) goto L24;
        com.yy.hiyo.channel.plugins.audiopk.invite.data.d r0 = (com.yy.hiyo.channel.plugins.audiopk.invite.data.d) r8.next();
        if ((r0 instanceof com.yy.hiyo.channel.plugins.audiopk.invite.data.k) == false) goto L5;
        if ((r7 instanceof com.yy.hiyo.channel.plugins.audiopk.invite.data.k) == false) goto L5;
        if (((com.yy.hiyo.channel.plugins.audiopk.invite.data.k) r0).d() != ((com.yy.hiyo.channel.plugins.audiopk.invite.data.k) r7).d()) goto L5;
        return true;
    L24:
        return false;
    L14:
        return false;
    }

    private final void q0() {
        int r0 = getTimerPickerBinding().b.b(this.i.size());
        if (this.i.size() <= r0) goto L6;
        long r5 = this.i.get(r0).intValue();
        this.a.A0(r5);
        AudioPkReportTrack.a.m(this.a.B0(), com.yy.appbase.account.b.n(), r5);
        return;
    }

    private final void r0() {
        if (this.n == false) goto L5;
        return;
    L5:
        this.n = true;
        ViewGroup.LayoutParams r0 = this.f.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0;
        r1.width = -1;
        if (this.o == false) goto L8;
        float r2 = 416.0f;
    L9:
        r1.height = w0.d(r2);
        r1.addRule(12);
        this.f.setLayoutParams(r1);
        return;
    L8:
        r2 = 348.0f;
        goto L9
    }

    private final void setTimePickerVisible(boolean r3) {
        if (r3 == false) goto L5;
        getTimerPickerBinding().b.setVisibility(0);
        getTimerPickerBinding().c.setVisibility(0);
        getTimerPickerBinding().d.setVisibility(0);
        getTimerPickerBinding().f.setVisibility(0);
        this.b.b.setVisibility(8);
        return;
    L5:
        getTimerPickerBinding().b.setVisibility(8);
        getTimerPickerBinding().c.setVisibility(8);
        getTimerPickerBinding().d.setVisibility(8);
        getTimerPickerBinding().f.setVisibility(8);
        this.b.b.setVisibility(0);
    }

    private final void t0() {
        this.i.clear();
        dd r0 = (dd) UnifyConfig.INSTANCE.getConfigData(BssCode.VIDEO_PK_CONFIG);
        if (r0 == null) goto L5;
        this.i.addAll(r0.b());
    L5:
        this.j.notifyDataSetChanged();
        if (this.i.size() <= 1) goto L9;
        getTimerPickerBinding().b.e(1L, this.i.size());
        return;
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void h1() {
        setTimePickerVisible(true);
        t0();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHidden() {
        super.onHidden();
        this.a.m();
    }

    public final void setInviteConfig(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.g r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        this.k = r2;
        this.b.c.hideAllStatus();
        c0();
    }

    public final void setInviteList(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.f r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.l = r2;
        d0();
        getInvitePanelBinding().c.Q(!r2.c());
    }

    public final void setUserListVisible(boolean r3) {
        if (r3 == false) goto L5;
        this.b.b.setVisibility(8);
        getInvitePanelBinding().c.setVisibility(0);
        getInvitePanelBinding().b.setVisibility(0);
        getInvitePanelBinding().j.setVisibility(0);
        getInvitePanelBinding().g.setVisibility(0);
        getInvitePanelBinding().i.setVisibility(0);
        getInvitePanelBinding().h.setVisibility(0);
        return;
    L5:
        this.b.b.setVisibility(0);
        getInvitePanelBinding().c.setVisibility(8);
        getInvitePanelBinding().b.setVisibility(8);
        getInvitePanelBinding().j.setVisibility(8);
        getInvitePanelBinding().g.setVisibility(8);
        getInvitePanelBinding().i.setVisibility(8);
        getInvitePanelBinding().h.setVisibility(8);
    }

    public final void u0() {
        this.b.c.showError();
    }

    public final void v0() {
        this.b.c.showLoading();
    }
}
