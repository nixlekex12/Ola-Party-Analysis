package com.duowan.sword.plugin.monitor.base.oom;

import com.duowan.sword.plugin.s;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a extends c {

    @NotNull
    public static final C0306a e = null;
    private int c;
    private int d;

    /* JADX INFO: renamed from: com.duowan.sword.plugin.monitor.base.oom.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0306a {
        private C0306a() {
        }

        public /* synthetic */ C0306a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new C0306a(null);
    }

    public a() {
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public boolean c() {
        int r0 = com.duowan.sword.plugin.monitor.base.c.h;
        if (r0 > a().getFdThreshold()) goto L5;
    L7:
        g();
    L8:
        this.c = r0;
        if (this.d < a().getMaxOverThresholdCount()) goto L12;
        return true;
    L12:
        return false;
    L5:
        if (r0 < (this.c - 50)) goto L7;
        int r1 = this.d + 1;
        this.d = r1;
        s.f("OOMMonitor_FdOOMTracker", "[meet condition] overThresholdCount: " + r1 + ", fdCount: " + r0, new Object[0]);
        goto L8
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public boolean e() {
        if (com.duowan.sword.plugin.monitor.base.c.h >= a().getFdThreshold()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    @NotNull
    public String f() {
        return "reason_fd_oom";
    }

    @Override // com.duowan.sword.plugin.monitor.base.oom.c
    public void g() {
        this.c = 0;
        this.d = 0;
    }
}
