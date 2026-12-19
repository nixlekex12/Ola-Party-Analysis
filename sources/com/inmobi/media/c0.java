package com.inmobi.media;

import android.app.Activity;
import android.view.View;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.adquality.models.AdQualityResult;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.Config;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements u2.e {

    @NotNull
    public static final c0 a = null;
    public static ScheduledExecutorService b;
    public static ExecutorService c;

    @NotNull
    public static final kotlin.j d = null;
    public static b0 e;

    @NotNull
    public static AdConfig f;

    public static final class a extends Lambda implements Function0<CopyOnWriteArrayList<String>> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public CopyOnWriteArrayList<String> invoke() {
            return new CopyOnWriteArrayList();
        }
    }

    static {
        c0 r0 = new c0();
        a = r0;
        d = kotlin.k.b(a.a);
        f = (AdConfig) u2.a.a("ads", vc.b(), r0);
    }

    public c0() {
    }

    public static final void a(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public static final void c(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    public final CopyOnWriteArrayList<String> a() {
        return (CopyOnWriteArrayList) d.getValue();
    }

    public final void a(long r5, @NotNull final Function0<Unit> r7) {
        Intrinsics.checkNotNullParameter(r7, "execute");
        ScheduledExecutorService r0 = b;
        if (r0 != null) goto L5;
    L6:
        ScheduledExecutorService r1 = com.yy.base.taskexecutor.hook.a.g(5, new q5("AdQualityComponent-aqHandler"), "\u200bcom.inmobi.media.c0", "com.inmobi.media.c0#a");
        Intrinsics.checkNotNullExpressionValue(r1, "newScheduledThreadPool(P…actory(\"$TAG-aqHandler\"))");
        b = r1;
    L7:
        ScheduledExecutorService r2 = b;
        if (r2 != null) goto L10;
        Intrinsics.x("aqHandlerExecutor");
        r2 = null;
    L10:
        r2.schedule(new xf(r7), r5, TimeUnit.MILLISECONDS);
        return;
    L5:
        if (r0.isShutdown() == false) goto L7;
        goto L6
    }

    @RequiresApi
    public final void a(@NotNull Activity r12, @NotNull ub r13, @NotNull String r14, boolean r15, @NotNull JSONObject r16, @NotNull e0 r17) {
        Intrinsics.checkNotNullParameter(r12, "activity");
        Intrinsics.checkNotNullParameter(r13, "renderView");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r16, "extras");
        Intrinsics.checkNotNullParameter(r17, "listener");
        f0 r5 = r13.getAdQualityManager();
        r5.getClass();
        Intrinsics.checkNotNullParameter(r12, "activity");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r16, "extras");
        Intrinsics.checkNotNullParameter(r17, "listener");
        b0 r10 = null;
        if (r5.a(r14, r16, r17) == false) goto L19;
        l5 r2 = r5.b;
        if (r2 == null) goto L8;
        r2.c("AdQualityManager", "report ad starting");
    L8:
        if (r15 == false) goto L14;
        l5 r0 = r5.b;
        if (r0 == null) goto L13;
        r0.c("AdQualityManager", "report ad capture");
    L13:
        r5.a(r12, 0, true, r17);
    L20:
        b0 r1 = e;
        if (r1 != null) goto L23;
        Intrinsics.x("executor");
    L24:
        r10.getClass();
        Intrinsics.checkNotNullParameter(r14, "beaconUrl");
        Intrinsics.checkNotNullParameter(r17, "listener");
        r10.d.put(r14, new WeakReference(r17));
        a(r13.getCreativeID());
        return;
    L23:
        r10 = r1;
        goto L24
    L14:
        l5 r3 = r5.b;
        if (r3 == null) goto L18;
        r3.c("AdQualityManager", "report ad report");
    L18:
        r5.a(new AdQualityResult("", null, r14, r16.toString()), false);
        goto L20
    L19:
        r5.a("Incorrect parameters for reporting. url - " + r14 + " , extras - " + r16, null);
        goto L20
    }

    public final void a(@NotNull View r10, @NotNull ub r11, @NotNull String r12, boolean r13, @NotNull JSONObject r14, @NotNull e0 r15) {
        Intrinsics.checkNotNullParameter(r10, "adView");
        Intrinsics.checkNotNullParameter(r11, "renderView");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r14, "extras");
        Intrinsics.checkNotNullParameter(r15, "listener");
        f0 r3 = r11.getAdQualityManager();
        r3.getClass();
        Intrinsics.checkNotNullParameter(r10, "view");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r14, "extras");
        Intrinsics.checkNotNullParameter(r15, "listener");
        b0 r1 = null;
        if (r3.a(r12, r14, r15) == false) goto L7;
        if (r13 == false) goto L6;
        r3.a(r10, 0, true, r15);
    L8:
        b0 r16 = e;
        if (r16 != null) goto L11;
        Intrinsics.x("executor");
    L12:
        r1.getClass();
        Intrinsics.checkNotNullParameter(r12, "beaconUrl");
        Intrinsics.checkNotNullParameter(r15, "listener");
        r1.d.put(r12, new WeakReference(r15));
        a(r11.getCreativeID());
        return;
    L11:
        r1 = r16;
        goto L12
    L6:
        r3.a(new AdQualityResult("", null, r12, r14.toString()), false);
        goto L8
    L7:
        r3.a("Incorrect parameters for reporting. url - " + r12 + " , extras - " + r14, null);
        goto L8
    }

    @Override // com.inmobi.media.u2.e
    public void a(@NotNull Config r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        if ((r3 instanceof AdConfig) == false) goto L19;
        AdConfig r4 = (AdConfig) r3;
        f = r4;
        b0 r0 = e;
        if (r0 == null) goto L20;
        Intrinsics.checkNotNullParameter(r4, "adConfig");
        r0.a = r4;
        if (r0.b.get() == true) goto L12;
        if (r4.getAdQuality().getEnabled() == false) goto L21;
        r0.c();
        return;
    L21:
        return;
    L12:
        if (r0.b.get() == true) goto L14;
        return;
    L14:
        if (r4.getAdQuality().getEnabled() == true) goto L24;
        h0.a("AdQualityBeaconExecutor", "kill switch encountered. shut down.");
        r0.b.set(false);
        c0 r5 = a;
        ExecutorService r1 = c;
        if (r1 == null) goto L25;
        r5.a(r1);
        return;
    L25:
        return;
    L24:
        return;
    L20:
        return;
    }

    public final void a(String r3) {
        if (r3.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L8;
        return;
    L8:
        if (a().size() >= f.getAdReport().getCridls()) goto L12;
        a().add(r3);
        return;
    L12:
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void a(ExecutorService r3) {
        r3.shutdown();
        r3.shutdownNow();     // Catch: InterruptedException -> L5
        return;
    L5:
        r3.shutdownNow();     // Catch: Exception -> L7
    L9:
        Thread.currentThread().interrupt();
        return;
    L7:
        e = move-exception;
        h0.a("AdQualityComponent", "shutdown fail", e);
        goto L9
    }

    @WorkerThread
    @NotNull
    public final d0 b() {
        return (d0) nc.b.getValue();
    }

    public final void b(@NotNull final Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "execute");
        ExecutorService r0 = c;
        if (r0 != null) goto L5;
    L6:
        ExecutorService r1 = com.yy.base.taskexecutor.hook.a.i(new q5("AdQualityComponent-aqBeacon"), "\u200bcom.inmobi.media.c0", "com.inmobi.media.c0#b");
        Intrinsics.checkNotNullExpressionValue(r1, "newSingleThreadExecutor(…Factory(\"$TAG-aqBeacon\"))");
        c = r1;
    L7:
        ExecutorService r2 = c;
        if (r2 != null) goto L10;
        Intrinsics.x("aqBeaconExecutor");
        r2 = null;
    L10:
        r2.submit(new wf(r4));
        return;
    L5:
        if (r0.isShutdown() == false) goto L7;
        goto L6
    }
}
