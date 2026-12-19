package com.yy.hiyo.user.profile;

import android.app.Activity;
import android.location.LocationManager;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.hb;
import com.yy.base.utils.SystemUtils;
import common.Header;
import ikxd.nearby.LocationSource;
import ikxd.nearby.ULbs;
import ikxd.nearby.ULbsReportLocationReq;
import ikxd.nearby.ULbsUri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.srv.iplocation.GetClientIPReq;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.iplocation.IPInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class l3 {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<ULbs> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @NotNull String r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "reason");
            com.yy.base.logger.m.d("UserLocationModel", "doReportLocationToLbs retryWhenError reason: %s, code: %s", new Object[]{r3, Integer.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.w("UserLocationModel", "doReportLocationToLbs retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ULbs r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ULbs r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, "msgTip");
            super.l(r2, r3, r5);
            com.yy.base.logger.m.l("UserLocationModel", "doReportLocationToLbs code: " + r3, new Object[0]);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetClientIPRes> {
        final /* synthetic */ l3 g;
        final /* synthetic */ com.yy.hiyo.proto.callback.k<GetClientIPRes> h;

        c(l3 r1, com.yy.hiyo.proto.callback.k<GetClientIPRes> r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetClientIPRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r4, int r5) {
            Intrinsics.checkNotNullParameter(r4, "reason");
            super.u(r4, r5);
            com.yy.base.logger.m.d("UserLocationModel", "requestLocationFromIp error " + r5 + ", " + r4, new Object[0]);
            com.yy.hiyo.proto.callback.k<GetClientIPRes> r0 = this.h;
            if (r0 == null) goto L6;
            r0.u(r4, r5);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetClientIPRes) r1, r2, r4);
        }

        public void x(@NotNull GetClientIPRes r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r6, "msgTip");
            super.w(r3, r4, r6);
            if (q(r4) == false) goto L7;
            l3.d(this.g, r3);
            com.yy.hiyo.proto.callback.k<GetClientIPRes> r0 = this.h;
            if (r0 == null) goto L11;
            r0.w(r3, r4, r6);
            return;
        L11:
            return;
        L7:
            com.yy.base.logger.m.d("UserLocationModel", "requestLocationFromIp rpc error: " + r4 + ", " + r6, new Object[0]);
            com.yy.hiyo.proto.callback.k<GetClientIPRes> r5 = this.h;
            if (r5 == null) goto L13;
            r5.u(r6, (int) r4);
            return;
        }
    }

    static {
        a = new a(null);
    }

    public l3() {
        com.yy.base.taskexecutor.u.r(new k3(this), 20000);
    }

    public static /* synthetic */ void a(l3 r0, boolean r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(l3 r0) {
        c(r0);
    }

    private static final void c(l3 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.g() == false) goto L6;
        r1.l(null);
        return;
    }

    public static final /* synthetic */ void d(l3 r0, GetClientIPRes r1) {
        r0.k(r1);
    }

    private final void e(IPInfo r4) {
        Activity r5 = com.yy.base.startup.a.g().h();
        final boolean r0 = false;
        if (r5 != null) goto L5;
        com.yy.base.logger.m.d("UserLocationModel", "doReportLocationToLbs activity is null", new Object[0]);
    L6:
        com.yy.base.taskexecutor.u.q(new j3(this, r0));
        return;
    L5:
        r0 = com.yy.appbase.permission.helper.e.x(r5);
        goto L6
    }

    private static final void f(l3 r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        boolean r6 = r4.j();
        com.yy.base.logger.m.l("UserLocationModel", "doReportLocationToLbs isOpenLocation: " + r6 + ", hasLocationPermission: " + r5 + ", hasLocationInfo: true", new Object[0]);
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20025229").p("page", com.yy.base.g.u).p("function_id", "location_upload");
        String r1 = "2";
        if (r5 == false) goto L5;
        String r7 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r8 = r0.p("hago_locaiton_access", r7);
        if (r6 == false) goto L9;
        r1 = "1";
    L9:
        com.yy.yylite.commonbase.hiido.i.O(r8.p("phone_location_switch", r1).p("locaiton_value", "1"));
        return;
    L5:
        r7 = "2";
        goto L6
    }

    private final boolean g() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SHOW_IP_LOCATION_DIALOG_CONFIG);
        if ((r0 instanceof hb) == false) goto L5;
        hb r1 = (hb) r0;
    L7:
        if (r1 != null) goto L9;
    L11:
        boolean r2 = false;
    L12:
        com.yy.base.logger.m.l("UserLocationModel", "canShowIpLocationDialog: " + r2, new Object[0]);
        if (r2 == true) goto L15;
        return false;
    L15:
        boolean r3 = com.yy.base.utils.d1.g("has_show_ip_location_dialog_" + com.yy.appbase.account.b.n(), false);
        boolean r4 = com.yy.base.utils.d1.g("has_show_ip_location_square_dialog_" + com.yy.appbase.account.b.n(), false);
        com.yy.base.logger.m.l("UserLocationModel", "canRequestIp " + r3 + ", " + r4, new Object[0]);
        if (r3 == true) goto L21;
        if (r4 == true) goto L22;
        return false;
    L22:
        return true;
    L21:
        return true;
    L9:
        if (r1.a() != true) goto L11;
        r2 = true;
        goto L12
    L5:
        r1 = null;
        goto L7
    }

    private final void h(IPInfo r9, float r10, float r11) {
        long r0 = com.yy.appbase.account.b.n();
        com.yy.base.logger.m.l("UserLocationModel", "doReportLocationToLbs uid: " + r0, new Object[0]);
        e(r9);
        if (r0 > 0) goto L5;
        return;
    L5:
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r2 != null) goto L9;
        com.yy.base.logger.m.d("UserLocationModel", "doReportLocationToLbs userinfo service is null", new Object[0]);
        return;
    L9:
        com.yy.hiyo.proto.r.o().G(new ULbs.Builder().header(new Header.Builder().sname("ikxd_nearby_d").code(0L).lang(SystemUtils.g()).back_ground(Boolean.valueOf(!com.yy.base.g.t)).build()).uri(ULbsUri.kUriULbsReportLocationReq).report_location_req(new ULbsReportLocationReq.Builder().longitude(Float.valueOf(r10)).latitude(Float.valueOf(r11)).country(r9.country_name).province(r9.province).city(r9.city).sex(Long.valueOf(r2.u3(r0).sex)).source(Integer.valueOf(LocationSource.kLocationSourceClientIp.getValue())).build()).build(), new b());
    }

    private final boolean j() {
        LocationManager r0 = com.yy.base.utils.q1.j(com.yy.base.g.b);
        if (r0 != null) goto L14;
        return false;
    L14:
    L11:
        th = move-exception;
        com.yy.base.logger.m.e("UserLocationModel", th);
        return false;
    L6:
        if (r0.isProviderEnabled("gps") == true) goto L9;
        if (r0.isProviderEnabled("network") == true) goto L9;
        return false;
    L9:
        return true;
    }

    private final void k(GetClientIPRes r12) {
        IPInfo r13 = r12.info;
        com.yy.base.logger.m.l("UserLocationModel", "onGetIpLocation ipInfo: " + r13, new Object[0]);
        String r1 = r13.latwgs;
        boolean r3 = true;
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L44;
        String r4 = r13.lngwgs;
        if (r4 != null) goto L13;
    L16:
        boolean r5 = true;
    L17:
        if (r5 == true) goto L44;
        String r6 = r13.city;
        if (r6 != null) goto L21;
    L24:
        boolean r7 = true;
    L25:
        if (r7 == true) goto L44;
        String r8 = r13.lngwgs;     // Catch: Exception -> L41
        Intrinsics.checkNotNullExpressionValue(r8, "ipInfo.lngwgs");     // Catch: Exception -> L41
        float r9 = Float.parseFloat(r8);     // Catch: Exception -> L41
        String r10 = r13.latwgs;     // Catch: Exception -> L41
        Intrinsics.checkNotNullExpressionValue(r10, "ipInfo.latwgs");     // Catch: Exception -> L41
        float r11 = Float.parseFloat(r10);     // Catch: Exception -> L41
        if (r9 != 0.0f) goto L30;
        boolean r14 = true;
    L31:
        if (r14 == false) goto L33;
    L39:
        com.yy.base.logger.m.d("UserLocationModel", "onGetIpLocation error ip info is invalid, lng: " + r9 + ", lat: " + r11, new Object[0]);     // Catch: Exception -> L41
        return;
    L33:
        if (r11 == 0.0f) goto L36;
        r3 = false;
    L36:
        if (r3 == true) goto L39;
        String r15 = com.yy.base.utils.json.a.o(r13);     // Catch: Exception -> L41
        String r16 = "ip_location_1_" + com.yy.appbase.account.b.n();     // Catch: Exception -> L41
        Intrinsics.checkNotNullExpressionValue(r15, "str");     // Catch: Exception -> L41
        String r17 = r15.substring(0, Math.min(100, r15.length()));     // Catch: Exception -> L41
        Intrinsics.checkNotNullExpressionValue(r17, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Exception -> L41
        com.yy.base.utils.d1.y(r16, r17);     // Catch: Exception -> L41
        String r18 = "ip_location_2_" + com.yy.appbase.account.b.n();     // Catch: Exception -> L41
        String r19 = r15.substring(Math.min(100, r15.length()), r15.length());     // Catch: Exception -> L41
        Intrinsics.checkNotNullExpressionValue(r19, "this as java.lang.String…ing(startIndex, endIndex)");     // Catch: Exception -> L41
        com.yy.base.utils.d1.y(r18, r19);     // Catch: Exception -> L41
        com.yy.base.utils.d1.x("ip_location_saved_time_" + com.yy.appbase.account.b.n(), System.currentTimeMillis());     // Catch: Exception -> L41
        Intrinsics.checkNotNullExpressionValue(r13, "ipInfo");     // Catch: Exception -> L41
        h(r13, r9, r11);     // Catch: Exception -> L41
        return;
    L30:
        r14 = false;
    L41:
        e = move-exception;
        com.yy.base.logger.m.d("UserLocationModel", "onGetIpLocation error: " + e, new Object[0]);
        return;
    L21:
        if (r6.length() == 0) goto L24;
        r7 = false;
        goto L25
    L13:
        if (r4.length() == 0) goto L16;
        r5 = false;
    L44:
        com.yy.base.logger.m.d("UserLocationModel", "onGetIpLocation error ip info is invalid", new Object[0]);
        return;
    L5:
        if (r1.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    @Nullable
    public final IPInfo i() {
        if ((System.currentTimeMillis() - com.yy.base.utils.d1.n("ip_location_saved_time_" + com.yy.appbase.account.b.n(), 0)) < 172800000) goto L5;
        return null;
    L5:
        StringBuilder r1 = new StringBuilder();
        r1.append(com.yy.base.utils.d1.p("ip_location_1_" + com.yy.appbase.account.b.n(), ""));
        r1.append(com.yy.base.utils.d1.p("ip_location_2_" + com.yy.appbase.account.b.n(), ""));
        String r2 = r1.toString();
        boolean r3 = true;
        if (r2 != null) goto L8;
    L13:
        r3 = false;
    L14:
        if (r3 == false) goto L17;
        return null;
    L17:
        return (IPInfo) com.yy.base.utils.json.a.j(r2, IPInfo.class);
    L8:
        if (r2.length() != 0) goto L10;
        boolean r4 = true;
    L11:
        if (r4 != true) goto L13;
    L10:
        r4 = false;
        goto L11
    }

    public final void l(@Nullable com.yy.hiyo.proto.callback.k<GetClientIPRes> r4) {
        GetClientIPReq r0 = new GetClientIPReq.Builder().build();
        com.yy.hiyo.proto.r.o().H(r0, new c(this, r4));
    }
}
