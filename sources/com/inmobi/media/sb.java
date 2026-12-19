package com.inmobi.media;

import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class sb implements u2.e {

    @NotNull
    public static final sb a = null;

    @Nullable
    public static n7 b;

    @NotNull
    public static final AtomicBoolean c = null;

    @NotNull
    public static TelemetryConfig d;

    @NotNull
    public static CrashConfig e;

    @NotNull
    public static final ReentrantLock f = null;

    @NotNull
    public static final Function1<e2, Unit> g = null;

    @NotNull
    public static final ReferenceQueue<Object> h = null;

    @NotNull
    public static final Map<PhantomReference<Object>, Pair<String, WeakReference<l5>>> i = null;

    @NotNull
    public static final AtomicBoolean j = null;

    public static final class a extends Lambda implements Function1<e2, Unit> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public Unit invoke(e2 r9) {
            e2 r10 = r9;
            Intrinsics.checkNotNullParameter(r10, "it");
            int r0 = r10.a;
            boolean r2 = true;
            if (r0 != 1) goto L5;
        L36:
            sb r11 = sb.a;
            Iterator r3 = ((ArrayList) n5.a.a()).iterator();
        L38:
            if (r3.hasNext() == false) goto L40;
            lc r4 = (lc) r3.next();
            r4.a(i7.c, "LOGGER CRASH", Intrinsics.o("SYSTEM SHUTDOWN RECEIVED - ", Integer.valueOf(r0)));
            r4.a();
            goto L38
        L40:
            r11.c();
            sb.a.c();
        L42:
            return Unit.a;
        L5:
            if (r0 == 2) goto L36;
            switch(r0) {
                case 150: goto L8;
                case 151: goto L8;
                case 152: goto L8;
                default: goto L7;
            };
        L7:
            Intrinsics.o("unwanted event received - ", Integer.valueOf(r0));
            goto L42
        L8:
            Map<String, Object> r1 = r10.c;
            if (r1 != null) goto L12;
        L14:
            r2 = false;
        L15:
            if (r2 == false) goto L42;
            Object r12 = r10.c.get(RemoteMessageConst.DATA);
            if (r12 == null) goto L35;
            x5 r13 = (x5) r12;
            sb r5 = sb.a;
            Intrinsics.checkNotNullParameter(r13, "incident");
            boolean r6 = r13 instanceof h3;
            if (r6 == false) goto L21;
        L28:
            Iterator r7 = ((ArrayList) n5.a.a()).iterator();
        L30:
            if (r7.hasNext() == false) goto L42;
            lc r8 = (lc) r7.next();
            r8.a(i7.c, "LOGGER CRASH", "TYPE - " + r13.a + ", TIMESTAMP - " + r13.b + ", PAYLOAD - " + r13.a());
            if (r6 == false) goto L30;
            r8.a();
            goto L30
        L21:
            if ((r13 instanceof ff) == true) goto L28;
            if (sb.e.getANRConfig().getAppExitReason().getReportToLogs() == false) goto L42;
            if ((r13 instanceof v0) == false) goto L42;
            new d6(sb.e.getANRConfig().getAppExitReason().getIncompleteLogThresholdTime()).a(r13.a, r13.a(), ((v0) r13).g, r13.b);
            goto L42
        L35:
            throw new NullPointerException("null cannot be cast to non-null type com.inmobi.commons.core.incident.IncidentEvent");
        L12:
            if (r1.containsKey(RemoteMessageConst.DATA) != true) goto L14;
            goto L14
        }
    }

    static {
        sb r0 = new sb();
        a = r0;
        c = new AtomicBoolean(false);
        f = new ReentrantLock();
        g = a.a;
        h = new ReferenceQueue();
        i = new ConcurrentHashMap();
        j = new AtomicBoolean(false);
        u2.b r1 = u2.a;
        d = (TelemetryConfig) r1.a("telemetry", vc.b(), r0);
        e = (CrashConfig) r1.a("crashReporting", vc.b(), r0);
    }

    public sb() {
    }

    public static final void a() {
        a.b();
    }

    public static final void d() {
    L3:
        if (c.get() == false) goto L26;
        Reference<? extends Object> r0 = h.remove();
        Map<PhantomReference<Object>, Pair<String, WeakReference<l5>>> r1 = i;
        ConcurrentHashMap r2 = (ConcurrentHashMap) r1;
        if (kotlin.collections.r.Y(r2.keySet(), r0) == false) goto L20;
        Pair r3 = (Pair) r2.get(r0);
        if (r3 == null) goto L16;
        WeakReference r4 = (WeakReference) r3.getSecond();
        if (r4 == null) goto L16;
        l5 r5 = (l5) r4.get();
        if (r5 == null) goto L16;
        r5.c("ReferenceTracker", " reference " + ((String) r3.getFirst()) + " reference is GCed.");
    L16:
        if (r1 == null) goto L19;
        kotlin.jvm.internal.e0.d(r1).remove(r0);
        goto L20
    L19:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
    L20:
        Iterator r6 = r2.entrySet().iterator();
    L22:
        if (r6.hasNext() == false) goto L3;
        Map.Entry r7 = (Map.Entry) r6.next();
        if (((WeakReference) ((Pair) r7.getValue()).getSecond()).get() != null) goto L22;
        ((ConcurrentHashMap) i).remove(r7.getKey());
        goto L22
    }

    public final i7 a(String r3, String r4, TelemetryConfig.LoggingConfig r5) {
        switch(r3.hashCode()) {
            case -1396342996: goto L43;
            case -1052618729: goto L34;
            case -171121434: goto L25;
            case 93166550: goto L21;
            case 1957200954: goto L12;
            case 1966366787: goto L6;
            default: goto L52;
        };
    L6:
        if (r3.equals("getToken") == false) goto L52;
        TelemetryConfig.PlacementTypeLoggingConfig r6 = r5.getGetToken();
    L10:
        return j7.a(r6.getLogLevel());
    L12:
        if (r3.equals("intHtml") == false) goto L52;
        if (Intrinsics.c(r4, "AB") == false) goto L17;
        TelemetryConfig.PlacementTypeLoggingConfig r7 = r5.getInt_html().getAb();
    L19:
        return j7.a(r7.getLogLevel());
    L17:
        r7 = r5.getInt_html().getNonAb();
        goto L19
    L21:
        if (r3.equals("audio") == false) goto L52;
        r6 = r5.getAudio().getNonAb();
        goto L10
    L25:
        if (r3.equals("intNative") == false) goto L52;
        if (Intrinsics.c(r4, "AB") == false) goto L30;
        TelemetryConfig.PlacementTypeLoggingConfig r8 = r5.getInt_native().getAb();
    L32:
        return j7.a(r8.getLogLevel());
    L30:
        r8 = r5.getInt_native().getNonAb();
        goto L32
    L34:
        if (r3.equals("native") == false) goto L52;
        if (Intrinsics.c(r4, "AB") == false) goto L39;
        TelemetryConfig.PlacementTypeLoggingConfig r9 = r5.getNative().getAb();
    L41:
        return j7.a(r9.getLogLevel());
    L39:
        r9 = r5.getNative().getNonAb();
        goto L41
    L43:
        if (r3.equals("banner") == false) goto L52;
        if (Intrinsics.c(r4, "AB") == false) goto L48;
        TelemetryConfig.PlacementTypeLoggingConfig r10 = r5.getBanner().getAb();
    L50:
        return j7.a(r10.getLogLevel());
    L48:
        r10 = r5.getBanner().getNonAb();
    L52:
        return i7.c;
    }

    @Nullable
    public final l5 a(@NotNull String r13, @NotNull String r14, boolean r15) {
        Intrinsics.checkNotNullParameter(r13, "logType");
        Intrinsics.checkNotNullParameter(r14, "placementType");
        Context r2 = vc.d();
        if (r2 != null) goto L10;
        return null;
    L10:
        sb r1 = a;     // Catch: Exception -> L7
        r1.b();     // Catch: Exception -> L7
        TelemetryConfig.LoggingConfig r3 = d.getLoggingConfig();     // Catch: Exception -> L7
        double r4 = r1.b(r13, r14, r3);     // Catch: Exception -> L7
        i7 r16 = r1.a(r13, r14, r3);     // Catch: Exception -> L7
        boolean r6 = !r3.getEnabled();     // Catch: Exception -> L7
        long r9 = 1000 * r3.getExpiry();     // Catch: Exception -> L7
        int r8 = r3.getMaxNoOfEntries();     // Catch: Exception -> L7
        Intrinsics.checkNotNullParameter(r2, "context");     // Catch: Exception -> L7
        Intrinsics.checkNotNullParameter(r16, "logLevel");     // Catch: Exception -> L7
        return new m5(r2, r4, r16, r6, r15, r8, r9, false);
    L7:
        e = move-exception;
        w5.a.a(new g2(e));
        return null;
    }

    @Override // com.inmobi.media.u2.e
    public void a(@NotNull Config r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        if ((r2 instanceof TelemetryConfig) == false) goto L10;
        d = (TelemetryConfig) r2;
        n7 r3 = b;
        if (r3 == null) goto L8;
        r3.g.set(true);
    L8:
        b = null;
        me.a(new ck());
        return;
    L10:
        if ((r2 instanceof CrashConfig) == false) goto L14;
        e = (CrashConfig) r2;
        return;
    }

    public final void a(@NotNull Object r6, @Nullable l5 r7) {
        Intrinsics.checkNotNullParameter(r6, "obj");
    L17:
        e = move-exception;
        w5.a.a(new g2(e));
        return;
    L4:
        if (d.getLoggingConfig().getEnabled() == true) goto L7;
        return;
    L7:
        if (r7 == null) goto L10;
        r7.c("RemoteLoggerComponent", Intrinsics.o("starting to track reference of ", r6));     // Catch: Exception -> L17
    L10:
        if (r7 == null) goto L25;
        PhantomReference r1 = new PhantomReference(r6, h);     // Catch: Exception -> L17
        Map<PhantomReference<Object>, Pair<String, WeakReference<l5>>> r2 = i;     // Catch: Exception -> L17
        ConcurrentHashMap r3 = (ConcurrentHashMap) r2;     // Catch: Exception -> L17
        r3.put(r1, new Pair(r6.toString(), new WeakReference(r7)));     // Catch: Exception -> L17
        if (j.getAndSet(true) == true) goto L26;
        r7.a r8 = r7.a;     // Catch: Exception -> L17
        Runnable r9 = new bk();     // Catch: Exception -> L17
        Intrinsics.checkNotNullParameter("RemoteLoggerComponent", RemoteMessageConst.Notification.TAG);     // Catch: Exception -> L17
        Intrinsics.checkNotNullParameter(r9, "runnable");     // Catch: Exception -> L17
        r7.c.submit(r9);     // Catch: Exception -> L20
        return;
    L28:
        return;
    L26:
        return;
    }

    public final double b(String r3, String r4, TelemetryConfig.LoggingConfig r5) {
        switch(r3.hashCode()) {
            case -1396342996: goto L43;
            case -1052618729: goto L34;
            case -171121434: goto L25;
            case 93166550: goto L21;
            case 1957200954: goto L12;
            case 1966366787: goto L6;
            default: goto L51;
        };
    L51:
        return 0.01d;
    L6:
        if (r3.equals("getToken") == false) goto L53;
        TelemetryConfig.PlacementTypeLoggingConfig r6 = r5.getGetToken();
    L10:
        return r6.getSamplePercent();
    L53:
        return 0.01d;
    L12:
        if (r3.equals("intHtml") == true) goto L15;
        return 0.01d;
    L15:
        if (Intrinsics.c(r4, "AB") == false) goto L17;
        TelemetryConfig.PlacementTypeLoggingConfig r7 = r5.getInt_html().getAb();
    L19:
        return r7.getSamplePercent();
    L17:
        r7 = r5.getInt_html().getNonAb();
        goto L19
    L21:
        if (r3.equals("audio") == false) goto L55;
        r6 = r5.getAudio().getNonAb();
        goto L10
    L55:
        return 0.01d;
    L25:
        if (r3.equals("intNative") == true) goto L28;
        return 0.01d;
    L28:
        if (Intrinsics.c(r4, "AB") == false) goto L30;
        TelemetryConfig.PlacementTypeLoggingConfig r8 = r5.getInt_native().getAb();
    L32:
        return r8.getSamplePercent();
    L30:
        r8 = r5.getInt_native().getNonAb();
        goto L32
    L34:
        if (r3.equals("native") == true) goto L37;
        return 0.01d;
    L37:
        if (Intrinsics.c(r4, "AB") == false) goto L39;
        TelemetryConfig.PlacementTypeLoggingConfig r9 = r5.getNative().getAb();
    L41:
        return r9.getSamplePercent();
    L39:
        r9 = r5.getNative().getNonAb();
        goto L41
    L43:
        if (r3.equals("banner") == true) goto L46;
        return 0.01d;
    L46:
        if (Intrinsics.c(r4, "AB") == false) goto L48;
        TelemetryConfig.PlacementTypeLoggingConfig r10 = r5.getBanner().getAb();
    L50:
        return r10.getSamplePercent();
    L48:
        r10 = r5.getBanner().getNonAb();
        goto L50
    }

    public final void b() {
        if (b == null) goto L5;
        return;
    L5:
        ReentrantLock r0 = f;
        if (r0.tryLock() == true) goto L24;
        return;
    L24:
    L20:
        th = move-exception;
        f.unlock();
        throw th;
    L8:
        if (b == null) goto L10;
    L19:
        r0.unlock();
        return;
    L10:
        if (c.get() == false) goto L19;
        Context r3 = vc.d();     // Catch: Throwable -> L20
        if (r3 == null) goto L15;
        TelemetryConfig.LoggingConfig r1 = d.getLoggingConfig();     // Catch: Throwable -> L20
        b = new n7(r3, r1.getLoggingUrl(), r1.getRetryInterval() * ((long) 1000), r1.getExpiry(), r1.getMaxRetries(), r1.getMaxNoOfEntries());     // Catch: Throwable -> L20
    L15:
        n7 r2 = b;     // Catch: Throwable -> L20
        if (r2 == null) goto L19;
        n5.a.a(r2);     // Catch: Throwable -> L20
        goto L19
    }

    public final void c() {
        c.set(false);
        vc.f().a(g);
        b = null;
    }
}
