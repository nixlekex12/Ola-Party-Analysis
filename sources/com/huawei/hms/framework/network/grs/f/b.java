package com.huawei.hms.framework.network.grs.f;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.AssetsUtil;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final Map<String, b> b = null;
    private static final Object c = null;
    private a a;

    static {
        b = new ConcurrentHashMap(16);
        c = new Object();
    }

    public b(Context r2, GrsBaseInfo r3, boolean r4) {
        a(r2, r4);
        b.put(r2.getPackageName() + r3.uniqueCode(), this);
    }

    public static b a(String r2, GrsBaseInfo r3) {
        return b.get(r2 + r3.uniqueCode());
    }

    public static void a(Context r1, GrsBaseInfo r2) {
        b r3 = a(r1.getPackageName(), r2);
        if (r3 == null) goto L12;
        Logger.i("LocalManagerProxy", "appGrs is not null and clear services.");
        Object r4 = c;
        monitor-enter(r4);
        r3.a.a();     // Catch: Throwable -> L9
        monitor-exit(r4);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public com.huawei.hms.framework.network.grs.local.model.a a() {
        return this.a.b();
    }

    public String a(Context r11, com.huawei.hms.framework.network.grs.e.a r12, GrsBaseInfo r13, String r14, String r15, boolean r16) {
        Object r2 = c;
        monitor-enter(r2);
        String r0 = this.a.a(r11, r12, r13, r14, r15, r16);     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r0) == true) goto L7;
    L11:
        monitor-exit(r2);     // Catch: Throwable -> L13
        return r0;
    L7:
        if (this.a.d() == false) goto L11;
        a(r11, true);     // Catch: Throwable -> L13
        a(r13);     // Catch: Throwable -> L13
        b.put(r11.getPackageName() + r13.uniqueCode(), this);     // Catch: Throwable -> L13
        String r1 = this.a.a(r11, r12, r13, r14, r15, r16);     // Catch: Throwable -> L13
        monitor-exit(r2);     // Catch: Throwable -> L13
        return r1;
    L13:
        th = move-exception;
        throw th;
    }

    public Map<String, String> a(Context r10, com.huawei.hms.framework.network.grs.e.a r11, GrsBaseInfo r12, String r13, boolean r14) {
        Object r0 = c;
        monitor-enter(r0);
        Map<String, String> r1 = this.a.a(r10, r11, r12, r13, r14);     // Catch: Throwable -> L15
        if (r1 == null) goto L9;
        if (r1.isEmpty() == true) goto L9;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r1;
    L9:
        if (this.a.d() == false) goto L13;
        a(r10, true);     // Catch: Throwable -> L15
        a(r12);     // Catch: Throwable -> L15
        b.put(r10.getPackageName() + r12.uniqueCode(), this);     // Catch: Throwable -> L15
        Map<String, String> r15 = this.a.a(r10, r11, r12, r13, r14);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r15;
    L15:
        th = move-exception;
        throw th;
    }

    public void a(Context r5, boolean r6) {
        String[] r0 = AssetsUtil.list(r5, GrsApp.getInstance().getBrand(""));
        if (r0 != null) goto L5;
        List<String> r1 = new ArrayList();
    L6:
        String r2 = GrsApp.getInstance().getAppConfigName();
        Logger.i("LocalManagerProxy", "appConfigName is" + r2);
        this.a = new d(false, r6);
        if (r1.contains("grs_app_global_route_config.json") == false) goto L9;
    L10:
        this.a = new d(r5, r2, r6);
    L12:
        if (this.a.e() == false) goto L14;
    L16:
        this.a.a(r5, r1);
        return;
    L14:
        if (r1.contains("grs_sdk_global_route_config.json") == false) goto L16;
        this.a = new c(r5, r6);
        goto L16
    L9:
        if (TextUtils.isEmpty(r2) == true) goto L12;
    L5:
        r1 = Arrays.asList(r0);
        goto L6
    }

    public void a(GrsBaseInfo r2) {
        this.a.a(r2);
    }

    public Set<String> b() {
        return this.a.c();
    }
}
