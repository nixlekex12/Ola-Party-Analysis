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
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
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
import com.yy.base.utils.s1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.apm.pagespeed.PageSpeedMonitor;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.bussiness.tag.vh.f3;
import com.yy.hiyo.bbs.bussiness.tag.vh.k3;
import com.yy.hiyo.bbs.databinding.r0;
import com.yy.hiyo.channel.base.bean.ChannelCommonConfig;
import com.yy.hiyo.user.base.profilesource.ProfileReportBean;
import com.yy.socialplatformbase.data.HagoShareData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.strategy.ReportSharedRecordReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class DiscoverPeopleNearbySharePage extends com.yy.architecture.a implements com.yy.hiyo.bbs.base.m, j, com.yy.appbase.common.helper.c, com.yy.appbase.common.event.d {

    @NotNull
    private final com.yy.hiyo.mvp.base.h a;
    private final int b;

    @NotNull
    private final com.yy.hiyo.bbs.base.x c;

    @NotNull
    private final i d;

    @NotNull
    private List<Object> f;

    @NotNull
    private final me.drakeet.multitype.f g;
    private long h;

    @NotNull
    private final com.yy.appbase.common.helper.f i;

    @NotNull
    private String j;
    private int k;

    @NotNull
    private final r0 l;

    @Nullable
    private com.yy.appbase.common.event.b m;
    private int n;
    private long o;
    private long p;

    @NotNull
    private final kotlin.j q;
    private f0 r;
    private boolean s;

    public static final class a implements com.yy.appbase.service.callback.t {
        final /* synthetic */ DiscoverPeopleNearbySharePage a;

        a(DiscoverPeopleNearbySharePage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("DiscoverPeopleNewNearByPage", "doRefreshWhenAccountChange error " + r3 + ", code: " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfo");
            DiscoverPeopleNearbySharePage.wc(this.a).refreshData();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.v {
        final /* synthetic */ DiscoverPeopleNearbySharePage a;

        b(DiscoverPeopleNearbySharePage r1) {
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
            if (DiscoverPeopleNearbySharePage.Bc(this.a) == false) goto L5;
            DiscoverNearByAuthView r3 = DiscoverPeopleNearbySharePage.qc(this.a).b;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.ldpnpAuth");
            com.yy.weight.extensions.k.E(r3);
            this.a.refreshData();
            return;
        L5:
            DiscoverPeopleNearbySharePage r4 = this.a;
            DiscoverPeopleNearbySharePage.Cc(r4, r4.getContext());
        }
    }

    public static final class c implements f3.c {
        final /* synthetic */ DiscoverPeopleNearbySharePage a;

        c(DiscoverPeopleNearbySharePage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.bussiness.tag.vh.f3.c
        public void onChanged() {
            DiscoverPeopleNearbySharePage.uc(this.a).notifyItemChanged(0);
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ DiscoverPeopleNearbySharePage a;

        d(DiscoverPeopleNearbySharePage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            DiscoverPeopleNearbySharePage.Ac(this.a);
        }
    }

    public static final class e implements com.yy.appbase.ui.dialog.h0 {
        final /* synthetic */ com.yy.framework.core.ui.dialog.frame.h a;
        final /* synthetic */ DiscoverPeopleNearbySharePage b;

        e(com.yy.framework.core.ui.dialog.frame.h r1, DiscoverPeopleNearbySharePage r2) {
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

    public DiscoverPeopleNearbySharePage(@NotNull com.yy.hiyo.mvp.base.h r4, int r5, @NotNull com.yy.hiyo.bbs.base.x r6) {
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.PARAM);
        super(r4.getContext());
        this.a = r4;
        this.b = r5;
        this.c = r6;
        this.d = (i) r4.getPresenter(DiscoverPeopleNearbySharePresenter.class);
        ArrayList r7 = new ArrayList();
        this.f = r7;
        this.g = new me.drakeet.multitype.f(r7);
        this.i = new com.yy.appbase.common.helper.f(0, 1, null);
        this.j = "";
        this.k = -1;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        r0 r10 = r0.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Lay…arbyPageBinding::inflate)");
        this.l = r10;
        this.q = kotlin.k.b(new DiscoverPeopleNearbySharePage$thisEventHandlerProvider$2(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r11 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");
        r10 = r0.b(r11, this);
        goto L7
    }

    public static final /* synthetic */ void Ac(DiscoverPeopleNearbySharePage r0) {
        r0.Jc();
    }

    public static final /* synthetic */ boolean Bc(DiscoverPeopleNearbySharePage r0) {
        return r0.Sc();
    }

    public static final /* synthetic */ void Cc(DiscoverPeopleNearbySharePage r0, Context r1) {
        r0.Vc(r1);
    }

    public static final /* synthetic */ void Ec(DiscoverPeopleNearbySharePage r0, int r1, com.yy.hiyo.bbs.base.bean.c r2) {
        r0.bd(r1, r2);
    }

    private final void Fc() {
        Context r0 = this.a.getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        boolean r1 = com.yy.appbase.permission.helper.e.v((Activity) r0);
        if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r2 = true;
    L6:
        boolean r3 = Sc();
        if (r1 == false) goto L18;
        if (r2 == false) goto L13;
        DiscoverNearByAuthView r4 = this.l.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ldpnpAuth");
        com.yy.weight.extensions.k.Y(r4);
        DiscoverNearByAuthView r5 = this.l.b;
        if (r3 == false) goto L12;
        int r6 = 2;
    L20:
        r5.W(r6);
    L21:
        this.l.b.bringToFront();
        return;
    L12:
        r6 = 4;
        goto L20
    L13:
        if (r3 == false) goto L16;
    L25:
        DiscoverNearByAuthView r7 = this.l.b;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ldpnpAuth");
        com.yy.weight.extensions.k.E(r7);
        return;
    L16:
        if (this.f.isEmpty() == false) goto L25;
        DiscoverNearByAuthView r8 = this.l.b;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.ldpnpAuth");
        com.yy.weight.extensions.k.Y(r8);
        r5 = this.l.b;
        r6 = 5;
        goto L20
    L18:
        if (r2 == false) goto L23;
        DiscoverNearByAuthView r9 = this.l.b;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.ldpnpAuth");
        com.yy.weight.extensions.k.Y(r9);
        r5 = this.l.b;
        r6 = 3;
        goto L20
    L23:
        if (this.f.isEmpty() == false) goto L25;
        DiscoverNearByAuthView r10 = this.l.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.ldpnpAuth");
        com.yy.weight.extensions.k.Y(r10);
        this.l.b.W(1);
        goto L21
    L5:
        r2 = false;
        goto L6
    }

    private final void Ic() {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).TM(com.yy.appbase.account.b.n(), 0, new a(this));
    }

    private final void Jc() {
        if (((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n()).hideLocation != 1) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L9;
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).ar(new UserInfo.Builder().hide_location(1L).build(), new UserInfo.Builder().hide_location(0L).build(), new b(this));
        return;
    L9:
        if (Sc() == false) goto L11;
        DiscoverNearByAuthView r0 = this.l.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.ldpnpAuth");
        com.yy.weight.extensions.k.E(r0);
        refreshData();
        return;
    L11:
        Vc(getContext());
        return;
    L5:
        r1 = false;
        goto L6
    }

    private static final void Kc(DiscoverPeopleNearbySharePage r2, com.scwang.smartrefresh.layout.api.i r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "it");
        r2.d.refreshData();
        r2.d.yc();
        r2.o = System.currentTimeMillis();
    }

    private static final void Mc(DiscoverPeopleNearbySharePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.refreshData();
        r0.showLoading();
    }

    private static final void Nc(DiscoverPeopleNearbySharePage r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Uc(r2);
    }

    private final void Oc() {
        long r0 = com.yy.appbase.account.a.a().getLong("timestamp_of_share_channel_to_nearby", 0);
        int r1 = 3;
        if (s1.r(System.currentTimeMillis(), r0) == true) goto L8;
        ChannelCommonConfig r2 = com.yy.hiyo.channel.base.bean.l.b.e();
        if (r2 == null) goto L7;
        r1 = r2.getShareNearbyTimes();
    L7:
        Yc(r1, true);
        com.yy.appbase.account.a.a().putString("key_nearby_share_peoples", "");
        return;
    L8:
        com.yy.base.utils.w r3 = com.yy.appbase.account.a.a();
        ChannelCommonConfig r4 = com.yy.hiyo.channel.base.bean.l.b.e();
        if (r4 == null) goto L11;
        r1 = r4.getShareNearbyTimes();
    L11:
        ad(this, r3.getInt("times_of_share_channel_to_nearby", r1), false, 2, null);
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

    private static final void Tc(DiscoverPeopleNearbySharePage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ic();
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

    private final void Yc(int r4, boolean r5) {
        if (r5 == false) goto L4;
    L6:
        this.n = r4;
        com.yy.appbase.account.a.a().putLong("timestamp_of_share_channel_to_nearby", System.currentTimeMillis());
        com.yy.appbase.account.a.a().putInt("times_of_share_channel_to_nearby", r4);
        return;
    L4:
        if (this.n != r4) goto L6;
    }

    static /* synthetic */ void ad(DiscoverPeopleNearbySharePage r0, int r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.Yc(r1, r2);
    }

    private final void bd(int r8, com.yy.hiyo.bbs.base.bean.c r9) {
        if (r9.b() == false) goto L5;
        return;
    L5:
        int r0 = this.n;
        if (r0 > 0) goto L9;
        ToastUtils.n(getContext(), x0.k(R.string.tips_out_of_times_of_invitation));
        return;
    L9:
        boolean r3 = false;
        String r4 = null;
        ad(this, r0 - 1, false, 2, null);
        HagoShareData r1 = this.c.a().getHagoShareData();
        if (r1 == null) goto L13;
        r1.setToId(String.valueOf(r9.h().uid));
    L13:
        HagoShareData r2 = this.c.a().getHagoShareData();
        if (r2 == null) goto L17;
        r2.setSharePlatform(1);
    L17:
        com.yy.hiyo.share.base.c r5 = (com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class);
        if (r5 == null) goto L20;
        r5.iu(16, this.c.a());
    L20:
        Iterator<Object> r6 = this.f.iterator();
        int r7 = 0;
    L22:
        if (r6.hasNext() == false) goto L27;
        if ((r6.next() instanceof com.yy.hiyo.bbs.bussiness.tag.bean.s) == true) goto L28;
        r7 = r7 + 1;
    L28:
        if (r7 < 0) goto L30;
        Object r10 = this.f.get(r7);
        Intrinsics.f(r10, "null cannot be cast to non-null type com.yy.hiyo.bbs.bussiness.tag.bean.NearbyShareRemainTimesBean");
        ((com.yy.hiyo.bbs.bussiness.tag.bean.s) r10).b(this.n);
        this.g.notifyItemChanged(r7);
    L30:
        this.c.b().a(new com.yy.hiyo.share.base.g.a(1, "success"));
        r9.i(true);
        this.g.notifyItemChanged(r8);
        com.yy.hiyo.proto.r.o().M(new ReportSharedRecordReq.Builder().shared_uid(Long.valueOf(r9.h().uid)).build(), new com.yy.hiyo.proto.callback.k());
        com.yy.yylite.commonbase.hiido.a r11 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_nearby_click");
        Map<String, Object> r12 = this.c.a().getExtMap();
        if (r12 == null) goto L33;
        boolean r13 = Intrinsics.c(r12.get("is_me_anchor_in_room"), Boolean.TRUE);
    L34:
        if (r13 == false) goto L36;
        String r14 = "1";
    L42:
        com.yy.yylite.commonbase.hiido.a r15 = r11.p("user_type", r14);
        Map<String, Object> r16 = this.c.a().getExtMap();
        if (r16 == null) goto L45;
        Object r17 = r16.get("roomid");
    L47:
        if ((r17 instanceof String) == false) goto L49;
        String r18 = (String) r17;
    L50:
        String r19 = "";
        if (r18 != null) goto L53;
        r18 = "";
    L53:
        com.yy.yylite.commonbase.hiido.a r20 = r15.p("roomid", r18);
        Map<String, Object> r21 = this.c.a().getExtMap();
        if (r21 == null) goto L56;
        Object r22 = r21.get("gid");
    L58:
        if ((r22 instanceof String) == false) goto L60;
        r4 = (String) r22;
    L60:
        if (r4 == null) goto L63;
        r19 = r4;
    L63:
        com.yy.yylite.commonbase.hiido.a r23 = r20.p("gid", r19).p("other_uid", String.valueOf(r9.h().uid));
        Intrinsics.checkNotNullExpressionValue(r23, "obtain()\n            .ev….userInfo.uid.toString())");
        com.yy.appbase.extensions.e.b(r23);
        return;
    L56:
        r22 = null;
        goto L58
    L49:
        r18 = null;
        goto L50
    L45:
        r17 = null;
        goto L47
    L36:
        Map<String, Object> r24 = this.c.a().getExtMap();
        if (r24 == null) goto L39;
        r3 = Intrinsics.c(r24.get("is_seat_in_room"), Boolean.TRUE);
    L39:
        if (r3 == false) goto L41;
        r14 = "2";
        goto L42
    L41:
        r14 = "3";
        goto L42
    L33:
        r13 = false;
        goto L34
    L27:
        r7 = -1;
        goto L28
    }

    private static final void cd() {
        d1.u("has_show_ip_location_dialog_" + com.yy.appbase.account.b.n(), true);
    }

    public static /* synthetic */ void gc(DiscoverPeopleNearbySharePage r0, View r1) {
        Mc(r0, r1);
    }

    private final CommonEventHandlerProvider getThisEventHandlerProvider() {
        return (CommonEventHandlerProvider) this.q.getValue();
    }

    public static /* synthetic */ void hc() {
        cd();
    }

    public static /* synthetic */ void jc(DiscoverPeopleNearbySharePage r0) {
        Tc(r0);
    }

    public static /* synthetic */ void lc(DiscoverPeopleNearbySharePage r0, int r1) {
        Nc(r0, r1);
    }

    public static /* synthetic */ void mc(DiscoverPeopleNearbySharePage r0, com.scwang.smartrefresh.layout.api.i r1) {
        Kc(r0, r1);
    }

    public static final /* synthetic */ int pc(DiscoverPeopleNearbySharePage r0) {
        return r0.b;
    }

    public static final /* synthetic */ r0 qc(DiscoverPeopleNearbySharePage r0) {
        return r0.l;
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
        com.yy.framework.core.ui.dialog.frame.f r8 = com.yy.appbase.ui.dialog.l.c().k(false).r(false).l(false).n(new k()).m(x0.k(R.string.btn_confirm)).p(x0.k(R.string.discover_ip_location_tips)).j();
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

    public static final /* synthetic */ me.drakeet.multitype.f uc(DiscoverPeopleNearbySharePage r0) {
        return r0.g;
    }

    public static final /* synthetic */ i wc(DiscoverPeopleNearbySharePage r0) {
        return r0.d;
    }

    public static final /* synthetic */ com.yy.appbase.common.event.b xc(DiscoverPeopleNearbySharePage r0) {
        return r0.m;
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
        Object r17 = this.f.get(r14);
        if ((r17 instanceof com.yy.hiyo.bbs.base.bean.c) == false) goto L13;
        com.yy.hiyo.bbs.base.bean.c r18 = (com.yy.hiyo.bbs.base.bean.c) r17;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.o(com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a, 29, r18.g(), r18.h().uid, r18.f(), this.b, r14, 0, 64, null);
        return;
    L13:
        return;
    L5:
        if (r14 > kotlin.collections.r.o(this.f)) goto L7;
        r16 = true;
        goto L7
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void Ja() {
        this.l.c.z(false);
        this.o = 0;
        this.p = 0;
        if (this.f.size() <= 0) goto L5;
        this.l.c.u(false);
        return;
    L5:
        this.l.c.u(false);
        showError();
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void T9(@NotNull List<? extends Object> r4, boolean r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r4, "peoples");
        Intrinsics.checkNotNullParameter(r6, "token");
        if (this.o == 0) goto L5;
        this.o = 0;
    L5:
        PageSpeedMonitor.a.e("friend_people");
        this.i.r();
        this.f.clear();
        if ((!r4.isEmpty()) == false) goto L8;
        this.f.add(new com.yy.hiyo.bbs.bussiness.tag.bean.p());
    L8:
        this.f.add(new com.yy.hiyo.bbs.bussiness.tag.bean.s(this.n));
        this.f.addAll(r4);
        this.g.notifyDataSetChanged();
        f0 r7 = this.r;
        if (r7 != null) goto L11;
        Intrinsics.x("scrollHelper");
        r7 = null;
    L11:
        r7.l();
        this.l.c.w();
        if (this.f.isEmpty() == false) goto L16;
        showNoData(R.string.tips_discover_people_nearby_failed);
        if (this.s == true) goto L17;
        this.s = true;
        YYTextView r8 = new YYTextView(getContext());
        r8.setBackgroundResource(R.drawable.bg_discover_nearby_action);
        r8.setGravity(17);
        r8.setPaddingRelative(w0.d(15.0f), 0, w0.d(15.0f), 0);
        r8.setTextColor(-1);
        r8.setTextSize(2, 14.0f);
        r8.setTypeface(null, 1);
        r8.setText(R.string.title_net_work_error_try_again);
        r8.setMinWidth(w0.d(100.0f));
        r8.setLayoutParams(new LinearLayout.LayoutParams(-2, w0.d(36.0f)));
        this.mNoDataStatus.gc(r8);
    L17:
        Fc();
        return;
    L16:
        showContent();
        goto L17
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
        com.yy.hiyo.bbs.base.m.a.a(this);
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
    public DiscoverPeopleNearbySharePage getView() {
        return this;
    }

    @Override // com.yy.architecture.a, com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void hide() {
        this.i.u();
        f0 r0 = this.r;
        if (r0 != null) goto L5;
        Intrinsics.x("scrollHelper");
        r0 = null;
    L5:
        r0.i();
        long r1 = SystemClock.uptimeMillis() - this.h;
        if (r1 < 1000) goto L9;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.j(29, r1, this.b);
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void init() {
        PageSpeedMonitor r0 = PageSpeedMonitor.a;
        r0.b("friend_people");
        this.l.c.T(new m(this));
        boolean r3 = false;
        this.l.c.K(false);
        this.l.c.L(false);
        YYRecyclerView r4 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.peopleRecycleView");
        this.r = new f0(r4);
        this.d.j4(this);
        Oc();
        this.l.d.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.l.d.setAdapter(this.g);
        this.g.w(com.yy.hiyo.bbs.bussiness.discovery.bean.b.class, new AnonymousClass2(this));
        this.g.w(com.yy.hiyo.bbs.bussiness.discovery.bean.e.class, new AnonymousClass3(this));
        this.g.w(com.yy.hiyo.bbs.bussiness.discovery.bean.c.class, new AnonymousClass4(this));
        this.g.w(com.yy.hiyo.bbs.bussiness.discovery.bean.k.class, new AnonymousClass5(this));
        this.g.w(com.yy.hiyo.bbs.bussiness.discovery.bean.i.class, new AnonymousClass6(this));
        this.g.w(com.yy.hiyo.bbs.bussiness.discovery.bean.h.class, new AnonymousClass7(this));
        this.g.w(com.yy.hiyo.bbs.bussiness.discovery.bean.n.class, new AnonymousClass8(this));
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.p.class, f3.d.a(new c(this)));
        this.g.w(com.yy.hiyo.bbs.bussiness.tag.bean.s.class, k3.c.a());
        this.d.C3(this.b);
        this.d.Z7();
        this.d.yc();
        showLoading();
        setOnStatusClickListener(new n(this));
        this.i.d(this);
        com.yy.appbase.common.helper.f r2 = this.i;
        YYRecyclerView r5 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        r2.m(r5);
        this.l.b.setAuthActionListener(new o(this));
        r0.a("friend_people");
        com.yy.yylite.commonbase.hiido.a r1 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "share_nearby_show");
        Map<String, Object> r6 = this.c.a().getExtMap();
        if (r6 == null) goto L5;
        boolean r7 = Intrinsics.c(r6.get("is_me_anchor_in_room"), Boolean.TRUE);
    L6:
        if (r7 == false) goto L8;
        String r8 = "1";
    L14:
        com.yy.yylite.commonbase.hiido.a r9 = r1.p("user_type", r8);
        Map<String, Object> r10 = this.c.a().getExtMap();
        String r11 = null;
        if (r10 == null) goto L17;
        Object r12 = r10.get("roomid");
    L19:
        if ((r12 instanceof String) == false) goto L21;
        String r13 = (String) r12;
    L22:
        String r14 = "";
        if (r13 != null) goto L25;
        r13 = "";
    L25:
        com.yy.yylite.commonbase.hiido.a r15 = r9.p("roomid", r13);
        Map<String, Object> r16 = this.c.a().getExtMap();
        if (r16 == null) goto L28;
        Object r17 = r16.get("gid");
    L30:
        if ((r17 instanceof String) == false) goto L32;
        r11 = (String) r17;
    L32:
        if (r11 == null) goto L35;
        r14 = r11;
    L35:
        com.yy.yylite.commonbase.hiido.a r18 = r15.p("gid", r14);
        Intrinsics.checkNotNullExpressionValue(r18, "obtain()\n            .ev…Y_GID) as? String) ?: \"\")");
        com.yy.appbase.extensions.e.b(r18);
        return;
    L28:
        r17 = null;
        goto L30
    L21:
        r13 = null;
        goto L22
    L17:
        r12 = null;
        goto L19
    L8:
        Map<String, Object> r19 = this.c.a().getExtMap();
        if (r19 == null) goto L11;
        r3 = Intrinsics.c(r19.get("is_seat_in_room"), Boolean.TRUE);
    L11:
        if (r3 == false) goto L13;
        r8 = "2";
        goto L14
    L13:
        r8 = "3";
        goto L14
    L5:
        r7 = false;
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
    public void m9(@NotNull List<? extends Object> r1, boolean r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, "peoples");
        Intrinsics.checkNotNullParameter(r3, "token");
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        super.notify(r3);
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        com.yy.base.taskexecutor.u.r(new l(this), 3000);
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
        this.d.refreshData();
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void scrollTopRefresh(@Nullable final kotlin.jvm.functions.n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r3, boolean r4) {
        if (r4 == false) goto L6;
        YYRecyclerView r5 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        Function1<Boolean, Unit> r0 = new AnonymousClass1(r3);
    L5:
        ViewExtensionsKt.n(r5, r0);
        return;
    L6:
        RecyclerView.m r6 = this.l.d.getLayoutManager();
        if ((r6 instanceof LinearLayoutManager) == false) goto L9;
        LinearLayoutManager r7 = (LinearLayoutManager) r6;
    L10:
        if (r7 == null) goto L12;
        int r8 = r7.findFirstVisibleItemPosition();
    L14:
        if (r8 < 2) goto L17;
        r5 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.peopleRecycleView");
        r0 = new C40172(r3);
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

    public final void setSource(int r1) {
        this.k = r1;
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        com.yy.hiyo.mvp.base.f.b(this, r1);
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void show() {
        this.i.t();
        f0 r0 = this.r;
        if (r0 != null) goto L5;
        Intrinsics.x("scrollHelper");
        r0 = null;
    L5:
        r0.j();
        if ((SystemClock.uptimeMillis() - this.h) < 1000) goto L8;
        com.yy.hiyo.bbs.bussiness.discovery.hiido.b.a.m(this.j, 10, this.b);
    L8:
        this.h = SystemClock.uptimeMillis();
        Fc();
        showIpLocationDialog();
        this.g.notifyDataSetChanged();
        if (this.f.isEmpty() == true) goto L11;
        return;
    L11:
        if (this.l.b.getVisibility() != 8) goto L15;
        refreshData();
        return;
    }

    @Override // com.yy.hiyo.bbs.base.m
    public void shown() {
    }

    @Override // com.yy.hiyo.bbs.bussiness.discovery.j
    public void u5(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "avatorList");
    }
}
