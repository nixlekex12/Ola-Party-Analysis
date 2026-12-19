package com.duowan.sword.plugin.trace;

import android.os.Build;
import androidx.annotation.NonNull;
import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.PluginConfig;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.plugin.trace.config.TraceConfig;
import com.duowan.sword.plugin.trace.core.AppMethodBeat;
import com.duowan.sword.plugin.trace.tracer.FrameTracer;
import com.duowan.sword.plugin.trace.tracer.IdleHandlerLagTracer;
import com.duowan.sword.utils.c;
import com.duowan.sword.utils.m;
import com.google.auto.service.AutoService;
import java.util.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@AutoService
public class TracePlugin extends Plugin<TraceConfig> {
    private com.duowan.sword.plugin.trace.tracer.a evilMethodTracer;
    private FrameTracer frameTracer;
    private IdleHandlerLagTracer idleHandlerLagTracer;
    private final int sdkInt;

    class a implements Runnable {
        final /* synthetic */ TracePlugin a;

        a(TracePlugin r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TracePlugin r3 = this.a;     // Catch: Exception -> L28
            TracePlugin r5 = this.a;     // Catch: Exception -> L28
            TracePlugin.h(r3, new FrameTracer((TraceConfig) r5.config, r5));     // Catch: Exception -> L28
            TracePlugin r4 = this.a;     // Catch: Exception -> L28
            TracePlugin.g(r4, new com.duowan.sword.plugin.trace.tracer.a((TraceConfig) r4.config, r4));     // Catch: Exception -> L28
            if (TracePlugin.e(this.a) >= 24) goto L15;
            TracePlugin r6 = this.a;     // Catch: Exception -> L28
            if (TracePlugin.j(r6, (TraceConfig) r6.config) == false) goto L15;
            if (com.duowan.sword.plugin.trace.core.b.p().r() == true) goto L15;
            com.duowan.sword.plugin.trace.core.b.p().q((TraceConfig) this.a.config);     // Catch: RuntimeException -> L11 Exception -> L28
        L11:
            e = move-exception;
            s.b("TracePlugin", "[start] RuntimeException:%s", new Object[]{e});     // Catch: Exception -> L28
            return;
        L15:
            if (((TraceConfig) this.a.config).isAppMethodBeatEnable() == false) goto L17;
            AppMethodBeat.getInstance().onStart();     // Catch: Exception -> L28
        L18:
            com.duowan.sword.plugin.trace.core.b.p().s();     // Catch: Exception -> L28
            if (((TraceConfig) this.a.config).isIdleHandlerTraceEnable() == false) goto L22;
            TracePlugin r7 = this.a;     // Catch: Exception -> L28
            TracePlugin.i(r7, new IdleHandlerLagTracer((TraceConfig) r7.config, r7));     // Catch: Exception -> L28
            TracePlugin.d(this.a).h();     // Catch: Exception -> L28
        L22:
            if (((TraceConfig) this.a.config).isFPSEnable() == false) goto L25;
            TracePlugin.c(this.a).h();     // Catch: Exception -> L28
            TracePlugin r8 = this.a;     // Catch: Exception -> L28
            r8.publishStatSampleIssue(r8.getName());     // Catch: Exception -> L28
        L25:
            if (((TraceConfig) this.a.config).isEvilMethodTraceEnable() == false) goto L34;
            TracePlugin.b(this.a).h();     // Catch: Exception -> L28
            return;
        L34:
            return;
        L17:
            AppMethodBeat.getInstance().forceStop();     // Catch: Exception -> L28
        L28:
            e = move-exception;
            s.b("TracePlugin", "[TracePlugin run] %s", new Object[]{e});
        }
    }

    class b implements Runnable {
        final /* synthetic */ TracePlugin a;

        b(TracePlugin r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AppMethodBeat.getInstance().onStop();
            com.duowan.sword.plugin.trace.core.b.p().t();
            if (TracePlugin.c(this.a) == null) goto L6;
            TracePlugin.c(this.a).f();
        L6:
            if (TracePlugin.b(this.a) == null) goto L9;
            TracePlugin.b(this.a).f();
            return;
        }
    }

    public TracePlugin() {
        this.sdkInt = Build.VERSION.SDK_INT;
    }

    static /* bridge */ /* synthetic */ com.duowan.sword.plugin.trace.tracer.a b(TracePlugin r0) {
        return r0.evilMethodTracer;
    }

