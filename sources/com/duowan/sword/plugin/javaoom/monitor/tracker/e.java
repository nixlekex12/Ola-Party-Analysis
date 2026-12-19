package com.duowan.sword.plugin.javaoom.monitor.tracker;

import com.duowan.sword.plugin.javaoom.monitor.tracker.model.SystemInfo;
import com.duowan.sword.plugin.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class e extends d {

    @NotNull
    public static final a b = null;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public e() {
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    @NotNull
    public String c() {
        return "reason_lmk_oom";
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    public boolean d() {
        SystemInfo.b r0 = SystemInfo.a.n();
        if (r0.e() >= a().getDeviceMemoryThreshold()) goto L7;
        s.b("OOMMonitor_PhysicalMemoryTracker", "oom meminfo.rate < " + (a().getDeviceMemoryThreshold() * 100) + "%", new Object[0]);
        return true;
    L7:
        if (r0.e() >= 0.1f) goto L10;
        s.f("OOMMonitor_PhysicalMemoryTracker", "oom meminfo.rate < 10.0%", new Object[0]);
    L18:
        return false;
    L10:
        if (r0.e() >= 0.15f) goto L13;
        s.f("OOMMonitor_PhysicalMemoryTracker", "oom meminfo.rate < 15.0%", new Object[0]);
        goto L18
    L13:
        if (r0.e() >= 0.2f) goto L16;
        s.f("OOMMonitor_PhysicalMemoryTracker", "oom meminfo.rate < 20.0%", new Object[0]);
        goto L18
    L16:
        if (r0.e() >= 0.3f) goto L18;
        s.f("OOMMonitor_PhysicalMemoryTracker", "oom meminfo.rate < 30.0%", new Object[0]);
        goto L18
    }
}
