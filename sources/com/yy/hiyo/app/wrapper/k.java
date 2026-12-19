package com.yy.hiyo.app.wrapper;

import android.app.Activity;
import android.location.LocationManager;
import android.os.Message;
import androidx.annotation.NonNull;
import com.yy.appbase.data.LoginUpdateInfoBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.q1;
import com.yy.framework.core.v;
import common.Header;
import ikxd.nearby.LocationSource;
import ikxd.nearby.ULbs;
import ikxd.nearby.ULbsReportLocationReq;
import ikxd.nearby.ULbsUri;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
class k extends com.yy.hiyo.app.wrapper.c {
    private volatile int b;
    private com.yy.appbase.service.callback.t c;
    private com.yy.location.a d;

    class a implements Runnable {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.s(this.a);
        }
    }

    class b implements com.yy.location.a {
        final /* synthetic */ k a;

        b(k r1) {
            this.a = r1;
        }

        @Override // com.yy.location.a
        public void onLocationChanged(com.yy.location.e r5, boolean r6) {
            if (r5 == null) goto L5;
            String r0 = r5.a();
        L6:
            if (r5 == null) goto L8;
            k.t(this.a, r0, String.valueOf(r5.f()), String.valueOf(r5.e()));
        L9:
            k.u(this.a, r5);
            return;
        L8:
            k.t(this.a, r0, "", "");
            goto L9
        L5:
            r0 = "";
            goto L6
        }
    }

    class c implements com.yy.hiyo.login.base.n {
        final /* synthetic */ k a;

        c(k r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.n
        public void a(LoginUpdateInfoBean r8) {
            if (r8 != null) goto L23;
        L16:
            k.w(this.a);     // Catch: Exception -> L20
            if (k.v(this.a) > 1) goto L25;
            ((g0) this.a.a().U(g0.class)).EB(com.yy.appbase.account.b.n(), k.x(this.a));     // Catch: Exception -> L20
            return;
        L20:
            e = move-exception;
            com.yy.base.logger.m.d("LocationReportWrapper", "updateLoginInfo error: " + e.toString(), new Object[0]);
            return;
        L25:
            return;
        L23:
            if (r8.mUserInfo == null) goto L16;
            if (r8.mLoginInfo == null) goto L16;
            g0 r3 = (g0) this.a.a().U(g0.class);     // Catch: Exception -> L20
            UserInfoKS r4 = r3.u3(com.yy.appbase.account.b.n());     // Catch: Exception -> L20
            r4.setValue("lastLoginLocation", r8.mLoginInfo.mLastLoginLocation);     // Catch: Exception -> L20
            r4.setValue(UserInfoKS.Kvo_locationTude, r8.mUserInfo.locationTude);     // Catch: Exception -> L20
            r3.qv(r4);     // Catch: Exception -> L20
            String r5 = r8.mUserInfo.birthday;     // Catch: Exception -> L20
            if (com.yy.appbase.util.a.c(r5) == false) goto L11;
        L12:
            com.yy.base.logger.m.l("LocationReportWrapper", "user isAgeInValid ", new Object[0]);     // Catch: Exception -> L20
            ServiceManagerProxy.c().d(com.yy.hiyo.newhome.v5.dialog.d.class, new com.yy.hiyo.app.k());     // Catch: Exception -> L20
        L13:
            long r6 = r8.mLoginInfo.mFirstLoginTime;     // Catch: Exception -> L20
            if (r6 <= 0) goto L16;
            com.yy.appbase.account.b.G(r6 * 1000);     // Catch: Exception -> L20
            goto L16
        L11:
            if (com.yy.appbase.util.a.d(r5) == false) goto L13;
            goto L12
        }

        @Override // com.yy.hiyo.login.base.n
        public void onError(int r1, String r2) {
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.location.e a;
        final /* synthetic */ boolean b;
        final /* synthetic */ k c;

        d(k r1, com.yy.location.e r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = k.y();
            com.yy.location.e r1 = this.a;
            if (r1 != null) goto L5;
        L9:
            boolean r2 = false;
        L10:
            com.yy.base.logger.m.l("LocationReportWrapper", "doReportLocationToLbs isOpenLocation: " + r0 + ", hasLocationPermission: " + this.b + ", hasLocationInfo: " + r2, new Object[0]);
            com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("20025229").p("page", com.yy.base.g.u).p("function_id", "location_upload");
            String r4 = "1";
            if (this.b == false) goto L13;
            String r5 = "1";
        L14:
            com.yy.yylite.commonbase.hiido.a r6 = r3.p("hago_locaiton_access", r5);
            if (r0 == false) goto L17;
            String r7 = "1";
        L18:
            com.yy.yylite.commonbase.hiido.a r8 = r6.p("phone_location_switch", r7);
            if (r2 == true) goto L22;
            r4 = "2";
        L22:
            com.yy.yylite.commonbase.hiido.i.O(r8.p("locaiton_value", r4));
            return;
        L17:
            r7 = "2";
            goto L18
        L13:
            r5 = "2";
            goto L14
        L5:
            if (r1.e() == 0.0d) goto L9;
            if (this.a.f() == 0.0d) goto L9;
            r2 = true;
            goto L10
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<ULbs> {
        final /* synthetic */ k d;

        e(k r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.d("LocationReportWrapper", "doReportLocationToLbs retryWhenError reason: %s, code: %s", new Object[]{r3, Integer.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.w("LocationReportWrapper", "doReportLocationToLbs retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull ULbs r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull ULbs r1, long r2, String r4) {
            super.l(r1, r2, r4);
            com.yy.base.logger.m.l("LocationReportWrapper", "doReportLocationToLbs code: " + r2, new Object[0]);
        }
    }

    k() {
        this.d = new b(this);
    }

    private void A(com.yy.location.e r13) {
        long r0 = com.yy.appbase.account.b.n();
        StringBuilder r2 = new StringBuilder();
        r2.append("doReportLocationToLbs locationInfo: ");
        if (r13 != null) goto L5;
        String r3 = "null";
    L6:
        r2.append(r3);
        r2.append(", uid: ");
        r2.append(r0);
        com.yy.base.logger.m.l("LocationReportWrapper", r2.toString(), new Object[0]);
        z(r13);
        if (r13 != null) goto L9;
        return;
    L9:
        if (r0 > 0) goto L11;
        return;
    L11:
        if (r13.f() != 0.0d) goto L13;
        return;
    L13:
        if (r13.e() == 0.0d) goto L24;
        g0 r4 = (g0) ServiceManagerProxy.getService(g0.class);
        if (r4 != null) goto L19;
        com.yy.base.logger.m.d("LocationReportWrapper", "doReportLocationToLbs userinfo service is null", new Object[0]);
        return;
    L19:
        com.yy.hiyo.proto.r.o().G(new ULbs.Builder().header(new Header.Builder().sname("ikxd_nearby_d").code(0L).lang(SystemUtils.g()).back_ground(Boolean.valueOf(!com.yy.base.g.t)).build()).uri(ULbsUri.kUriULbsReportLocationReq).report_location_req(new ULbsReportLocationReq.Builder().longitude(Float.valueOf((float) r13.f())).latitude(Float.valueOf((float) r13.e())).country(r13.b()).province(r13.g()).city(r13.a()).sex(Long.valueOf(r4.u3(r0).sex)).source(Integer.valueOf(LocationSource.kLocationSourceClientSdk.getValue())).build()).build(), new e(this));
        return;
    L24:
        return;
    L5:
        r3 = r13.toString();
        goto L6
    }

    private static boolean C() {
        LocationManager r0 = q1.j(com.yy.base.g.b);
        if (r0 != null) goto L14;
        return false;
    L14:
    L11:
        th = move-exception;
        com.yy.base.logger.m.e("LocationReportWrapper", th);
        return false;
    L6:
        if (r0.isProviderEnabled("gps") == true) goto L9;
        if (r0.isProviderEnabled("network") == true) goto L9;
        return false;
    L9:
        return true;
    }

    private void D() {
        com.yy.location.e r0 = com.yy.location.d.f(true);
        com.yy.location.d.c(this.d);
        if (r0 != null) goto L5;
        E("", "", "");
    L6:
        A(r0);
        return;
    L5:
        E(r0.a(), String.valueOf(r0.f()), String.valueOf(r0.e()));
        goto L6
    }

    private void E(String r4, String r5, String r6) {
        com.yy.base.logger.m.l("LocationReportWrapper", "updateLoginInfo city: %s, longitude: %s, latitude: %s", new Object[]{r4, r5, r6});
        HashMap r0 = new HashMap();
        r0.put("city", r4);
        r0.put("longitude", r5);
        r0.put("latitude", r6);
        r0.put("callBack", new c(this));
        Message r7 = new Message();
        r7.obj = r0;
        r7.what = com.yy.hiyo.login.base.k.a;
        v.r().v(r7);
    }

    static /* synthetic */ void s(k r0) {
        r0.D();
    }

    static /* synthetic */ void t(k r0, String r1, String r2, String r3) {
        r0.E(r1, r2, r3);
    }

    static /* synthetic */ void u(k r0, com.yy.location.e r1) {
        r0.A(r1);
    }

    static /* synthetic */ int v(k r0) {
        return r0.b;
    }

    static /* synthetic */ int w(k r2) {
        int r0 = r2.b;
        r2.b = r0 + 1;
        return r0;
    }

    static /* synthetic */ com.yy.appbase.service.callback.t x(k r0) {
        return r0.c;
    }

    static /* synthetic */ boolean y() {
        return C();
    }

    private void z(com.yy.location.e r5) {
        Activity r0 = com.yy.base.startup.a.g().h();
        boolean r1 = false;
        if (r0 != null) goto L5;
        com.yy.base.logger.m.d("LocationReportWrapper", "doReportLocationToLbs activity is null", new Object[0]);
    L6:
        u.q(new d(this, r5, r1));
        return;
    L5:
        r1 = com.yy.appbase.permission.helper.e.x(r0);
        goto L6
    }

    public void B(Message r5) {
        if (com.yy.framework.core.d.MSG_GET_USER_EXTRA_INFO == r5.what) goto L5;
        return;
    L5:
        if ((r5.obj instanceof com.yy.appbase.service.callback.t) == false) goto L11;
        com.yy.base.logger.m.l("LocationReportWrapper", "MSG_GET_USER_EXTRA_INFO, mReportLocationTimes=%s", new Object[]{Integer.valueOf(this.b)});
        this.c = (com.yy.appbase.service.callback.t) r5.obj;
        if (this.b < 1) goto L12;
        ((g0) a().U(g0.class)).EB(com.yy.appbase.account.b.n(), this.c);
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void g() {
        D();
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void h() {
        u.X(new a(this), 2000);
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void i(long r1) {
        com.yy.location.d.i(this.d);
        this.b = 0;
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void o() {
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        D();
        return;
    }
}
