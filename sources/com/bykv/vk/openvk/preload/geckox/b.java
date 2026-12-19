package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.yy.base.taskexecutor.hook.g;
import java.io.File;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private static IThreadPoolCallback q;
    private static ThreadPoolExecutor r;
    public final Context a;
    final com.bykv.vk.openvk.preload.geckox.i.a b;
    public final IStatisticMonitor c;
    public final INetWork d;
    public final List<String> e;
    public final List<String> f;
    final com.bykv.vk.openvk.preload.geckox.a.a.a g;
    public final Long h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final File n;
    public final boolean o;
    public JSONObject p;

    public static class a {
        INetWork a;
        List<String> b;
        List<String> c;
        Context d;
        com.bykv.vk.openvk.preload.geckox.i.a e;
        IStatisticMonitor f;
        boolean g;
        com.bykv.vk.openvk.preload.geckox.a.a.a h;
        Long i;
        String j;
        String k;
        String l;
        File m;
        String n;
        String o;

        public a(Context r2) {
            this.g = true;
            this.d = r2.getApplicationContext();
        }
    }

    private b(a r7) {
        Context r0 = r7.d;
        this.a = r0;
        if (r0 == null) goto L30;
        List<String> r1 = r7.b;
        this.e = r1;
        this.f = r7.c;
        this.b = r7.e;
        this.g = r7.h;
        Long r2 = r7.i;
        this.h = r2;
        if (TextUtils.isEmpty(r7.j) == false) goto L7;
        String r3 = com.bykv.vk.openvk.preload.geckox.utils.a.a(r0);
    L8:
        this.i = r3;
        String r4 = r7.k;
        this.j = r4;
        this.l = r7.n;
        this.m = r7.o;
        File r5 = r7.m;
        if (r5 != null) goto L11;
        r5 = new File(r0.getFilesDir(), "gecko_offline_res_x");
    L11:
        this.n = r5;
        String r6 = r7.l;
        this.k = r6;
        if (TextUtils.isEmpty(r6) == true) goto L28;
        if (r1 == null) goto L26;
        if (r1.isEmpty() == true) goto L26;
        if (r2 == null) goto L24;
        if (TextUtils.isEmpty(r4) == true) goto L22;
        this.d = r7.a;
        this.c = r7.f;
        this.o = r7.g;
        return;
    L22:
        throw new IllegalArgumentException("deviceId key empty");
    L24:
        throw new IllegalArgumentException("appId == null");
    L26:
        throw new IllegalArgumentException("access key empty");
    L28:
        throw new IllegalArgumentException("host == null");
    L7:
        r3 = r7.j;
        goto L8
    L30:
        throw new IllegalArgumentException("context == null");
    }

    /* synthetic */ b(a r1, byte r2) {
        this(r1);
    }

    public static Executor a() {
        return c();
    }

    public static void a(IThreadPoolCallback r0) {
        q = r0;
    }

    public static Executor b() {
        return c();
    }

    public static ExecutorService c() {
        IThreadPoolCallback r0 = q;
        if (r0 == null) goto L5;
        ExecutorService r1 = r0.getThreadPool();
    L6:
        if (r1 == null) goto L9;
        return r1;
    L9:
        if (r != null) goto L21;
        monitor-enter(b.class);
    L17:
        th = move-exception;
        throw th;
    L13:
        if (r != null) goto L15;
        g r2 = new g(2, 2, 20, TimeUnit.SECONDS, new LinkedBlockingQueue(), "\u200bcom.bykv.vk.openvk.preload.geckox.b", "com.bykv.vk.openvk.preload.geckox.b#c");     // Catch: Throwable -> L17
        r = r2;     // Catch: Throwable -> L17
        r2.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L17
    L15:
        monitor-exit(b.class);     // Catch: Throwable -> L17
    L21:
        return r;
    L5:
        r1 = null;
        goto L6
    }
}
