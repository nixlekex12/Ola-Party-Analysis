package com.huawei.hms.framework.network.grs.g;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String n = "c";
    private final GrsBaseInfo a;
    private final Context b;
    private final com.huawei.hms.framework.network.grs.e.a c;
    private d d;
    private final Map<String, Future<d>> e;
    private final List<d> f;
    private final JSONArray g;
    private final List<String> h;
    private final List<String> i;
    private final com.huawei.hms.framework.network.grs.g.k.c j;
    private com.huawei.hms.framework.network.grs.g.k.d k;
    private String l;
    private long m;

    class a implements Callable<d> {
        final /* synthetic */ ExecutorService a;
        final /* synthetic */ String b;
        final /* synthetic */ com.huawei.hms.framework.network.grs.e.c c;
        final /* synthetic */ c d;

        a(c r1, ExecutorService r2, String r3, com.huawei.hms.framework.network.grs.e.c r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public d call() {
            return c.a(this.d, this.a, this.b, this.c);
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ d call() {
            return call();
        }
    }

    public c(com.huawei.hms.framework.network.grs.g.k.c r3, com.huawei.hms.framework.network.grs.e.a r4) {
        this.e = new ConcurrentHashMap(16);
        this.f = new CopyOnWriteArrayList();
        this.g = new JSONArray();
        this.h = new CopyOnWriteArrayList();
        this.i = new CopyOnWriteArrayList();
        this.l = "";
        this.m = 1;
        this.j = r3;
        this.a = r3.b();
        this.b = r3.a();
        this.c = r4;
        c();
        d();
    }

    static /* synthetic */ d a(c r0, ExecutorService r1, String r2, com.huawei.hms.framework.network.grs.e.c r3) {
        return r0.b(r1, r2, r3);
    }

    private d a(ExecutorService r17, List<String> r18, String r19, com.huawei.hms.framework.network.grs.e.c r20) {
        d r11 = null;
        int r12 = 0;
    L4:
        if (r12 >= r18.size()) goto L35;
        String r0 = r18.get(r12);
        boolean r14 = true;
        if (TextUtils.isEmpty(r0) == true) goto L30;
        Future<d> r1 = r17.submit(new com.huawei.hms.framework.network.grs.g.a(r0, r12, this, this.b, r19, this.a, r20).g());
        this.e.put(r0, r1);
        d r2 = r1.get(this.m, TimeUnit.SECONDS);     // Catch: TimeoutException -> L36 InterruptedException -> L24 ExecutionException -> L26 CancellationException -> L37
        if (r2 != null) goto L40;
    L22:
        r11 = r2;
        goto L30
    L40:
        if (r2.o() == false) goto L13;
    L14:
        Logger.i(n, "grs request return body is not null and is OK.");     // Catch: TimeoutException -> L16 InterruptedException -> L17 ExecutionException -> L19 CancellationException -> L21
        r11 = r2;
    L31:
        if (r14 == true) goto L32;
        r12 = r12 + 1;
        goto L4
    L32:
        Logger.v(n, "needBreak is true so need break current circulation");
        goto L35
    L13:
        if (r2.m() == false) goto L22;
    L17:
        e = e;
        r11 = r2;
    L25:
        Logger.w(n, "the current thread was interrupted while waiting", e);
    L21:
        r11 = r2;
    L19:
        e = e;
        r11 = r2;
    L27:
        Logger.w(n, "the computation threw an ExecutionException", e);
    L16:
        r11 = r2;
        goto L23
    L24:
        e = e;
    L26:
        e = e;
    L28:
        Logger.i(n, "{requestServer} the computation was cancelled");
    L23:
        Logger.w(n, "the wait timed out");
    L30:
        r14 = false;
    L35:
        return b(r11);
    }

    private void a(String r4, String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r5);
        r0.append(r4);
        String r6 = this.a.getGrsReqParamJoint(false, false, e(), this.b);
        if (TextUtils.isEmpty(r6) == true) goto L5;
        r0.append("?");
        r0.append(r6);
    L5:
        this.i.add(r0.toString());
    }

    private d b(d r7) {
        Iterator<Map.Entry<String, Future<d>>> r0 = this.e.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L22;
        Map.Entry<String, Future<d>> r1 = r0.next();
        if (r7 != null) goto L8;
    L23:
    L12:
        r7 = r1.getValue().get(40000, TimeUnit.MILLISECONDS);     // Catch: TimeoutException -> L13 InterruptedException -> L16 ExecutionException -> L18 CancellationException -> L21
    L16:
        e = e;
        String r2 = n;
        String r3 = "{checkResponse} when check result, find InterruptedException, check others";
    L20:
        Logger.w(r2, r3, e);
    L21:
        Logger.i(n, "{checkResponse} when check result, find CancellationException, check others");
    L18:
        e = e;
        r2 = n;
        r3 = "{checkResponse} when check result, find ExecutionException, check others";
    L13:
        Logger.w(n, "{checkResponse} when check result, find TimeoutException, cancel current request task");
        if (r1.getValue().isCancelled() == true) goto L4;
        r1.getValue().cancel(true);
        goto L4
    L8:
        if (r7.o() == true) goto L22;
        if (r7.m() == false) goto L23;
    L22:
        return r7;
    }

    private d b(ExecutorService r9, String r10, com.huawei.hms.framework.network.grs.e.c r11) {
        long r0 = SystemClock.elapsedRealtime();
        d r2 = a(r9, this.i, r10, r11);
        if (r2 != null) goto L5;
        int r4 = 0;
    L6:
        String r5 = n;
        Logger.v(r5, "use 2.0 interface return http's code is：{%s}", new Object[]{Integer.valueOf(r4)});
        if (r4 == 404) goto L11;
        if (r4 == 401) goto L11;
    L17:
        e.a(new ArrayList(this.f), SystemClock.elapsedRealtime() - r0, this.g, this.b);
        this.f.clear();
        return r2;
    L11:
        if (TextUtils.isEmpty(e()) == true) goto L13;
    L16:
        this.e.clear();
        Logger.i(r5, "this env has not deploy new interface,so use old interface.");
        r2 = a(r9, this.h, r10, r11);
        goto L17
    L13:
        if (TextUtils.isEmpty(this.a.getAppName()) == false) goto L16;
        Logger.i(r5, "request grs server use 1.0 API must set appName,please check.");
        return null;
    L5:
        r4 = r2.b();
        goto L6
    }

    private void b(String r5, String r6) {
        if (TextUtils.isEmpty(this.a.getAppName()) == true) goto L5;
    L7:
        StringBuilder r0 = new StringBuilder();
        r0.append(r6);
        Locale r7 = Locale.ROOT;
        Object[] r1 = new Object[1];
        if (TextUtils.isEmpty(e()) == false) goto L10;
        String r2 = this.a.getAppName();
    L11:
        r1[0] = r2;
        r0.append(String.format(r7, r5, r1));
        String r8 = this.a.getGrsReqParamJoint(false, false, "1.0", this.b);
        if (TextUtils.isEmpty(r8) == true) goto L14;
        r0.append("?");
        r0.append(r8);
    L14:
        String r9 = r0.toString();
        this.h.add(r9);
        return;
    L10:
        r2 = e();
        goto L11
    L5:
        if (TextUtils.isEmpty(e()) == false) goto L7;
    }

    private void c() {
        com.huawei.hms.framework.network.grs.g.k.d r0 = com.huawei.hms.framework.network.grs.g.j.a.a(this.b);
        if (r0 != null) goto L6;
        Logger.w(n, "g*s***_se****er_conf*** maybe has a big error");
        return;
    L6:
        a(r0);
        List<String> r1 = r0.a();
        if (r1 != null) goto L9;
    L26:
        Logger.v(n, "maybe grs_base_url config with [],please check.");
        return;
    L9:
        if (r1.size() <= 0) goto L26;
        if (r1.size() > 10) goto L25;
        String r2 = r0.c();
        String r3 = r0.b();
        if (r1.size() <= 0) goto L22;
        Iterator<String> r4 = r1.iterator();
    L17:
        if (r4.hasNext() == false) goto L22;
        String r5 = r4.next();
        if (r5.startsWith("https://") == false) goto L20;
        b(r2, r5);
        a(r3, r5);
        goto L17
    L20:
        Logger.w(n, "grs server just support https scheme url,please check.");
    L22:
        Logger.v(n, "request to GRS server url is{%s} and {%s}", new Object[]{this.h, this.i});
        return;
    L25:
        throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
    }

    private void d() {
        String r0 = this.a.getGrsParasKey(true, true, this.b);
        this.l = this.c.a().a(r0 + "ETag", "");
    }

    private String e() {
        com.huawei.hms.framework.network.grs.f.b r0 = com.huawei.hms.framework.network.grs.f.b.a(this.b.getPackageName(), this.a);
        if (r0 == null) goto L5;
        com.huawei.hms.framework.network.grs.local.model.a r1 = r0.a();
    L6:
        if (r1 == null) goto L8;
        String r2 = r1.b();
        Logger.v(n, "get appName from local assets is{%s}", new Object[]{r2});
        return r2;
    L8:
        return "";
    L5:
        r1 = null;
        goto L6
    }

    public d a(ExecutorService r4, String r5, com.huawei.hms.framework.network.grs.e.c r6) {
        if (this.h.isEmpty() == true) goto L5;
    L23:
        com.huawei.hms.framework.network.grs.g.k.d r0 = b();     // Catch: Exception -> L13 TimeoutException -> L15 InterruptedException -> L16 ExecutionException -> L18 CancellationException -> L21
        if (r0 == null) goto L10;
        int r1 = r0.d();     // Catch: Exception -> L13 TimeoutException -> L15 InterruptedException -> L16 ExecutionException -> L18 CancellationException -> L21
    L11:
    L25:
        return (d) r4.submit(new a(this, r4, r5, r6)).get(r1, TimeUnit.SECONDS);
    L10:
        r1 = 10;
    L16:
        e = e;
        String r7 = n;
        String r8 = "{submitExcutorTaskWithTimeout} the current thread was interrupted while waiting";
    L20:
        Logger.w(r7, r8, e);
        return null;
    L21:
        Logger.i(n, "{submitExcutorTaskWithTimeout} the computation was cancelled");
        return null;
    L18:
        e = e;
        r7 = n;
        r8 = "{submitExcutorTaskWithTimeout} the computation threw an ExecutionException";
    L15:
        Logger.w(n, "{submitExcutorTaskWithTimeout} the wait timed out");
        return null;
    L13:
        e = e;
        r7 = n;
        r8 = "{submitExcutorTaskWithTimeout} catch Exception";
        goto L20
    L5:
        if (this.i.isEmpty() == false) goto L23;
        return null;
    }

    public String a() {
        return this.l;
    }

    public synchronized void a(d r7) {
        monitor-enter(this);
        this.f.add(r7);     // Catch: Throwable -> L38
        d r0 = this.d;     // Catch: Throwable -> L38
        if (r0 == null) goto L13;
        if (r0.o() == false) goto L8;
    L9:
        Logger.v(n, "grsResponseResult is ok");     // Catch: Throwable -> L38
        monitor-exit(this);
        return;
    L8:
        if (this.d.m() == true) goto L9;
    L13:
        if (r7.n() == false) goto L18;
        Logger.i(n, "GRS server open 503 limiting strategy.");     // Catch: Throwable -> L38
        com.huawei.hms.framework.network.grs.h.d.a(this.a.getGrsParasKey(true, true, this.b), new com.huawei.hms.framework.network.grs.h.d.a(r7.k(), SystemClock.elapsedRealtime()));     // Catch: Throwable -> L38
        monitor-exit(this);
        return;
    L18:
        if (r7.m() == false) goto L21;
        Logger.i(n, "GRS server open 304 Not Modified.");     // Catch: Throwable -> L38
    L21:
        if (r7.o() == false) goto L23;
    L27:
        this.d = r7;     // Catch: Throwable -> L38
        this.c.a(this.a, r7, this.b, this.j);     // Catch: Throwable -> L38
        Iterator<Map.Entry<String, Future<d>>> r1 = this.e.entrySet().iterator();     // Catch: Throwable -> L38
    L29:
        if (r1.hasNext() == false) goto L36;
        Map.Entry<String, Future<d>> r2 = r1.next();     // Catch: Throwable -> L38
        if (r2.getKey().equals(r7.l()) == true) goto L29;
        if (r2.getValue().isCancelled() == true) goto L29;
        Logger.i(n, "future cancel");     // Catch: Throwable -> L38
        r2.getValue().cancel(true);     // Catch: Throwable -> L38
        goto L29
    L36:
        monitor-exit(this);
        return;
    L23:
        if (r7.m() == true) goto L27;
        Logger.v(n, "grsResponseResult has exception so need return");     // Catch: Throwable -> L38
        monitor-exit(this);
        return;
    L38:
        th = move-exception;
        throw th;
    }

    public void a(com.huawei.hms.framework.network.grs.g.k.d r1) {
        this.k = r1;
    }

    public com.huawei.hms.framework.network.grs.g.k.d b() {
        return this.k;
    }
}
