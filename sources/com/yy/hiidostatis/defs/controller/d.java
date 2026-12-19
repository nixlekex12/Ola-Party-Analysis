package com.yy.hiidostatis.defs.controller;

import android.content.Context;
import android.os.Process;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.defs.handler.CrashHandler;
import com.yy.hiidostatis.inner.util.n;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    private CrashHandler a;
    private com.yy.hiidostatis.defs.interf.d b;
    private com.yy.hiidostatis.defs.interf.c c;
    private b d;
    private Context e;
    private com.yy.hiidostatis.inner.util.g f;
    private boolean g;

    class a implements CrashHandler.b {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.hiidostatis.defs.handler.CrashHandler.b
        public void a(int r3, String r4, String r5) {
            JSONObject r6 = d.a(this.a, r3, null, r4, r5);
            d.b(this.a, r6);
            this.a.e();
            if (d.c(this.a) == null) goto L6;
            d.c(this.a).a(r6);
            return;
        }
    }

    public interface b {
        void a(JSONObject r1);
    }

    public d(Context r3, com.yy.hiidostatis.defs.interf.d r4, com.yy.hiidostatis.defs.interf.c r5, b r6) {
        this.f = new com.yy.hiidostatis.inner.util.g("hd_crash_pref");
        this.g = false;
        this.e = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
    }

    static /* synthetic */ JSONObject a(d r0, int r1, String r2, String r3, String r4) {
        return r0.d(r1, r2, r3, r4);
    }

    static /* synthetic */ void b(d r0, JSONObject r1) {
        r0.g(r1);
    }

    static /* synthetic */ b c(d r0) {
        return r0.d;
    }

    private JSONObject d(int r5, String r6, String r7, String r8) {
        JSONObject r0 = new JSONObject();
        if (r6 == null) goto L16;
    L6:
        r0.put("act", "mbsdkhdcrash");     // Catch: Throwable -> L15
        r0.put(CrashHianalyticsData.TIME, r6);     // Catch: Throwable -> L15
        r0.put("key", com.yy.hiidostatis.inner.implementation.b.a("mbsdkhdcrash", r6));     // Catch: Throwable -> L15
        r0.put("lpath", r8);     // Catch: Throwable -> L15
        r0.put("dpath", r7);     // Catch: Throwable -> L15
        r0.put("crashid", f(r7));     // Catch: Throwable -> L15
        r0.put("ctyp", r5);     // Catch: Throwable -> L15
        r0.put("uid", this.c.a());     // Catch: Throwable -> L15
        r0.put("app", this.b.h().a());     // Catch: Throwable -> L15
        r0.put("appkey", this.b.h().b());     // Catch: Throwable -> L15
        r0.put("ver", this.b.h().d());     // Catch: Throwable -> L15
        r0.put(RemoteMessageConst.FROM, this.b.h().c());     // Catch: Throwable -> L15
        r0.put("sessionid", this.b.a());     // Catch: Throwable -> L15
        r0.put("sdkver", com.yy.hiidostatis.pref.a.l(this.b.h().b()).c());     // Catch: Throwable -> L15
        r0.put("imei", com.yy.hiidostatis.inner.implementation.b.f(this.e));     // Catch: Throwable -> L15
        r0.put("imei1", com.yy.hiidostatis.inner.implementation.b.g(this.e));     // Catch: Throwable -> L15
        r0.put("mac", com.yy.hiidostatis.inner.implementation.b.h(this.e));     // Catch: Throwable -> L15
        r0.put("sjp", com.yy.hiidostatis.inner.util.a.B(this.e));     // Catch: Throwable -> L15
        r0.put("sjm", com.yy.hiidostatis.inner.util.a.A(this.e));     // Catch: Throwable -> L15
        r0.put("sys", 2);     // Catch: Throwable -> L15
        r0.put("mbos", com.yy.hiidostatis.inner.util.a.v());     // Catch: Throwable -> L15
        r0.put("mbl", com.yy.hiidostatis.inner.util.a.n());     // Catch: Throwable -> L15
        r0.put("ntm", com.yy.hiidostatis.inner.util.a.u(this.e));     // Catch: Throwable -> L15
        r0.put("net", com.yy.hiidostatis.inner.util.a.t(this.e));     // Catch: Throwable -> L15
        r0.put("sr", com.yy.hiidostatis.inner.util.a.z(this.e));     // Catch: Throwable -> L15
        if (com.yy.hiidostatis.inner.util.a.R() == false) goto L9;
        int r9 = 1;
    L10:
        r0.put("rot", r9);     // Catch: Throwable -> L15
        r0.put("tram", com.yy.hiidostatis.inner.util.a.F(this.e));     // Catch: Throwable -> L15
        r0.put("trom", com.yy.hiidostatis.inner.util.a.D());     // Catch: Throwable -> L15
        r0.put("tsd", 0);     // Catch: Throwable -> L15
        r0.put("aram", com.yy.hiidostatis.inner.util.a.d(this.e));     // Catch: Throwable -> L15
        r0.put("arom", com.yy.hiidostatis.inner.util.a.c());     // Catch: Throwable -> L15
        r0.put("asd", 0);     // Catch: Throwable -> L15
        r0.put("arid", com.yy.hiidostatis.inner.implementation.b.e(this.e));     // Catch: Throwable -> L15
        r0.put("opid", com.yy.hiidostatis.inner.util.hdid.c.a(this.e));     // Catch: Throwable -> L15
        r0.put("hdid", com.yy.hiidostatis.inner.util.hdid.f.d(this.e));     // Catch: Throwable -> L15
        r0.put("imc", com.yy.hiidostatis.inner.util.a.l(this.e) + "," + com.yy.hiidostatis.inner.util.a.q(this.e));     // Catch: Throwable -> L15
        r0.put("imsi", com.yy.hiidostatis.inner.util.a.m(this.e));     // Catch: Throwable -> L15
        r0.put("idfv", com.yy.hiidostatis.inner.util.hdid.i.a(this.e));     // Catch: Throwable -> L15
        r0.put("guid", com.yy.hiidostatis.inner.util.k.a());     // Catch: Throwable -> L15
        r0.put("rtyp", 1);     // Catch: Throwable -> L15
        Long r10 = this.b.e();     // Catch: Throwable -> L15
        if (r10 == null) goto L13;
        r0.put("ltime", (System.currentTimeMillis() - r10.longValue()) / 1000);     // Catch: Throwable -> L15
    L13:
        r0.put("cpage", com.yy.hiidostatis.inner.util.c.b().d(this.e, "PREF_CPAGE", null));     // Catch: Throwable -> L15
        r0.put("cpkg", com.yy.hiidostatis.inner.util.a.w(this.e));     // Catch: Throwable -> L15
        r0.put("cthread", com.yy.hiidostatis.inner.util.h.a(this.e) + "#" + Process.myTid());     // Catch: Throwable -> L15
    L14:
        return r0;
    L9:
        r9 = 0;
        goto L10
    L16:
        r6 = String.valueOf(n.q());     // Catch: Throwable -> L15
        goto L6
    }

    private String f(String r3) {
        return new File(r3).getName().replaceAll(".dmp", "");
    }

    private void g(JSONObject r4) {
        this.f.h(this.e, r4.getString("crashid"), r4.toString());     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public void e() {
    }

    public void h() {
        if (this.a == null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(this, "crash monitor has been started.", new Object[0]);
        return;
    L6:
        CrashHandler r0 = new CrashHandler(this.e, this.b, this.c, new a(this));
        this.a = r0;
        r0.init();
        e();
        com.yy.hiidostatis.inner.util.log.c.m(this, "crash monitor start", new Object[0]);
    }
}
