package com.duowan.sword.plugin.monitor.base.oom;

import com.duowan.sword.plugin.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d extends c {

    @NotNull
    public static final a e = null;
    private long c;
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

    public d() {
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public boolean c() {
        long r0 = com.duowan.sword.plugin.monitor.base.c.d.c;
        if (r0 > a().getThreadThreshold()) goto L5;
    L7:
        g();
    L8:
        this.c = r0;
        if (this.d < a().getMaxOverThresholdCount()) goto L12;
        return true;
    L12:
        return false;
    L5:
        if (r0 < (this.c - ((long) 50))) goto L7;
        int r2 = this.d + 1;
        this.d = r2;
        s.f("OOMMonitor_ThreadOOMTracker", "[meet condition] overThresholdCount:" + r2 + ", threadCount: " + r0, new Object[0]);
        goto L8
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public boolean e() {
        if (com.duowan.sword.plugin.monitor.base.c.d.c >= a().getThreadThreshold()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    @NotNull
    public String f() {
        return "reason_thread_oom";
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public void g() {
        this.c = 0;
        this.d = 0;
    }
}
