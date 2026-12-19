package com.yy.base.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class t0 {
    private static final Map<String, String> a = null;
    private static String b;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ b b;

        a(String r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = "";
            r0 = com.yy.base.b.a().getPackageManager().getPackageInfo(this.a, 0).versionName;     // Catch: PackageManager.NameNotFoundException -> L5
            t0.a().put(this.a, r0);     // Catch: PackageManager.NameNotFoundException -> L5
        L7:
            b r1 = this.b;
            if (r1 == null) goto L13;
            r1.a(r0);
            return;
        L13:
            return;
        L5:
            e = move-exception;
            com.yy.base.a.c("PackageUtils", "[getPackageVersion]", new Object[]{e});
            goto L7
        }
    }

    public interface b {
        void a(String r1);
    }

    static {
        a = new HashMap();
        b = "";
    }

    static /* bridge */ /* synthetic */ Map a() {
        return a;
    }

    public static String b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return "";
    L5:
        Map<String, String> r0 = a;
        if (r0.containsKey(r3) == true) goto L10;
        c(r3, null);
        return "";
    L10:
        return r0.get(r3);
    }

    public static void c(String r1, b r2) {
        if (TextUtils.isEmpty(r1) == false) goto L7;
        if (r2 == null) goto L9;
        r2.a("");
        return;
    L9:
        return;
    L7:
        com.yy.base.f.e(new a(r1, r2));
    }

    @Deprecated
    public static boolean d(Context r0, String r1) {
        return e(r1);
    }

    public static boolean e(String r3) {
        boolean r0 = true;
        if (com.yy.base.b.a().getPackageManager().getPackageInfo(r3, 0) != null) goto L12;
        r0 = false;
    L12:
        return r0;
    L8:
        com.yy.base.a.c("PackageUtils", "can not find package: %s", new Object[]{r3});
        return false;
    }
}
