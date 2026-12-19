package com.huawei.hms.framework.network.grs.e;

import android.content.Context;
import android.content.pm.PackageManager;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.PLSharedPreferences;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String b = "c";
    private static final Map<String, PLSharedPreferences> c = null;
    private final PLSharedPreferences a;

    static {
        c = new ConcurrentHashMap(16);
    }

    public c(Context r5, String r6) {
        String r0 = r5.getPackageName();
        Logger.d(b, "get pkgname from context is{%s}", new Object[]{r0});
        Map<String, PLSharedPreferences> r1 = c;
        if (r1.containsKey(r6 + r0) == false) goto L5;
        this.a = r1.get(r6 + r0);
    L6:
        a(r5);
        return;
    L5:
        PLSharedPreferences r2 = new PLSharedPreferences(r5, r6 + r0);
        this.a = r2;
        r1.put(r6 + r0, r2);
        goto L6
    }

    private void a(Context r6) {
        String r0 = b;
        Logger.i(r0, "ContextHolder.getAppContext() from GRS is:" + ContextHolder.getAppContext());
        if (ContextHolder.getAppContext() == null) goto L13;
        r6 = ContextHolder.getAppContext();
    L13:
        String r7 = Long.toString(r6.getPackageManager().getPackageInfo(r6.getPackageName(), 16384).versionCode);     // Catch: PackageManager.NameNotFoundException -> L11
        String r2 = a("version", "");
        if (r7.equals(r2) == true) goto L15;
        Logger.i(r0, "app version changed! old version{%s} and new version{%s}", new Object[]{r2, r7});
        b();
        b("version", r7);
        return;
    L15:
        return;
    L11:
        Logger.w(b, "get app version failed and catch NameNotFoundException");
    }

    public String a(String r3, String r4) {
        PLSharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return r4;
    L5:
        monitor-enter(r0);
        String r5 = this.a.getString(r3, r4);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return r5;
    L9:
        th = move-exception;
        throw th;
    }

    public Map<String, ?> a() {
        PLSharedPreferences r0 = this.a;
        if (r0 == null) goto L5;
        monitor-enter(r0);
        Map<String, ?> r1 = this.a.getAll();     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        throw th;
    L5:
        return new HashMap();
    }

    public void a(String r3) {
        PLSharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        monitor-enter(r0);
        this.a.remove(r3);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void b() {
        PLSharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        monitor-enter(r0);
        this.a.clear();     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public void b(String r3, String r4) {
        PLSharedPreferences r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        monitor-enter(r0);
        this.a.putString(r3, r4);     // Catch: Throwable -> L9
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
