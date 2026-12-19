package com.duowan.sword.plugin.monitor.base;

import com.duowan.sword.downgrade.DowngradeLevel;
import com.duowan.sword.downgrade.PerfType;
import com.duowan.sword.plugin.PluginConfig;
import com.duowan.sword.plugin.loop.LoopPlugin;
import com.duowan.sword.plugin.monitor.base.oom.TraceStatus;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.google.auto.service.AutoService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@AutoService
public final class MonitorBasePlugin extends LoopPlugin<MonitorBaseConfig> {

    @NotNull
    private final List<com.duowan.sword.plugin.monitor.base.oom.c> OOMTrackers;
    private volatile boolean hasStartLoop;

    public MonitorBasePlugin() {
        this.OOMTrackers = r.r(new com.duowan.sword.plugin.monitor.base.oom.c[]{new com.duowan.sword.plugin.monitor.base.oom.b(), new com.duowan.sword.plugin.monitor.base.oom.d(), new com.duowan.sword.plugin.monitor.base.oom.a()});
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startPlugin(long r2) {
        this.hasStartLoop = true;
        startLoop(true, r2);
        Iterator<com.duowan.sword.plugin.monitor.base.oom.c> r3 = this.OOMTrackers.iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        r3.next().d((MonitorBaseConfig) getConfig());
        goto L4
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void trackOOM() {
        if (((MonitorBaseConfig) getConfig()).getTraceOOM() == true) goto L5;
        return;
    L5:
        c.h();
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<com.duowan.sword.plugin.monitor.base.oom.c> r2 = this.OOMTrackers.iterator();
    L7:
        if (r2.hasNext() == false) goto L15;
        com.duowan.sword.plugin.monitor.base.oom.c r3 = r2.next();
        TraceStatus r5 = r3.h();
        s.a(getTAG(), "Tracker " + r3.f() + " , OOM status: " + r5, new Object[0]);
        if (r5 == TraceStatus.HIT) goto L10;
        if (r5 != TraceStatus.RECOVER) goto L7;
        r1.add(r3.f());
        goto L7
    L10:
        r0.add(r3.f());
        goto L7
    L15:
        if ((!r0.isEmpty()) == false) goto L24;
        s.f(getTAG(), "OOM detected by " + r0, new Object[0]);
        if (r0.size() < (this.OOMTrackers.size() - 1)) goto L19;
    L22:
        DowngradeLevel r4 = DowngradeLevel.CRITICAL;
    L23:
        com.duowan.sword.downgrade.d.e(PerfType.MEMORY, r4);
        boolean r6 = true;
    L25:
        if (r6 == false) goto L27;
        return;
    L27:
        if ((!r1.isEmpty()) == false) goto L39;
        s.f(getTAG(), "OOM recover by " + r1, new Object[0]);
        com.duowan.sword.downgrade.d.g(PerfType.MEMORY);
        return;
    L39:
        return;
    L19:
        if (r0.contains("reason_heap_oom") == true) goto L22;
        r4 = DowngradeLevel.LOW;
        goto L23
    L24:
        r6 = false;
        goto L25
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    @NotNull
    public LoopPlugin.b call() {
        if (isPluginInvalid() == true) goto L5;
        trackOOM();
        return LoopPlugin.b.a.a;
    L5:
        return LoopPlugin.b.C0305b.a;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ LoopPlugin.b call() {
        return call();
    }

    @Override // com.duowan.sword.plugin.Plugin
    public /* bridge */ /* synthetic */ PluginConfig fetchConfig() {
        return fetchConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    protected MonitorBaseConfig fetchConfig() {
        com.duowan.sword.plugin.a r0 = t.g;
        MonitorBaseConfig r1 = null;
        if (r0 == null) goto L15;
        String r2 = r0.c(this);
        if (r2 == null) goto L15;
        if (r2.length() <= 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == true) goto L13;
        r2 = null;
    L13:
        if (r2 == null) goto L15;
        r1 = (MonitorBaseConfig) com.duowan.sword.utils.c.a(r2, MonitorBaseConfig.class);
        goto L15
    L9:
        r3 = false;
    L15:
        if (r1 == null) goto L17;
        return r1;
    L17:
        return new MonitorBaseConfig();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.duowan.sword.plugin.loop.LoopPlugin
    protected long getLoopInterval() {
        return ((MonitorBaseConfig) getConfig()).getLoopInterval();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    public String getName() {
        return "monitor-base";
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onCreate() {
        if (this.hasStartLoop == true) goto L6;
        startPlugin(0);
        return;
    }

    @Override // com.duowan.sword.plugin.loop.LoopPlugin, com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
        super.onDestroy();
        Iterator<T> r0 = this.OOMTrackers.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((com.duowan.sword.plugin.monitor.base.oom.c) r0.next()).g();
        goto L4
    L6:
        this.OOMTrackers.clear();
    }

    @Override // com.duowan.sword.plugin.Plugin
    public int sampleLevel() {
        return 0;
    }
}
