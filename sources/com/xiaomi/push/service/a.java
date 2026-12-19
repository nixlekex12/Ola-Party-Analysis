package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static volatile a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f661a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Object f662a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final String f663a;
    private final Object b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final String f664b;
    private final String c;
    private final String d;
    private volatile String e;
    private volatile String f;

    public a(Context r2) {
        this.f662a = new Object();
        this.b = new Object();
        this.f663a = "mipush_region";
        this.f664b = "mipush_country_code";
        this.c = "mipush_region.lock";
        this.d = "mipush_country_code.lock";
        this.f661a = r2;
    }

    public static a a(Context r2) {
        if (a != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (a != null) goto L9;
        a = new a(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return a;
    }

    private String a(Context r4, String r5, String r6, Object r7) {
        File r0 = new File(r4.getFilesDir(), r5);
        FileLock r2 = null;
        if (r0.exists() == true) goto L6;
        com.xiaomi.channel.commonutils.logger.b.m189a("No ready file to get data from " + r5);
        return null;
    L6:
        monitor-enter(r7);
        File r8 = new File(r4.getFilesDir(), r6);     // Catch: Throwable -> L26 Exception -> L28
        com.xiaomi.push.h.m580a(r8);     // Catch: Throwable -> L26 Exception -> L28
        RandomAccessFile r9 = new RandomAccessFile(r8, "rw");     // Catch: Throwable -> L26 Exception -> L28
    L66:
        FileLock r10 = r9.getChannel().lock();     // Catch: Throwable -> L22 Exception -> L24
        String r11 = com.xiaomi.push.h.a(r0);     // Catch: Exception -> L20 Throwable -> L41
        if (r10 != null) goto L12;
    L17:
        com.xiaomi.push.h.a(r9);     // Catch: Throwable -> L52
        monitor-exit(r7);     // Catch: Throwable -> L52
        return r11;
    L12:
        if (r10.isValid() == false) goto L17;
        r10.release();     // Catch: IOException -> L15 Throwable -> L52
    L15:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L52
    L20:
        e = e;
    L30:
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L41
        if (r10 != null) goto L33;
    L38:
        com.xiaomi.push.h.a(r9);     // Catch: Throwable -> L52
        monitor-exit(r7);     // Catch: Throwable -> L52
        return null;
    L33:
        if (r10.isValid() == false) goto L38;
        r10.release();     // Catch: IOException -> L36 Throwable -> L52
    L36:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L52
    L41:
        th = th;
        r2 = r10;
    L43:
        if (r2 != null) goto L45;
    L50:
        com.xiaomi.push.h.a(r9);     // Catch: Throwable -> L52
        throw th;     // Catch: Throwable -> L52
    L45:
        if (r2.isValid() == false) goto L50;
        r2.release();     // Catch: IOException -> L48 Throwable -> L52
    L48:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L52
        goto L50
    L24:
        e = e;
        r10 = null;
    L22:
        th = th;
    L52:
        th = move-exception;
        throw th;
    L28:
        e = e;
        r9 = null;
        r10 = null;
    L26:
        th = th;
        r9 = null;
        goto L43
    }

    private void a(Context r4, String r5, String r6, String r7, Object r8) {
        monitor-enter(r8);
        FileLock r0 = null;
        File r1 = new File(r4.getFilesDir(), r7);     // Catch: Throwable -> L17 Exception -> L19
        com.xiaomi.push.h.m580a(r1);     // Catch: Throwable -> L17 Exception -> L19
        RandomAccessFile r9 = new RandomAccessFile(r1, "rw");     // Catch: Throwable -> L17 Exception -> L19
        r0 = r9.getChannel().lock();     // Catch: Exception -> L15 Throwable -> L33
        com.xiaomi.push.h.a(new File(r4.getFilesDir(), r6), r5);     // Catch: Exception -> L15 Throwable -> L33
        if (r0 != null) goto L8;
    L13:
        com.xiaomi.push.h.a(r9);     // Catch: Throwable -> L31
        monitor-exit(r8);     // Catch: Throwable -> L31
        return;
    L8:
        if (r0.isValid() == false) goto L13;
        r0.release();     // Catch: IOException -> L11 Throwable -> L31
    L11:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L31
    L15:
        e = e;
    L21:
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L33
        if (r0 == null) goto L13;
        if (r0.isValid() == false) goto L13;
        r0.release();     // Catch: IOException -> L27 Throwable -> L31
    L27:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L31
    L33:
        th = th;
    L34:
        if (r0 != null) goto L36;
    L41:
        com.xiaomi.push.h.a(r9);     // Catch: Throwable -> L31
        throw th;     // Catch: Throwable -> L31
    L36:
        if (r0.isValid() == false) goto L41;
        r0.release();     // Catch: Throwable -> L31 IOException -> L39
    L39:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);     // Catch: Throwable -> L31
        goto L41
    L31:
        th = move-exception;
        throw th;
    L19:
        e = e;
        r9 = null;
    L17:
        th = th;
        r9 = null;
        goto L34
    }

    public String a() {
        if (TextUtils.isEmpty(this.e) == false) goto L6;
        this.e = a(this.f661a, "mipush_region", "mipush_region.lock", this.f662a);
    L6:
        return this.e;
    }

    public void a(String r8) {
        if (TextUtils.equals(r8, this.e) == true) goto L6;
        this.e = r8;
        a(this.f661a, this.e, "mipush_region", "mipush_region.lock", this.f662a);
        return;
    }

    public String b() {
        if (TextUtils.isEmpty(this.f) == false) goto L6;
        this.f = a(this.f661a, "mipush_country_code", "mipush_country_code.lock", this.b);
    L6:
        return this.f;
    }

    public void b(String r8) {
        if (TextUtils.equals(r8, this.f) == true) goto L6;
        this.f = r8;
        a(this.f661a, this.f, "mipush_country_code", "mipush_country_code.lock", this.b);
        return;
    }
}
