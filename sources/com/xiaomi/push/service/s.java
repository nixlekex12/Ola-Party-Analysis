package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class s {
    private static s a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f779a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<String> f780a;
    private final List<String> b;
    private final List<String> c;

    static {
    }

    private s(Context r9) {
        this.f780a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        Context r0 = r9.getApplicationContext();
        this.f779a = r0;
        if (r0 != null) goto L5;
        this.f779a = r9;
    L5:
        int r1 = 0;
        SharedPreferences r10 = this.f779a.getSharedPreferences("mipush_app_info", 0);
        String[] r2 = r10.getString("unregistered_pkg_names", "").split(",");
        int r4 = r2.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L11;
        String r6 = r2[r5];
        if (TextUtils.isEmpty(r6) == false) goto L10;
        this.f780a.add(r6);
    L10:
        r5 = r5 + 1;
        goto L6
    L11:
        String[] r3 = r10.getString("disable_push_pkg_names", "").split(",");
        int r7 = r3.length;
        int r8 = 0;
    L12:
        if (r8 >= r7) goto L17;
        String r11 = r3[r8];
        if (TextUtils.isEmpty(r11) == true) goto L16;
        this.b.add(r11);
    L16:
        r8 = r8 + 1;
        goto L12
    L17:
        String[] r12 = r10.getString("disable_push_pkg_names_cache", "").split(",");
        int r13 = r12.length;
    L18:
        if (r1 >= r13) goto L23;
        String r14 = r12[r1];
        if (TextUtils.isEmpty(r14) == true) goto L22;
        this.c.add(r14);
    L22:
        r1 = r1 + 1;
        goto L18
    }

    public static s a(Context r1) {
        if (a != null) goto L6;
        a = new s(r1);
    L6:
        return a;
    }

    public void a(String r5) {
        List<String> r0 = this.f780a;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f780a.contains(r5) == true) goto L7;
        this.f780a.add(r5);     // Catch: Throwable -> L9
        String r6 = com.xiaomi.push.ad.a(this.f780a, ",");     // Catch: Throwable -> L9
        this.f779a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", r6).commit();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m698a(String r3) {
        List<String> r0 = this.f780a;
        monitor-enter(r0);
        boolean r4 = this.f780a.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void b(String r5) {
        List<String> r0 = this.b;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.b.contains(r5) == true) goto L7;
        this.b.add(r5);     // Catch: Throwable -> L9
        String r6 = com.xiaomi.push.ad.a(this.b, ",");     // Catch: Throwable -> L9
        this.f779a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", r6).commit();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m699b(String r3) {
        List<String> r0 = this.b;
        monitor-enter(r0);
        boolean r4 = this.b.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void c(String r5) {
        List<String> r0 = this.c;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.c.contains(r5) == true) goto L7;
        this.c.add(r5);     // Catch: Throwable -> L9
        String r6 = com.xiaomi.push.ad.a(this.c, ",");     // Catch: Throwable -> L9
        this.f779a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", r6).commit();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m700c(String r3) {
        List<String> r0 = this.c;
        monitor-enter(r0);
        boolean r4 = this.c.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void d(String r5) {
        List<String> r0 = this.f780a;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.f780a.contains(r5) == false) goto L7;
        this.f780a.remove(r5);     // Catch: Throwable -> L9
        String r6 = com.xiaomi.push.ad.a(this.f780a, ",");     // Catch: Throwable -> L9
        this.f779a.getSharedPreferences("mipush_app_info", 0).edit().putString("unregistered_pkg_names", r6).commit();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public void e(String r5) {
        List<String> r0 = this.b;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.b.contains(r5) == false) goto L7;
        this.b.remove(r5);     // Catch: Throwable -> L9
        String r6 = com.xiaomi.push.ad.a(this.b, ",");     // Catch: Throwable -> L9
        this.f779a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names", r6).commit();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }

    public void f(String r5) {
        List<String> r0 = this.c;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.c.contains(r5) == false) goto L7;
        this.c.remove(r5);     // Catch: Throwable -> L9
        String r6 = com.xiaomi.push.ad.a(this.c, ",");     // Catch: Throwable -> L9
        this.f779a.getSharedPreferences("mipush_app_info", 0).edit().putString("disable_push_pkg_names_cache", r6).commit();     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }
}
