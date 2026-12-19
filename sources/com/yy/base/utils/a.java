package com.yy.base.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static final com.yy.base.utils.packerng.a a = null;
    private static String b;
    private static boolean c;
    private static int d;

    /* JADX INFO: renamed from: com.yy.base.utils.a$a, reason: collision with other inner class name */
    class RunnableC0844a implements Runnable {
        RunnableC0844a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.l("AppMetaDataUtil", "getMarket=%s", new Object[]{a.a()});
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = a.c(com.yy.base.g.b);
            if (p1.E(r0) == true) goto L6;
            a.b(r0);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ Exception a;

        c(Exception r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.c("AppMetaDataUtil", "getFromSp", this.a, new Object[0]);
        }
    }

    class d implements Runnable {
        final /* synthetic */ Exception a;

        d(Exception r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.logger.m.c("AppMetaDataUtil", "putToSp", this.a, new Object[0]);
        }
    }

    static {
        a = com.yy.base.utils.packerng.b.a;
        d = -1;
    }

    static /* synthetic */ String a() {
        return b;
    }

    static /* synthetic */ String b(String r0) {
        b = r0;
        return r0;
    }

    static /* synthetic */ String c(Context r0) {
        return f(r0);
    }

    public static String d(Context r1) {
        if (p1.E(b) == true) goto L7;
        return b;
    L7:
        if (e() == true) goto L9;
        String r2 = f(r1);
        if (TextUtils.isEmpty(r2) == false) goto L14;
        return "official";
    L14:
        return r2;
    L9:
        return b;
    }

    private static synchronized boolean e() {
        monitor-enter(a.class);
    L19:
        th = move-exception;
        throw th;
    L6:
        if (p1.E(b) == true) goto L23;
        monitor-exit(a.class);
        return true;
    L23:
        b = d1.o("key_channel_id");     // Catch: Exception -> L16 Throwable -> L19
        if (c == true) goto L12;
        c = true;     // Catch: Exception -> L16 Throwable -> L19
        com.yy.base.taskexecutor.u.A().execute(new b(), 10000);     // Catch: Exception -> L16 Throwable -> L19
    L12:
        boolean r1 = !p1.E(b);
    L14:
        monitor-exit(a.class);
        return r1;
    L16:
        e = move-exception;
        com.yy.base.taskexecutor.u.X(new c(e), 8000);     // Catch: Throwable -> L19
        r1 = false;
        goto L14
    }

    @Nullable
    private static String f(Context r3) {
        String r0 = null;
        if (r3 != null) goto L16;
    L11:
        com.yy.base.taskexecutor.u.X(new RunnableC0844a(), 8000);     // Catch: Exception -> L13
    L15:
        return r0;
    L13:
        e = move-exception;
        Log.e("", e.toString());
        goto L15
    L16:
        r0 = g(r3);     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r0) == false) goto L8;
        r0 = a.a(r3);     // Catch: Exception -> L13
    L8:
        if (TextUtils.isEmpty(r0) == false) goto L10;
        r0 = "official";
    L10:
        b = r0;     // Catch: Exception -> L13
        h();     // Catch: Exception -> L13
        goto L11
    }

    private static String g(Context r3) {
        return r3.getPackageManager().getApplicationInfo(r3.getPackageName(), TJ.FLAG_FORCESSE3).metaData.getString("channel", "");
    L5:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    private static synchronized void h() {
        monitor-enter(a.class);
        d1.y("key_channel_id", b);     // Catch: Throwable -> L6 Exception -> L8
    L10:
        monitor-exit(a.class);
        return;
    L8:
        e = move-exception;
        com.yy.base.taskexecutor.u.X(new d(e), 8000);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }
}
