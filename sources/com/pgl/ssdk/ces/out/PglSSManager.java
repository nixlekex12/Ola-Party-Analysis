package com.pgl.ssdk.ces.out;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.pgl.ssdk.AbstractC3974c;
import com.pgl.ssdk.C3991u;
import com.pgl.ssdk.C3992v;
import com.pgl.ssdk.S;
import com.pgl.ssdk.ces.a;
import com.pgl.ssdk.ces.b;
import com.pgl.ssdk.ces.c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class PglSSManager {
    private static volatile PglSSManager c;
    private final c a;
    private volatile int b;

    private PglSSManager(Context r4, PglSSConfig r5) {
        this.b = 0;
        this.a = c.a(r4, r5.getAppId(), r5.getOVRegionType(), r5.getCollectMode(), r5.getAdSdkVersionCode());
    }

    static /* synthetic */ c a(PglSSManager r0) {
        return r0.a;
    }

    public static int getInitStatus() {
        return c.f();
    }

    public static PglSSManager getInstance() {
        return c;
    }

    public static String getLoadError() {
        if (c.h() != null) goto L5;
        return null;
    L5:
        return c.h().b;
    }

    @DungeonFlag
    public static PglSSManager init(Context r2, PglSSConfig r3, String r4, String r5, String r6, String r7) {
        if (r2 != null) goto L7;
        if (r3 != null) goto L7;
        return null;
    L7:
        if (c != null) goto L21;
        monitor-enter(PglSSManager.class);
    L17:
        th = move-exception;
        throw th;
    L11:
        if (c != null) goto L15;
        c = new PglSSManager(r2, r3);     // Catch: Throwable -> L17
        if (c.f() != 0) goto L15;
        c.a.a(r4, r6, r5, r7);     // Catch: Throwable -> L17
    L15:
        monitor-exit(PglSSManager.class);     // Catch: Throwable -> L17
    L21:
        return c;
    }

    public void checkEventVirtual(MotionEvent r2) {
        if (c.f() != 0) goto L6;
        C3991u.a(r2, this.a.a);
        return;
    }

    public Map<String, String> getFeatureHash(String r5, byte[] r6) {
        if (c.f() != 0) goto L14;
        c r0 = this.a;
        r0.getClass();
        HashMap r1 = new HashMap();
        Object[] r2 = new Object[2];
        if (r5 != null) goto L7;
        r5 = "";
    L7:
        r2[0] = r5;
        if (r6 != null) goto L10;
        r6 = new byte[0];
    L10:
        r2[1] = r6;
        String r7 = (String) a.meta(224, r0.a, r2);
        if (TextUtils.isEmpty(r7) == true) goto L13;
        r1.put("X-Armors", r7);
    L13:
        return r1;
    L14:
        return null;
    }

    public String getSofChara() {
        if (c.f() != 0) goto L6;
        this.a.getClass();
        return C3992v.c();
    L6:
        return null;
    }

    public String getToken() {
        if (c.f() != 0) goto L6;
        this.a.getClass();
        return S.b();
    L6:
        return null;
    }

    public void reportNow(String r2) {
        if (c.f() == 0) goto L5;
        return;
    L5:
        if ((this.b % 5) != 0) goto L7;
        this.a.a(r2);
    L7:
        this.b++;
        this.a.c();
    }

    public void setCnReportUrl(String r3, boolean r4) {
        if (c.f() != 0) goto L12;
        c r0 = this.a;
        r0.getClass();
        if (r3 != null) goto L7;
    L10:
        b.a = r3;
        return;
    L7:
        if (r3.equals(b.a) == true) goto L10;
        if (r4 == false) goto L10;
        r0.a("updateUrl");
        goto L10
    }

    public void setCnTokenUrl(String r2, boolean r3) {
        if (c.f() != 0) goto L12;
        this.a.getClass();
        if (r2 != null) goto L7;
    L10:
        b.b = r2;
        return;
    L7:
        if (r2.equals(b.b) == true) goto L10;
        if (r3 == false) goto L10;
        S.c();
        goto L10
    }

    public void setCustomInfo(Map<String, Object> r2) {
        if (c.f() != 0) goto L6;
        this.a.a(r2);
        AbstractC3974c.a(new AnonymousClass1(this));
        return;
    }

    public void setDeviceId(String r2) {
        if (c.f() != 0) goto L6;
        this.a.b(r2);
        return;
    }

    public void setGaid(String r2) {
        if (c.f() != 0) goto L6;
        this.a.c(r2);
        return;
    }

    public void setOaid(String r2) {
        if (c.f() != 0) goto L6;
        this.a.d(r2);
        return;
    }
}
