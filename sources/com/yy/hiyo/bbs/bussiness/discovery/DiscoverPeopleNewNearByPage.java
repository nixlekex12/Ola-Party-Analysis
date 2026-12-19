package com.yy.hiyo.bbs.bussiness.discovery;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import biz.UserInfo;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.appbase.common.event.CommonEventHandlerProvider;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.hb;
import com.yy.appbase.unifyconfig.config.ib;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.bussiness.tag.vh.o1;
import com.yy.hiyo.bbs.bussiness.tag.vh.o2;
import com.yy.hiyo.bbs.bussiness.tag.vh.p1;
import com.yy.hiyo.bbs.databinding.r0;
import com.yy.hiyo.bbs.f1;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverPeopleNewNearByPage extends com.yy.architecture.a implements com.yy.hiyo.bbs.base.m, j, com.yy.appbase.common.helper.c, com.yy.appbase.common.event.d {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;
    private final int b;

    @NotNull
    private final i c;

    @NotNull
    private List<Object> d;

    @NotNull
    private final me.drakeet.multitype.f f;
    private long g;

    @NotNull
    private final com.yy.appbase.common.helper.f h;

    @NotNull
    private String i;
    private int j;

    @NotNull
    private final r0 k;

    @Nullable
    private com.yy.appbase.common.event.b l;

    @Nullable
    private com.yy.appbase.recommend.base.b m;
    private long n;
    private long o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;
    private boolean r;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ DiscoverPeopleNewNearByPage a;

        a(DiscoverPeopleNewNearByPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("DiscoverPeopleNewNearByPage", "doRefreshWhenAccountChange error " + r3 + ", code: " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            DiscoverPeopleNewNearByPage.wc(this.a).refreshData();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.v {
        final /* synthetic */ DiscoverPeopleNewNearByPage a;

        b(DiscoverPeopleNewNearByPage r1) {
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
            if (DiscoverPeopleNewNearByPage.Bc(this.a) == false) goto L8;
            DiscoverNearByAuthView r3 = DiscoverPeopleNewNearByPage.qc(this.a).b;
            if (r3 == null) goto L7;
            com.yy.weight.extensions.k.E(r3);
        L7:
            this.a.refreshData();
            return;
        L8:
            DiscoverPeopleNewNearByPage r4 = this.a;
            DiscoverPeopleNewNearByPage.Cc(r4, r4.getContext());
        }
    }

    public static final class c implements o2.c {
        final /* synthetic */ DiscoverPeopleNewNearByPage a;

        c(DiscoverPeopleNewNearByPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.vh.o2.c
        public void onChanged() {
            DiscoverPeopleNewNearByPage.uc(this.a).notifyDataSetChanged();
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ DiscoverPeopleNewNearByPage a;

        d(DiscoverPeopleNewNearByPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            DiscoverPeopleNewNearByPage.Ac(this.a);
        }
    }

    public static final class e implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ DiscoverPeopleNewNearByPage b;

        e(com.yy.framework.core.ui.dialog.frame.h r1, DiscoverPeopleNewNearByPage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
            com.yy.framework.core.v.r().a(com.yy.appbase.a.E);
            d1.u("has_show_ip_location_dialog_" + com.yy.appbase.account.b.n(), true);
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
            d1.u("has_show_ip_location_dialog_" + com.yy.appbase.account.b.n(), true);
            this.a.a();
            ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Lk(null);
            this.b.refreshData();
        }
    }

    public DiscoverPeopleNewNearByPage(@NotNull com.yy.hiyo.mvp.base.h r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "mvpContext");
        super(r5.getContext());
        this.a = r5;
        this.b = r6;
        this.c = (i) r5.getPresenter(DiscoverPeopleNewNearByPresenter.class);
        ArrayList r7 = new ArrayList();
        this.d = r7;
        this.f = new me.drakeet.multitype.f(r7);
        this.h = new com.yy.appbase.common.helper.f(0, 1, null);
        this.i = "";
        this.j = -1;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        r0 r10 = r0.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(\n        …inding::inflate\n        )");
        this.k = r10;
        this.p = kotlin.k.b(new DiscoverPeopleNewNearByPage$thisEventHandlerProvider$2(this));
        this.q = kotlin.k.a(LazyThreadSafetyMode.NONE, new DiscoverPeopleNewNearByPage$scrollHelper$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = r0.b(r11, this);
        goto L7
    }

    public static final /* synthetic */ void Ac(DiscoverPeopleNewNearByPage r0) {
        r0.Jc();
    }

    public static final /* synthetic */ boolean Bc(DiscoverPeopleNewNearByPage r0) {
        return r0.Sc();
    }

    public static final /* synthetic */ void Cc(DiscoverPeopleNewNearByPage r0, Context r1) {
        r0.Vc(r1);
    }

    private final void Ec() {
        Context r0 = this.a.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        boolean r1 = com.yy.appbase.permission.helper.e.v((Activity) r0);
        if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r2 = true;
    L6:
        boolean r3 = Sc();
        if (r1 == false) goto L39;
        if (r2 == false) goto L21;
        DiscoverNearByAuthView r4 = this.k.b;
        if (r4 == null) goto L12;
        com.yy.weight.extensions.k.Y(r4);
    L12:
        DiscoverNearByAuthView r5 = this.k.b;
        if (r5 == null) goto L18;
        if (r3 == false) goto L16;
        int r6 = 2;
    L17:
        r5.W(r6);
        goto L18
    L16:
        r6 = 4;
    L18:
        DiscoverNearByAuthView r7 = this.k.b;
        if (r7 == null) goto L64;
    L48:
        r7.bringToFront();
        return;
    L64:
        return;
    L21:
        if (r3 == false) goto L26;
        DiscoverNearByAuthView r8 = this.k.b;
        if (r8 == null) goto L65;
    L62:
        com.yy.weight.extensions.k.E(r8);
        return;
    L65:
        return;
    L26:
        if (this.d.isEmpty() == false) goto L36;
        DiscoverNearByAuthView r9 = this.k.b;
        if (r9 == null) goto L30;
        com.yy.weight.extensions.k.Y(r9);
    L30:
        DiscoverNearByAuthView r10 = this.k.b;
        if (r10 == null) goto L33;
        r10.W(5);
    L33:
        r7 = this.k.b;
        if (r7 != null) goto L48;
        return;
    L36:
        r8 = this.k.b;
        if (r8 != null) goto L62;
        return;
    L39:
        if (r2 == false) goto L50;
        DiscoverNearByAuthView r11 = this.k.b;
        if (r11 == null) goto L43;
        com.yy.weight.extensions.k.Y(r11);
    L43:
        DiscoverNearByAuthView r12 = this.k.b;
        if (r12 == null) goto L46;
        r12.W(3);
    L46:
        r7 = this.k.b;
        if (r7 != null) goto L48;
        return;
    L50:
        if (this.d.isEmpty() == false) goto L60;
        DiscoverNearByAuthView r13 = this.k.b;
        if (r13 == null) goto L54;
        com.yy.weight.extensions.k.Y(r13);
    L54:
        DiscoverNearByAuthView r14 = this.k.b;
        if (r14 == null) goto L57;
        r14.W(1);
    L57:
        r7 = this.k.b;
        if (r7 != null) goto L48;
        return;
    L60:
        r8 = this.k.b;
        if (r8 != null) goto L62;
        return;
    L5:
        r2 = false;
        goto L6
    }

    private final void Fc() {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).TM(com.yy.appbase.account.b.n(), 0, new a(this));
    }

    private final void Ic() {
        Iterator r0 = kotlin.collections.r.T(this.d, com.yy.hiyo.bbs.base.bean.c.class).iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L21;
        Object r2 = r0.next();
        int r3 = r1 + 1;
        if (r1 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        com.yy.hiyo.bbs.base.bean.c r4 = (com.yy.hiyo.bbs.base.bean.c) r2;
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.f) == false) goto L12;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.f) r4).n(r1);
    L20:
        r1 = r3;
        goto L4
    L12:
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.j) == false) goto L15;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.j) r4).p(r1);
        goto L20
    L15:
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.o) == false) goto L18;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.o) r4).n(r1);
        goto L20
    L18:
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.a) == false) goto L20;
        ((com.yy.hiyo.bbs.bussiness.discovery.bean.a) r4).n(r1);
        goto L20
    }

    private final void Jc() {
        if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).ar(new UserInfo.Builder().hide_location(1L).build(), new UserInfo.Builder().hide_location(0L).build(), new b(this));
        return;
    L9:
        if (Sc() == false) goto L14;
        DiscoverNearByAuthView r0 = this.k.b;
        if (r0 == null) goto L13;
        com.yy.weight.extensions.k.E(r0);
    L13:
        refreshData();
        return;
    L14:
        Vc(getContext());
        return;
    L5:
        r1 = false;
        goto L6
    }

    private static final void Kc(DiscoverPeopleNewNearByPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.c.ld();
        long r0 = System.currentTimeMillis();
        r2.o = r0;
        com.yy.hiyo.bbs.base.a.a.g(23, r0);
    }

    private static final void Mc(DiscoverPeopleNewNearByPage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.c.refreshData();
        r2.c.yc();
        long r0 = System.currentTimeMillis();
        r2.n = r0;
        com.yy.hiyo.bbs.base.a.a.i(23, r0);
    }

    private static final void Nc(DiscoverPeopleNewNearByPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.refreshData();
        r0.showLoading();
    }

    private static final void Oc(DiscoverPeopleNewNearByPage r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Uc(r2);
    }

    private final boolean Sc() {
        LocationManager r0 = q1.j(com.yy.base.g.b);
        if (r0 != null) goto L14;
        return false;
    L14:
    L11:
        th = move-exception;
        com.yy.base.logger.m.d("DiscoverPeopleNewNearByPage", Log.getStackTraceString(th), new Object[0]);
        return false;
    L6:
        if (r0.isProviderEnabled("gps") == true) goto L9;
        if (r0.isProviderEnabled("network") == true) goto L9;
        return false;
    L9:
        return true;
    }

    private static final void Tc(DiscoverPeopleNewNearByPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Fc();
    }

    private final void Uc(int r3) {
        Context r4 = getContext();
        Intrinsics.f(r4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (com.yy.appbase.permission.helper.e.v((FragmentActivity) r4) == false) goto L5;
        Jc();
        return;
    L5:
        Context r5 = getContext();
        Intrinsics.f(r5, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.H((Activity) r5, new d(this), true);
    }

    private final void Vc(Context r3) {
        Intent r0 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        r0.addFlags(268435456);
        if (r3 == null) goto L6;
        r3.startActivity(r0);
        return;
    }

    private static final void Yc() {
        d1.u("has_show_ip_location_dialog_" + com.yy.appbase.account.b.n(), true);
    }

    public static /* synthetic */ void gc() {
        Yc();
    }

    private final f0 getScrollHelper() {
        return (f0) this.q.getValue();
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.p.getValue();
    }

    public static /* synthetic */ void hc(DiscoverPeopleNewNearByPage r0, int r1) {
        Oc(r0, r1);
    }

    public static /* synthetic */ void jc(DiscoverPeopleNewNearByPage r0, View r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void lc(DiscoverPeopleNewNearByPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Kc(r0, r1);
    }

    public static /* synthetic */ void mc(DiscoverPeopleNewNearByPage r0) {
        Tc(r0);
    }

    public static /* synthetic */ void pc(DiscoverPeopleNewNearByPage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Mc(r0, r1);
    }

    public static final /* synthetic */ r0 qc(DiscoverPeopleNewNearByPage r0) {
        return r0.k;
    }

    private final void showIpLocationDialog() {
        UnifyConfig r0 = UnifyConfig.INSTANCE;
        com.yy.appbase.unifyconfig.config.a r1 = r0.getConfigData(BssCode.SHOW_IP_LOCATION_DIALOG_CONFIG);
        ib r3 = null;
        if ((r1 instanceof hb) == false) goto L5;
        hb r2 = (hb) r1;
    L6:
        boolean r4 = true;
        if (r2 != null) goto L9;
    L11:
        boolean r5 = false;
    L12:
        com.yy.base.logger.m.l("DiscoverPeopleNewNearByPage", "canShowIpLocationDialog: " + r5, new Object[0]);
        if (r5 == true) goto L16;
        return;
    L16:
        if (d1.g("has_show_ip_location_dialog_" + com.yy.appbase.account.b.n(), false) == false) goto L18;
        return;
    L18:
        com.yy.framework.core.ui.dialog.frame.h r6 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        com.yy.appbase.unifyconfig.config.a r7 = r0.getConfigData(BssCode.SHOW_IP_LOCATION_DIALOG_SETTING_CONFIG);
        if ((r7 instanceof ib) == false) goto L21;
        r3 = (ib) r7;
    L21:
        if (r3 != null) goto L23;
    L25:
        r4 = false;
    L26:
        com.yy.base.logger.m.l("DiscoverPeopleNewNearByPage", "canShowIpLocationSettingDialog: " + r4, new Object[0]);
        if (r4 == true) goto L29;
        com.yy.framework.core.ui.dialog.frame.f r8 = com.yy.appbase.ui.dialog.l.c().k(false).r(false).l(false).n(new x()).m(x0.k(R.string.btn_confirm)).p(x0.k(R.string.discover_ip_location_tips)).j();
    L30:
        r6.x(r8);
        return;
    L29:
        r8 = new com.yy.appbase.ui.dialog.f0.e().e(x0.k(R.string.discover_ip_location_tips)).c(false).g(false).h(x0.k(R.string.btn_add_shortcut_setting)).f(x0.k(R.string.btn_confirm)).d(new e(r6, this)).a();
        goto L30
    L23:
        if (r3.a() != true) goto L25;
    L9:
        if (r2.a() != true) goto L11;
        r5 = true;
        goto L12
    L5:
        r2 = null;
        goto L6
    }

    public static final /* synthetic */ me.drakeet.multitype.f uc(DiscoverPeopleNewNearByPage r0) {
        return r0.f;
    }

    public static final /* synthetic */ i wc(DiscoverPeopleNewNearByPage r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b xc(DiscoverPeopleNewNearByPage r0) {
        return r0.l;
    }

    @Override // com.yy.appbase.common.helper.c
    public void E3(int r14, @NotNull com.yy.appbase.common.helper.i r15) {
        Intrinsics.checkNotNullParameter(r15, "info");
        boolean r16 = false;
        if (r14 >= 0) goto L5;
    L7:
        if (r16 == true) goto L9;
        return;
    L9:
        Object r17 = this.d.get(r14);
        if ((r17 instanceof com.yy.hiyo.bbs.base.bean.c) == false) goto L13;
        com.yy.hiyo.bbs.base.bean.c r18 = (com.yy.hiyo.bbs.base.bean.c) r17;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.o(com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a, 29, r18.g(), r18.h().uid, r18.f(), this.b, r14, 0, 64, null);
        return;
    L13:
        return;
    L5:
        if (r14 > kotlin.collections.r.o(this.d)) goto L7;
        r16 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void Ja() {
        this.k.c.z(false);
        this.n = 0;
        this.o = 0;
        if (this.d.size() <= 0) goto L5;
        this.k.c.u(false);
    L6:
        com.yy.appbase.recommend.base.b r0 = this.m;
        if (r0 == null) goto L10;
        r0.b();
        return;
    L10:
        return;
    L5:
        this.k.c.u(false);
        showError();
        goto L6
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void T9(@NotNull List<? extends Object> r9, boolean r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r9, "peoples");
        Intrinsics.checkNotNullParameter(r11, "token");
        long r0 = this.n;
        if (r0 == 0) goto L5;
        com.yy.hiyo.bbs.base.a.a.j(23, r0, r11);
        this.n = 0;
    L5:
        PageSpeedMonitor.a.e("friend_people");
        this.i = r11;
        this.h.r();
        this.d.clear();
        this.d.addAll(r9);
        Ic();
        if (r10 == true) goto L11;
        if (r9.isEmpty() == true) goto L11;
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null));
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.c(0));
    L11:
        if (r9.isEmpty() == true) goto L13;
        this.d.add(0, new com.yy.hiyo.bbs.bussiness.tag.bean.p());
    L13:
        this.f.notifyDataSetChanged();
        getScrollHelper().l();
        SmartRefreshLayout r12 = this.k.c;
        if (r12 == null) goto L16;
        r12.w();
    L16:
        com.yy.appbase.recommend.base.b r13 = this.m;
        if (r13 == null) goto L19;
        r13.b();
    L19:
        SmartRefreshLayout r14 = this.k.c;
        if (r14 == null) goto L22;
        r14.Q(!r10);
    L22:
        SmartRefreshLayout r15 = this.k.c;
        if (r15 == null) goto L26;
        r15.t(0, true, !r10);
    L26:
        if (this.d.isEmpty() == false) goto L30;
        showNoData(R.string.tips_discover_people_nearby_failed);
        if (this.r == true) goto L31;
        this.r = true;
        YYTextView r16 = new YYTextView(getContext());
        r16.setBackgroundResource(R.drawable.bg_discover_nearby_action);
        r16.setGravity(17);
        r16.setPaddingRelative(w0.d(15.0f), 0, w0.d(15.0f), 0);
        r16.setTextColor(-1);
        r16.setTextSize(2, 14.0f);
        r16.setTypeface(null, 1);
        r16.setText(R.string.title_net_work_error_try_again);
        r16.setMinWidth(w0.d(100.0f));
        r16.setLayoutParams(new LinearLayout.LayoutParams(-2, w0.d(36.0f)));
        this.mNoDataStatus.gc(r16);
    L31:
        SmartRefreshLayout r17 = this.k.c;
        if (r17 == null) goto L35;
        r17.K(true);
    L35:
        Ec();
        return;
    L30:
        showContent();
        goto L31
    }

    @Override // android.view.ViewGroup
    public void addView(@Nullable View r1, int r2, @Nullable ViewGroup.LayoutParams r3) {
        super.addView(r1, r2, r3);
        DiscoverNearByAuthView r4 = (DiscoverNearByAuthView) findViewById(R.id.ldpnp_auth);
        if (r4 != null) goto L5;
        return;
    L5:
        if (Intrinsics.c(r1, r4) == true) goto L9;
        r4.bringToFront();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void disableRefresh() {
        this.k.c.L(false);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(@NotNull Canvas r2) {
        Intrinsics.checkNotNullParameter(r2, "canvas");
        super.dispatchDraw(r2);
        PageSpeedMonitor.a.c("friend_people");
    }

    @Override // com.yy.hiyo.bbs.base.m
    @Nullable
    public a1 getCurrTopic() {
        return null;
    }

    @NotNull
    public final com.yy.hiyo.mvp.base.h getMvpContext() {
        return this.a;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public /* bridge */ /* synthetic */ View getView() {
        return getView();
    }

    @Override // com.yy.hiyo.bbs.base.m
    @NotNull
    public DiscoverPeopleNewNearByPage getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        this.h.u();
        getScrollHelper().i();
        long r0 = SystemClock.uptimeMillis() - this.g;
        if (r0 < 1000) goto L6;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.j(29, r0, this.b);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
        PageSpeedMonitor r0 = PageSpeedMonitor.a;
        r0.b("friend_people");
        this.k.c.R(new t(this));
        this.k.c.T(new u(this));
        this.k.c.K(true);
        this.k.c.J(true);
        this.c.j4(this);
        this.k.d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.k.d.setAdapter(this.f);
        com.yy.hiyo.bbs.bussiness.discovery.holder.k r2 = com.yy.hiyo.bbs.bussiness.discovery.holder.k.a;
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.b.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.e.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.c.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.k.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.i.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.n.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.f.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.j.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.o.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.a.class);
        r2.b(this.b, this.f, com.yy.hiyo.bbs.bussiness.discovery.bean.h.class);
        this.f.w(com.yy.hiyo.bbs.bussiness.tag.bean.c.class, com.yy.hiyo.bbs.bussiness.tag.vh.d.d.a());
        this.f.w(com.yy.hiyo.bbs.bussiness.tag.bean.m.class, o1.f.a(getThisEventHandlerProvider(), this.b));
        this.f.w(com.yy.hiyo.bbs.bussiness.tag.bean.n.class, p1.d.a());
        this.f.w(com.yy.hiyo.bbs.bussiness.tag.bean.p.class, o2.f.a(new c(this)));
        me.drakeet.multitype.f r3 = this.f;
        if (f1.a() == false) goto L5;
        me.drakeet.multitype.d r4 = com.yy.hiyo.bbs.bussiness.discovery.holder.d.d.a();
    L6:
        r3.w(com.yy.hiyo.bbs.bussiness.discovery.bean.l.class, r4);
        me.drakeet.multitype.f r5 = this.f;
        if (f1.a() == false) goto L9;
        me.drakeet.multitype.d r6 = com.yy.hiyo.bbs.bussiness.discovery.holder.h.d.a();
    L10:
        r5.w(com.yy.hiyo.bbs.bussiness.discovery.bean.m.class, r6);
        me.drakeet.multitype.f r7 = this.f;
        if (f1.a() == false) goto L13;
        me.drakeet.multitype.d r8 = com.yy.hiyo.bbs.bussiness.discovery.holder.o.d.a();
    L14:
        r7.w(com.yy.hiyo.bbs.bussiness.discovery.bean.p.class, r8);
        this.c.C3(this.b);
        int r9 = this.b;
        if (r9 != 2) goto L17;
        this.k.c.L(false);
        setLoadingTopMargin(w0.d(180.0f));
    L23:
        this.c.Z7();
        this.c.refreshData();
        this.c.yc();
        showLoading();
        setOnStatusClickListener(new v(this));
        this.h.d(this);
        com.yy.appbase.common.helper.f r10 = this.h;
        YYRecyclerView r11 = this.k.d;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.peopleRecycleView");
        r10.m(r11);
        DiscoverNearByAuthView r12 = this.k.b;
        if (r12 == null) goto L26;
        r12.setAuthActionListener(new w(this));
    L26:
        r0.a("friend_people");
        return;
    L17:
        if (r9 != 3) goto L19;
    L21:
        this.k.c.L(false);
        goto L23
    L19:
        if (r9 == 4) goto L21;
    L13:
        r8 = com.yy.hiyo.bbs.bussiness.discovery.holder.m.d.a();
        goto L14
    L9:
        r6 = com.yy.hiyo.bbs.bussiness.discovery.holder.f.d.a();
        goto L10
    L5:
        r4 = com.yy.hiyo.bbs.bussiness.discovery.holder.b.d.a();
        goto L6
    }

    @Override // com.yy.appbase.common.event.d
    public boolean interceptEvent(@NotNull com.yy.appbase.common.event.a r6, @Nullable Map<String, ? extends Object> r7) {
        Intrinsics.checkNotNullParameter(r6, "event");
        if ((r6 instanceof com.yy.hiyo.bbs.bussiness.tag.event.d) == false) goto L6;
        ProfileReportBean r8 = new ProfileReportBean();
        r8.setUid(Long.valueOf(((com.yy.hiyo.bbs.bussiness.tag.event.d) r6).a()));
        r8.setShowSource(Integer.valueOf(ProfileReportBean.ShowSource.c()));
        r8.setSource(0);
        com.yy.framework.core.v.r().d(com.yy.hiyo.user.base.e.z, -1, -1, r8);
    L11:
        return false;
    L6:
        if ((r6 instanceof com.yy.hiyo.bbs.bussiness.tag.event.e) == false) goto L9;
        Message r9 = Message.obtain();
        Bundle r2 = new Bundle();
        com.yy.hiyo.bbs.bussiness.tag.event.e r10 = (com.yy.hiyo.bbs.bussiness.tag.event.e) r6;
        r2.putString("city", r10.a());
        r2.putString("token", r10.b());
        r2.putInt("source", 3);
        r2.putBoolean("isFromList", true);
        r9.setData(r2);
        r9.what = com.yy.appbase.a.C0726a.j;
        com.yy.framework.core.v.r().v(r9);
        goto L11
    L9:
        if ((r6 instanceof com.yy.hiyo.bbs.bussiness.tag.event.n) == false) goto L11;
        com.yy.hiyo.newhome.v5.d.a.d((com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class), null, 1, null);
        goto L11
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void m9(@NotNull List<? extends Object> r11, boolean r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r11, "peoples");
        Intrinsics.checkNotNullParameter(r13, "token");
        int r0 = this.d.size();
        long r1 = this.o;
        if (r1 == 0) goto L5;
        com.yy.hiyo.bbs.base.a.a.h(23, r1, r13);
        this.o = 0;
    L5:
        this.d.addAll(r11);
        if (this.b != 2) goto L14;
        List<Object> r14 = this.d;
        ArrayList r2 = new ArrayList();
        Iterator<T> r3 = r14.iterator();
    L9:
        if (r3.hasNext() == false) goto L13;
        Object r4 = r3.next();
        if ((r4 instanceof com.yy.hiyo.bbs.bussiness.discovery.bean.f) == false) goto L9;
        r2.add(r4);
        goto L9
    L13:
        r14.removeAll(r2);
    L14:
        Ic();
        if (this.b == 2) goto L17;
        if (r12 == true) goto L24;
        List<Object> r15 = this.d;
        com.yy.hiyo.bbs.bussiness.tag.bean.c r5 = new com.yy.hiyo.bbs.bussiness.tag.bean.c(R.string.tips_bbs_square_empty);
    L23:
        r15.add(r5);
    L24:
        this.f.notifyItemRangeInserted(r0, this.d.size() - r0);
        if (this.b == 2) goto L27;
        SmartRefreshLayout r16 = this.k.c;
    L31:
        r16.Q(!r12);
        this.k.c.t(0, true, !r12);
    L32:
        com.yy.appbase.recommend.base.b r17 = this.m;
        if (r17 == null) goto L41;
        r17.a(this.d.size());
        return;
    L41:
        return;
    L27:
        if (this.d.size() < 30) goto L29;
        this.k.c.Q(true);
        this.k.c.t(0, true, true);
        goto L32
    L29:
        r16 = this.k.c;
        goto L31
    L17:
        if (this.d.size() < 30) goto L19;
        ArrayList r18 = new ArrayList(this.d.subList(0, 30));
        this.d.clear();
        this.d.addAll(r18);
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null));
        r15 = this.d;
        r5 = new com.yy.hiyo.bbs.bussiness.tag.bean.c(0);
        goto L23
    L19:
        if (r12 == true) goto L24;
        this.d.add(new com.yy.hiyo.bbs.bussiness.tag.bean.m(R.string.title_discover_more_fun_people, 0, 0, 6, null));
        r15 = this.d;
        r5 = new com.yy.hiyo.bbs.bussiness.tag.bean.c(0);
        goto L23
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        super.notify(r3);
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        com.yy.base.taskexecutor.u.r(new s(this), 3000);
        return;
    L10:
        return;
    L5:
        if (r3.a != com.yy.framework.core.e.s) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z.i().t(com.yy.framework.core.e.s, this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void refreshData() {
        this.c.refreshData();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r3, boolean r4) {
        if (r4 == false) goto L6;
        YYRecyclerView r5 = this.k.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        Function1<Boolean, Unit> r0 = new AnonymousClass1(r3);
    L5:
        ViewExtensionsKt.n(r5, r0);
        return;
    L6:
        RecyclerView.m r6 = this.k.d.getLayoutManager();
        if ((r6 instanceof LinearLayoutManager) == false) goto L9;
        LinearLayoutManager r7 = (LinearLayoutManager) r6;
    L10:
        if (r7 == null) goto L12;
        int r8 = r7.findFirstVisibleItemPosition();
    L14:
        if (r8 < 2) goto L17;
        r5 = this.k.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        r0 = new AnonymousClass2(r3);
        goto L5
    L17:
        return;
    L12:
        r8 = -1;
        goto L14
    L9:
        r7 = null;
        goto L10
    }

    public void setPresenter(@NotNull i r2) {
        Intrinsics.checkNotNullParameter(r2, "presenter");
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((i) r1);
    }

    public final void setRefreshCallback(@NotNull com.yy.appbase.recommend.base.b r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.m = r2;
    }

    public final void setSource(int r1) {
        this.j = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        this.h.t();
        getScrollHelper().j();
        if ((SystemClock.uptimeMillis() - this.g) < 1000) goto L5;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.m(this.i, 10, this.b);
    L5:
        this.g = SystemClock.uptimeMillis();
        Ec();
        showIpLocationDialog();
        this.f.notifyDataSetChanged();
        if (this.d.isEmpty() == false) goto L15;
        DiscoverNearByAuthView r0 = this.k.b;
        boolean r1 = false;
        if (r0 != null) goto L10;
    L12:
        if (r1 == false) goto L16;
        refreshData();
        return;
    L16:
        return;
    L10:
        if (r0.getVisibility() != 8) goto L12;
        r1 = true;
        goto L12
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void u5(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "avatorList");
    }
}
