package com.duowan.sword.plugin.javaoom.monitor.tracker;

import com.duowan.sword.plugin.javaoom.monitor.tracker.model.SystemInfo;
import com.duowan.sword.plugin.s;
import com.duowan.sword.utils.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class c extends d {

    @NotNull
    public static final a d = null;
    private float b;
    private int c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public c() {
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    @NotNull
    public String c() {
        return "reason_heap_oom";
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    public boolean d() {
        SystemInfo r0 = SystemInfo.a;
        float r1 = r0.l().c();
        if (r1 > a().getHeapThreshold()) goto L5;
    L7:
        e();
    L8:
        this.b = r1;
        if (this.c < a().getMaxOverThresholdCount()) goto L12;
        return true;
    L12:
        return false;
    L5:
        if (r1 < (this.b - 0.05f)) goto L7;
        int r2 = this.c + 1;
        this.c = r2;
        k.a r5 = k.a.a;
        s.f("OOMMonitor_HeapOOMTracker", "[meet condition] overThresholdCount: " + r2 + ", heapRatio: " + r1 + ", usedMem: " + r5.a(r0.l().e()) + "mb, max: " + r5.a(r0.l().b()) + "mb", new Object[0]);
        goto L8
    }

    public void e() {
        this.b = 0.0f;
        this.c = 0;
    }
}