    static /* bridge */ /* synthetic */ FrameTracer c(TracePlugin r0) {
        return r0.frameTracer;
    }

    static /* bridge */ /* synthetic */ IdleHandlerLagTracer d(TracePlugin r0) {
        return r0.idleHandlerLagTracer;
    }

    static /* bridge */ /* synthetic */ int e(TracePlugin r0) {
        return r0.sdkInt;
    }

    static /* bridge */ /* synthetic */ void g(TracePlugin r0, com.duowan.sword.plugin.trace.tracer.a r1) {
        r0.evilMethodTracer = r1;
    }

    static /* bridge */ /* synthetic */ void h(TracePlugin r0, FrameTracer r1) {
        r0.frameTracer = r1;
    }

    static /* bridge */ /* synthetic */ void i(TracePlugin r0, IdleHandlerLagTracer r1) {
        r0.idleHandlerLagTracer = r1;
    }

    static /* bridge */ /* synthetic */ boolean j(TracePlugin r0, TraceConfig r1) {
        return r0.willUiThreadMonitorRunning(r1);
    }

    private boolean willUiThreadMonitorRunning(TraceConfig r2) {
        if (r2.isEvilMethodTraceEnable() == false) goto L5;
    L8:
        return true;
    L5:
        if (r2.isFPSEnable() == true) goto L8;
        return false;
    }

    @Override // com.duowan.sword.plugin.Plugin, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AppMethodBeat.getInstance().forceStop();
        super.close();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NonNull
    protected /* bridge */ /* synthetic */ PluginConfig fetchConfig() {
        return fetchConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NonNull
    protected TraceConfig fetchConfig() {
        com.duowan.sword.plugin.a r0 = t.g;
        TraceConfig r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.c(this);
    L7:
        if (m.a.a(r2) == true) goto L9;
        s.a("TracePlugin", "trace plugin init, trace config from cloud:" + r2, new Object[0]);
        r1 = (TraceConfig) c.a(r2, TraceConfig.class);
    L9:
        if (r1 == null) goto L11;
        return r1;
    L11:
        return new TraceConfig();
    L5:
        r2 = null;
        goto L7
    }

    public com.duowan.sword.plugin.trace.tracer.a getEvilMethodTracer() {
        if (isPluginInvalid() == false) goto L7;
        return null;
    L7:
        return this.evilMethodTracer;
    }

    public FrameTracer getFrameTracer() {
        if (isPluginInvalid() == false) goto L7;
        return null;
    L7:
        return this.frameTracer;
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    public String getName() {
        return "trace-canary";
    }

    public com.duowan.sword.plugin.trace.core.b getUIThreadMonitor() {
        if (com.duowan.sword.plugin.trace.core.b.p().r() == true) goto L5;
        return null;
    L5:
        return com.duowan.sword.plugin.trace.core.b.p();
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onCreate() {
        s.f("TracePlugin", "trace plugin init, trace config: %s", new Object[]{((TraceConfig) this.config).toString()});
        if (t.s <= 1) goto L5;
    L8:
        a r1 = new a(this);
        int r4 = new Random().nextInt(((TraceConfig) this.config).getMaxDelaySecond());
        if (r4 >= ((TraceConfig) this.config).getMinDelaySecond()) goto L12;
        r4 = ((TraceConfig) this.config).getMinDelaySecond();
    L12:
        if (isDebug() == false) goto L14;
        r4 = 3;
    L14:
        s.f("TracePlugin", "[TracePlugin run] on delay %s seconds", new Object[]{Integer.valueOf(r4)});
        SwordExecutor.a.l(r1, ((long) r4) * 1000);
        return;
    L5:
        if (((TraceConfig) this.config).isEnableInLowDevice() == true) goto L8;
        s.f("TracePlugin", "isEnableInLowDevice is false, trace plugin will not start", new Object[0]);
        close();
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
        s.i("TracePlugin", "onDestroy!", new Object[0]);
        b r0 = new b(this);
        SwordExecutor.a.k(r0);
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onForeground(boolean r3) {
        super.onForeground(r3);
        FrameTracer r0 = this.frameTracer;
        if (r0 == null) goto L5;
        r0.a(this.context, r3);
    L5:
        com.duowan.sword.plugin.trace.tracer.a r1 = this.evilMethodTracer;
        if (r1 == null) goto L9;
        r1.a(this.context, r3);
        return;
    }

    @Override // com.duowan.sword.plugin.Plugin
    public int sampleLevel() {
        return 2;
    }
}
