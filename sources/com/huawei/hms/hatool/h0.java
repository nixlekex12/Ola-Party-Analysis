package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class h0 {
    public static h0 b;
    public Context a;

    static {
        new HashMap();
    }

    public h0() {
    }

    public static h0 a() {
        return b();
    }

    public static synchronized h0 b() {
        monitor-enter(h0.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (b != null) goto L7;
        b = new h0();     // Catch: Throwable -> L10
    L7:
        h0 r1 = b;     // Catch: Throwable -> L10
        monitor-exit(h0.class);
        return r1;
    }

    public void a(Context r2) {
        this.a = r2;
        b(r2);
        i.c().b().h(f.a());
    }

    public void a(String r3, int r4) {
        if (this.a != null) goto L6;
        y.e("hmsSdk", "onReport() null context or SDK was not init.");
        return;
    L6:
        y.c("hmsSdk", "onReport: Before calling runtaskhandler()");
        a(r3, u0.a(r4), b.g());
    }

    public void a(String r10, int r11, String r12, JSONObject r13) {
        long r0 = System.currentTimeMillis();
        if (2 != r11) goto L5;
        r0 = u0.a("yyyy-MM-dd", r0);
    L5:
        String r6 = u0.a(r11);
        j0 r1 = new j0(r12, r13, r10, r6, r0);
        o0.c().a(r1);
    }

    public void a(String r9, String r10) {
        if (c.a(r9, r10) == false) goto L8;
        long r2 = c.j(r9, r10);
        long r4 = System.currentTimeMillis();
        if ((r4 - r2) <= CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L7;
        y.a("hmsSdk", "begin to call onReport!");
        c.a(r9, r10, r4);
        a(r9, r10, b.g());
        return;
    L7:
        y.f("hmsSdk", "autoReport timeout. interval < 30s ");
        return;
    L8:
        y.c("hmsSdk", "auto report is closed tag:" + r9);
    }

    public void a(String r4, String r5, String r6) {
        Context r0 = this.a;
        if (r0 != null) goto L6;
        y.e("hmsSdk", "onReport() null context or SDK was not init.");
        return;
    L6:
        String r1 = h.a(r0);
        if (c.e(r4, r5) == false) goto L13;
        if ("WIFI".equals(r1) == true) goto L13;
        y.c("hmsSdk", "strNetworkType is :" + r1);
        return;
    L13:
        if (TextUtils.isEmpty(r1) == false) goto L15;
    L17:
        y.e("hmsSdk", "The network is bad.");
        return;
    L15:
        if ("2G".equals(r1) == true) goto L17;
        o0.c().a(new k0(r4, r5, r6));
    }

    public final void b(Context r7) {
        String r0 = f.d(r7);
        b.a(r0);
        if (w0.b().a() == false) goto L10;
        String r5 = g0.a(r7, "global_v2", "app_ver", "");
        g0.b(r7, "global_v2", "app_ver", r0);
        b.b(r5);
        if (TextUtils.isEmpty(r5) == false) goto L8;
        String r8 = "app ver is first save!";
    L11:
        y.c("hmsSdk", r8);
        return;
    L8:
        if (r5.equals(r0) == true) goto L13;
        y.c("hmsSdk", "the appVers are different!");
        a().a("", "alltype", r5);
        return;
    L13:
        return;
    L10:
        r8 = "userManager.isUserUnlocked() == false";
        goto L11
    }
}
