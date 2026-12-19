package com.apm.insight.k;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.Npth;
import com.apm.insight.l.q;
import com.apm.insight.runtime.o;
import com.apm.insight.runtime.p;
import com.apm.insight.runtime.u;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final ConcurrentHashMap<Object, ConcurrentLinkedQueue<com.apm.insight.entity.c>> a = null;
    private static final HashMap<Object, HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> b = null;
    private static volatile g c;
    private final u d;
    private volatile boolean e;
    private Runnable f;

    static {
        a = new ConcurrentHashMap();
        b = new HashMap();
    }

    private g() {
        this.f = new AnonymousClass1(this);
        this.d = p.b();
    }

    public static g a() {
        if (c != null) goto L15;
        monitor-enter(g.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new g();     // Catch: Throwable -> L11
    L9:
        monitor-exit(g.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    static /* synthetic */ Runnable a(g r0) {
        return r0.f;
    }

    public static void a(@NonNull com.apm.insight.entity.c r1) {
        a(com.apm.insight.h.a(), r1);
    }

    public static void a(@Nullable final Object r4, @NonNull final com.apm.insight.entity.c r5) {
        Handler r0 = p.b().a();
        if (r0 != null) goto L5;
    L28:
        p.b().a(new AnonymousClass2(r4, r5));
        return;
    L5:
        if (r0.getLooper() != Looper.myLooper()) goto L28;
        if (r4 != null) goto L10;
        r4 = com.apm.insight.h.a();
    L10:
        if (o.e() == true) goto L14;
        q.a("EventUploadQueue", "enqueue before init.");
        c(r4, r5);
        return;
    L14:
        if (com.apm.insight.runtime.a.a(r4) == true) goto L16;
        a.b();
    L16:
        f();
        String r1 = null;
        r1 = r5.h().getString("log_type");     // Catch: JSONException -> L19
    L22:
        if (TextUtils.isEmpty(r1) == false) goto L24;
    L26:
        q.a("EventUploadQueue", "logType " + r1 + " not sampled");
        return;
    L24:
        if (com.apm.insight.runtime.a.a(r4, r1) == false) goto L26;
        q.a("EventUploadQueue", "logType " + r1 + " enqueued");
        b(r4, r5);
        return;
    L19:
        e = move-exception;
        e.printStackTrace();
        goto L22
    }

    static /* synthetic */ u b(g r0) {
        return r0.d;
    }

    private static void b(Object r2, com.apm.insight.entity.c r3) {
        monitor-enter(r2);
        ConcurrentHashMap<Object, ConcurrentLinkedQueue<com.apm.insight.entity.c>> r0 = a;     // Catch: Throwable -> L15
        ConcurrentLinkedQueue<com.apm.insight.entity.c> r1 = r0.get(r2);     // Catch: Throwable -> L15
        if (r1 != null) goto L6;
        r1 = new ConcurrentLinkedQueue();     // Catch: Throwable -> L15
        r0.put(r2, r1);     // Catch: Throwable -> L15
    L6:
        monitor-exit(r2);     // Catch: Throwable -> L15
        r1.add(r3);
        int r4 = r0.size();
        if (r4 < 30) goto L10;
        boolean r5 = true;
    L11:
        q.b("[enqueue] size=" + r4);
        if (r5 == false) goto L20;
        g();
        return;
    L20:
        return;
    L10:
        r5 = false;
    L15:
        th = move-exception;
        throw th;
    }

    private static void c(Object r3, com.apm.insight.entity.c r4) {
        String r0 = r4.h().getString("log_type");     // Catch: JSONException -> L18
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> r1 = b;     // Catch: JSONException -> L18
        monitor-enter(r1);     // Catch: JSONException -> L18
        HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>> r2 = r1.get(r0);     // Catch: Throwable -> L15
        if (r2 != null) goto L7;
        r2 = new HashMap();     // Catch: Throwable -> L15
        r1.put(r3, r2);     // Catch: Throwable -> L15
    L7:
        ConcurrentLinkedQueue<com.apm.insight.entity.c> r5 = r2.get(r0);     // Catch: Throwable -> L15
        if (r5 != null) goto L10;
        r5 = new ConcurrentLinkedQueue();     // Catch: Throwable -> L15
        r2.put(r0, r5);     // Catch: Throwable -> L15
    L10:
        monitor-exit(r1);     // Catch: Throwable -> L15
        r5.add(r4);     // Catch: JSONException -> L18
        if (r5.size() <= 100) goto L24;
        r5.poll();     // Catch: JSONException -> L18
        return;
    L24:
        return;
    L15:
        th = move-exception;
        throw th;     // Catch: JSONException -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
    }

    static /* synthetic */ HashMap d() {
        return b;
    }

    static /* synthetic */ void e() {
        f();
    }

    private static void f() {
        HashMap<Object, HashMap<String, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> r0 = b;
        monitor-enter(r0);
        HashMap r1 = new HashMap(r0);     // Catch: Throwable -> L32
        r0.clear();     // Catch: Throwable -> L32
        monitor-exit(r0);     // Catch: Throwable -> L32
        if (com.apm.insight.runtime.a.b() == true) goto L10;
        q.a("EventUploadQueue", "ApmConfig not inited, clear cache.");
        return;
    L10:
        Iterator r2 = r1.entrySet().iterator();
    L12:
        if (r2.hasNext() == false) goto L31;
        Map.Entry r3 = (Map.Entry) r2.next();
        Iterator r4 = ((HashMap) r3.getValue()).entrySet().iterator();
    L15:
        if (r4.hasNext() == false) goto L12;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = (String) r5.getKey();
        ConcurrentLinkedQueue r7 = (ConcurrentLinkedQueue) r5.getValue();
        if (r7 == null) goto L30;
        if (com.apm.insight.runtime.a.b() == false) goto L24;
        if (com.apm.insight.runtime.a.a(r3.getKey(), r6) == false) goto L30;
    L24:
        if (r7.isEmpty() == true) goto L15;
        com.apm.insight.entity.c r8 = (com.apm.insight.entity.c) r7.poll();     // Catch: Throwable -> L29
        if (r8 == null) goto L15;
        b(r3.getKey(), r8);     // Catch: Throwable -> L29
    L30:
        q.a("EventUploadQueue", "logType " + r6 + " not sampled");
        goto L15
    L31:
        return;
    L32:
        th = move-exception;
        throw th;
    }

    private static void g() {
        if (o.e() == true) goto L5;
        return;
    L5:
        if (Npth.isStopUpload() == true) goto L13;
        p.b().a(new AnonymousClass3());     // Catch: Throwable -> L9
        return;
    L14:
        return;
    }

    public void b() {
        if (a.isEmpty() == false) goto L5;
        this.d.a(this.f, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        return;
    L5:
        this.d.a(this.f);
    }

    public void c() {
        u r0 = this.d;
        monitor-enter(r0);
    L35:
        th = move-exception;
        throw th;
    L5:
        if (this.e == false) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L35
        return;
    L8:
        this.e = true;     // Catch: Throwable -> L35
        monitor-exit(r0);     // Catch: Throwable -> L35
        LinkedList r1 = new LinkedList();
        Iterator<Map.Entry<Object, ConcurrentLinkedQueue<com.apm.insight.entity.c>>> r2 = a.entrySet().iterator();
    L12:
        if (r2.hasNext() == false) goto L33;
        Map.Entry<Object, ConcurrentLinkedQueue<com.apm.insight.entity.c>> r3 = r2.next();
        ConcurrentLinkedQueue<com.apm.insight.entity.c> r4 = r3.getValue();
        Object r5 = r3.getKey();
    L15:
        if (r4.isEmpty() == true) goto L12;
        int r6 = 0;
    L18:
        if (r6 >= 30) goto L24;
        if (r4.isEmpty() == true) goto L24;
        r1.add(r4.poll());     // Catch: Throwable -> L31
        r6 = r6 + 1;     // Catch: Throwable -> L31
    L31:
        th = move-exception;
        q.b(th);
    L24:
        if (r1.isEmpty() == true) goto L12;
        com.apm.insight.entity.a r7 = com.apm.insight.runtime.a.f.a().a(r1, com.apm.insight.entity.b.a(r5));     // Catch: Throwable -> L31
        if (r7 == null) goto L29;
        q.a("upload events");     // Catch: Throwable -> L31
        d.a().a(r7.h());     // Catch: Throwable -> L31
    L29:
        r1.clear();     // Catch: Throwable -> L31
        goto L15
    L33:
        this.e = false;
    }
}
