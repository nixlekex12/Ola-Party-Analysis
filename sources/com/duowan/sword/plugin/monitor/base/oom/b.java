package com.duowan.sword.plugin.monitor.base.oom;

import com.duowan.sword.plugin.s;
import com.duowan.sword.utils.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b extends c {

    @NotNull
    public static final a e = null;
    private float c;
    private int d;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public b() {
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public boolean c() {
        float r0 = com.duowan.sword.plugin.monitor.base.c.e.e;
        if (r0 > a().getHeapThreshold()) goto L5;
    L7:
        g();
    L8:
        this.c = r0;
        if (this.d < a().getMaxOverThresholdCount()) goto L12;
        return true;
    L12:
        return false;
    L5:
        if (r0 < (this.c - 0.05f)) goto L7;
        int r1 = this.d + 1;
        this.d = r1;
        k.a r4 = k.a.a;
        s.f("OOMMonitor_HeapOOMTracker", "[meet condition] overThresholdCount: " + r1 + ", heapRatio: " + r0 + ", usedMem: " + r4.a(com.duowan.sword.plugin.monitor.base.c.e.d) + "mb, max: " + r4.a(com.duowan.sword.plugin.monitor.base.c.e.a) + "mb", new Object[0]);
        goto L8
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public boolean e() {
        if (com.duowan.sword.plugin.monitor.base.c.e.e >= a().getHeapNormalThreshold()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    @NotNull
    public String f() {
        return "reason_heap_oom";
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public void g() {
        this.c = 0.0f;
        this.d = 0;
    }
}
