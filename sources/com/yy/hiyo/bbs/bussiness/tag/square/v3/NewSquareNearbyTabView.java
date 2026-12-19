package com.yy.hiyo.bbs.bussiness.tag.square.v3;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.m;
import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.q1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.n;
import com.yy.hiyo.bbs.bussiness.tag.square.c1;
import com.yy.hiyo.bbs.bussiness.tag.square.s0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class NewSquareNearbyTabView extends YYFrameLayout implements n, m, t {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;

    @NotNull
    private final SquareNearbyTopicTypeView b;

    @NotNull
    private final c1 c;

    @NotNull
    private final s0 d;

    @NotNull
    private final NewSquareNearbyTabInnerView f;

    @NotNull
    private final SquareNearByAuthView g;

    public static final class a implements v {
        final /* synthetic */ NewSquareNearbyTabView a;

        a(NewSquareNearbyTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@NotNull String r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "reason");
            ToastUtils.q(com.yy.base.g.b, r1, 0);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            if (NewSquareNearbyTabView.mc(this.a) == false) goto L5;
            com.yy.weight.extensions.k.E(NewSquareNearbyTabView.jc(this.a));
            com.yy.appbase.recommend.base.a.C0758a.e(this.a, false, 1, null);
            return;
        L5:
            NewSquareNearbyTabView r5 = this.a;
            NewSquareNearbyTabView.pc(r5, r5.getContext());
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ NewSquareNearbyTabView a;

        b(NewSquareNearbyTabView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            NewSquareNearbyTabView.lc(this.a);
        }
    }

    public NewSquareNearbyTabView(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull SquareNearbyTopicTypeView r3, @NotNull c1 r4, @NotNull s0 r5) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "squareTabView");
        Intrinsics.checkNotNullParameter(r4, "repository");
        Intrinsics.checkNotNullParameter(r5, "guideRepository");
        super(r2.getContext());
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        NewSquareNearbyTabInnerView r0 = new NewSquareNearbyTabInnerView(r2, r3, r4, r5);
        this.f = r0;
        SquareNearByAuthView r6 = new SquareNearByAuthView(r2.getContext());
        this.g = r6;
        addView(r0, new FrameLayout.LayoutParams(-1, -1));
        addView(r6, new FrameLayout.LayoutParams(-1, -1));
        com.yy.weight.extensions.k.E(r6);
        r6.setAuthActionListener(new g(this));
        z.i().p(com.yy.appbase.notify.a.T0, this);
    }

    private final void Ac(Context r3) {
        Intent r0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        r0.addFlags(268435456);
        if (r3 == null) goto L6;
        r3.startActivity(r0);
        return;
    }

    public static /* synthetic */ void gc(NewSquareNearbyTabView r0, int r1) {
        hc(r0, r1);
    }

    private static final void hc(NewSquareNearbyTabView r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.xc(r2);
    }

    public static final /* synthetic */ SquareNearByAuthView jc(NewSquareNearbyTabView r0) {
        return r0.g;
    }

    public static final /* synthetic */ void lc(NewSquareNearbyTabView r0) {
        r0.uc();
    }

    public static final /* synthetic */ boolean mc(NewSquareNearbyTabView r0) {
        return r0.wc();
    }

    public static final /* synthetic */ void pc(NewSquareNearbyTabView r0, Context r1) {
        r0.Ac(r1);
    }

    private final void qc() {
        if (((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r0 = true;
    L6:
        Context r1 = this.a.getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        boolean r2 = com.yy.appbase.permission.helper.e.v((Activity) r1);
        boolean r3 = wc();
        if (r0 == false) goto L15;
        com.yy.weight.extensions.k.Y(this.g);
        SquareNearByAuthView r4 = this.g;
        if (r2 == false) goto L13;
        if (r3 == false) goto L12;
        int r5 = 2;
    L22:
        r4.W(r5);
    L24:
        this.g.bringToFront();
        return;
    L12:
        r5 = 4;
        goto L22
    L13:
        r5 = 3;
        goto L22
    L15:
        if (this.b.getPostListView().P0() == true) goto L17;
        com.yy.weight.extensions.k.E(this.g);
        return;
    L17:
        SquareNearByAuthView r6 = this.g;
        if (r2 == false) goto L23;
        if (r3 == false) goto L21;
        com.yy.weight.extensions.k.E(r6);
        this.f.getSquareTabView().getPostListView().v1();
        return;
    L21:
        com.yy.weight.extensions.k.Y(r6);
        r4 = this.g;
        r5 = 5;
        goto L22
    L23:
        com.yy.weight.extensions.k.Y(r6);
        this.g.W(1);
        goto L24
    L5:
        r0 = false;
        goto L6
    }

    private final void uc() {
        if (((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        ((g0) ServiceManagerProxy.getService(g0.class)).ar(new UserInfo.Builder().hide_location(1L).build(), new UserInfo.Builder().hide_location(0L).build(), new a(this));
        return;
    L9:
        if (wc() == false) goto L11;
        com.yy.weight.extensions.k.E(this.g);
        com.yy.appbase.recommend.base.a.C0758a.e(this, false, 1, null);
        return;
    L11:
        Ac(getContext());
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final boolean wc() {
        LocationManager r0 = q1.j(com.yy.base.g.b);
        if (r0 != null) goto L14;
        return false;
    L14:
    L11:
        th = move-exception;
        com.yy.base.logger.m.d("NewSquareNearbyTabView", Log.getStackTraceString(th), new Object[0]);
        return false;
    L6:
        if (r0.isProviderEnabled("gps") == true) goto L9;
        if (r0.isProviderEnabled("network") == true) goto L9;
        return false;
    L9:
        return true;
    }

    private final void xc(int r3) {
        Context r4 = getContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (com.yy.appbase.permission.helper.e.v((FragmentActivity) r4) == false) goto L5;
        uc();
        return;
    L5:
        Context r5 = getContext();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.H((Activity) r5, new b(this), true);
    }

    @Override // com.yy.hiyo.bbs.base.n
    @Nullable
    public a1 getCurrTopic() {
        return this.f.getCurrTopic();
    }

    @Override // com.yy.appbase.recommend.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void loadMore(int r2) {
        this.f.loadMore(r2);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r1) {
        qc();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onAttach(boolean r2) {
        this.f.onAttach(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onDetach() {
        this.f.onDetach();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageHide() {
        this.f.onPageHide();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShow() {
        qc();
        this.f.onPageShow();
        z.i().l(y.a(com.yy.appbase.notify.a.U0));
    }

    @Override // com.yy.appbase.recommend.base.a
    public void onPageShown() {
        n.a.c(this);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void publishPost(@Nullable Object r1) {
        n.a.d(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshData(boolean r2) {
        this.f.refreshData(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void refreshTabPage() {
        this.f.refreshTabPage();
    }

    @Override // com.yy.appbase.recommend.base.a
    public void scrollTopRefresh(@Nullable kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r2, boolean r3) {
        this.f.scrollTopRefresh(r2, r3);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r1) {
        n.a.f(this, r1);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setSource(int r1) {
        n.a.g(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.n
    public void setSquareToTargetTopicTab(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "topicId");
        this.f.setSquareToTargetTopicTab(r2);
    }

    @Override // com.yy.appbase.recommend.base.a
    public void setUpdateText(@Nullable String r1) {
        n.a.h(this, r1);
    }
}
