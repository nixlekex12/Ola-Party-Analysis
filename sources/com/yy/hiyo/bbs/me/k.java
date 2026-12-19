package com.yy.hiyo.bbs.me;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;
import android.util.Log;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import biz.UserInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.q1;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.bussiness.tag.square.s0;
import com.yy.hiyo.bbs.bussiness.tag.square.v3.SquareNearByAuthView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class k extends YYFrameLayout implements com.yy.framework.core.t {

    @NotNull
    private final MeSquareNearbyTopicTypeView a;

    @NotNull
    private final n b;

    @NotNull
    private final s0 c;

    @NotNull
    private final MeNewSquareNearbyTabInnerView d;

    @NotNull
    private final SquareNearByAuthView f;

    public static final class a implements com.yy.appbase.service.callback.v {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@NotNull String r1, long r2) {
            Intrinsics.checkNotNullParameter(r1, "reason");
            ToastUtils.q(com.yy.base.g.b, r1, 0);
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            if (k.mc(this.a) == false) goto L5;
            com.yy.weight.extensions.k.E(k.jc(this.a));
            this.a.refreshData(false);
            return;
        L5:
            k r3 = this.a;
            k.pc(r3, r3.getContext());
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            k.lc(this.a);
        }
    }

    public k(@NotNull Context r2, @NotNull MeSquareNearbyTopicTypeView r3, @NotNull n r4, @NotNull s0 r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "squareTabView");
        Intrinsics.checkNotNullParameter(r4, "repository");
        Intrinsics.checkNotNullParameter(r5, "guideRepository");
        super(r2);
        this.a = r3;
        this.b = r4;
        this.c = r5;
        MeNewSquareNearbyTabInnerView r0 = new MeNewSquareNearbyTabInnerView(r2, r3, r4, r5);
        this.d = r0;
        SquareNearByAuthView r6 = new SquareNearByAuthView(r2);
        this.f = r6;
        addView(r0, new FrameLayout.LayoutParams(-1, -1));
        addView(r6, new FrameLayout.LayoutParams(-1, -1));
        com.yy.weight.extensions.k.E(r6);
        r6.setAuthActionListener(new j(this));
        z.i().p(com.yy.appbase.notify.a.T0, this);
    }

    private final void Ac(Context r3) {
        Intent r0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        r0.addFlags(268435456);
        if (r3 == null) goto L6;
        r3.startActivity(r0);
        return;
    }

    public static /* synthetic */ void gc(k r0, int r1) {
        hc(r0, r1);
    }

    private static final void hc(k r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.xc(r2);
    }

    public static final /* synthetic */ SquareNearByAuthView jc(k r0) {
        return r0.f;
    }

    public static final /* synthetic */ void lc(k r0) {
        r0.uc();
    }

    public static final /* synthetic */ boolean mc(k r0) {
        return r0.wc();
    }

    public static final /* synthetic */ void pc(k r0, Context r1) {
        r0.Ac(r1);
    }

    private final void qc() {
        if (((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r0 = true;
    L6:
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        boolean r2 = com.yy.appbase.permission.helper.e.v((Activity) r1);
        boolean r3 = wc();
        if (r0 == false) goto L15;
        com.yy.weight.extensions.k.Y(this.f);
        SquareNearByAuthView r4 = this.f;
        if (r2 == false) goto L13;
        if (r3 == false) goto L12;
        int r5 = 2;
    L22:
        r4.W(r5);
    L24:
        this.f.bringToFront();
        return;
    L12:
        r5 = 4;
        goto L22
    L13:
        r5 = 3;
        goto L22
    L15:
        if (this.a.getPostListView().P0() == true) goto L17;
        com.yy.weight.extensions.k.E(this.f);
        return;
    L17:
        SquareNearByAuthView r6 = this.f;
        if (r2 == false) goto L23;
        if (r3 == false) goto L21;
        com.yy.weight.extensions.k.E(r6);
        this.d.getSquareTabView().getPostListView().v1();
        return;
    L21:
        com.yy.weight.extensions.k.Y(r6);
        r4 = this.f;
        r5 = 5;
        goto L22
    L23:
        com.yy.weight.extensions.k.Y(r6);
        this.f.W(1);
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
        com.yy.weight.extensions.k.E(this.f);
        refreshData(false);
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

    public final void Bc(boolean r3) {
        this.d.getSquareTabView().scrollTopRefresh(null, r3);
    }

    @NotNull
    public final MeSquareNearbyTopicTypeView getSquareTabView() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r1) {
        qc();
    }

    public final void onPageHide() {
        this.d.onPageHide();
    }

    public final void onPageShow() {
        qc();
        this.d.onPageShow();
        z.i().l(y.a(com.yy.appbase.notify.a.U0));
    }

    public final void refreshData(boolean r2) {
        this.d.getSquareTabView().refreshData(r2);
    }
}
