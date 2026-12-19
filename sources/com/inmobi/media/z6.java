package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.TelemetryConfig;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class z6 {

    @NotNull
    public final c4 a;

    @NotNull
    public String b;
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    @NotNull
    public final kotlin.j i;

    @NotNull
    public final kotlin.j j;
    public final long k;
    public final long l;

    public static final class a extends Lambda implements Function0<Timer> {
        public static final a a = null;

        static {
            a = new a();
        }

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Timer invoke() {
            return new com.yy.base.taskexecutor.hook.h("IM-PageStateTracker", "\u200bcom.inmobi.media.z6$a", "com.inmobi.media.z6$a#invoke");
        }
    }

    public static final class b extends Lambda implements Function0<Timer> {
        public static final b a = null;

        static {
            a = new b();
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public Timer invoke() {
            return new com.yy.base.taskexecutor.hook.h("IM-PageStateTracker", "\u200bcom.inmobi.media.z6$b", "com.inmobi.media.z6$b#invoke");
        }
    }

    public static final class c extends TimerTask {
        public final /* synthetic */ z6 a;

        public c(z6 r1) {
            this.a = r1;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.d();
        }
    }

    public z6(@NotNull c4 r6) {
        Intrinsics.checkNotNullParameter(r6, "browserClient");
        this.a = r6;
        this.b = "";
        this.i = kotlin.k.b(b.a);
        this.j = kotlin.k.b(a.a);
        TelemetryConfig.LandingPageConfig r2 = null;
        Config r7 = u2.a.a("telemetry", vc.b(), null);
        if ((r7 instanceof TelemetryConfig) == false) goto L5;
        TelemetryConfig r8 = (TelemetryConfig) r7;
    L6:
        if (r8 == null) goto L9;
        r2 = r8.getLpConfig();
    L9:
        long r0 = 1000;
        if (r2 != null) goto L12;
        long r3 = 1000;
    L13:
        this.k = r3;
        if (r2 == null) goto L17;
        r0 = r2.getEbDeeplinkFallbackInterval();
    L17:
        this.l = r0;
        return;
    L12:
        r3 = r2.getEbRedirectionInterval();
        goto L13
    L5:
        r8 = null;
        goto L6
    }

    public static final void a(z6 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r0 = r2.c;
        if (r0 != 3) goto L7;
        r2.a.a(r2.d);
    L5:
        r2.f();
        return;
    L7:
        if (r0 != 2) goto L10;
        r2.a.a();
        goto L5
    }

    public static final void b(z6 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.e == true) goto L6;
        r1.a();
        return;
    }

    public final void a() {
        n4.a.a().execute(new um(this));
    }

    public final void a(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        if (this.e == false) goto L5;
        return;
    L5:
        if (Intrinsics.c(r2, this.b) == false) goto L9;
        this.c = 3;
        this.d = r3;
        e();
        b();
        return;
    }

    public final void b() {
        Intrinsics.o("fireSuccessOrFailureCallbacksIncaseOfTimerExpiry isTimerRunning: ", Boolean.valueOf(this.h));
        if (this.h == false) goto L5;
        return;
    L5:
        if (this.c != 2) goto L7;
        this.a.a();
    L8:
        f();
        return;
    L7:
        this.a.a(this.d);
        goto L8
    }

    public final Timer c() {
        return (Timer) this.i.getValue();
    }

    public final void d() {
        n4.a.a().execute(new tm(this));
    }

    public final void e() {
        if (this.e == false) goto L5;
        return;
    L5:
        if (this.g == true) goto L16;
        this.g = true;
        c().cancel();
        ((Timer) this.j.getValue()).schedule(new c(this), this.l);     // Catch: Exception -> L9
    L11:
        this.h = true;
        return;
    L9:
        e = move-exception;
        w5.a.a(new g2(e));
        goto L11
    }

    public final void f() {
        this.e = true;
        c().cancel();
        ((Timer) this.j.getValue()).cancel();
        this.h = false;
    }
}
