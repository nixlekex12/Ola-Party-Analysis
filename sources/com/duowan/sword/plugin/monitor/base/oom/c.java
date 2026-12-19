package com.duowan.sword.plugin.monitor.base.oom;

import com.duowan.sword.plugin.monitor.base.MonitorBaseConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class c {

    @Nullable
    private MonitorBaseConfig a;

    @NotNull
    private TraceStatus b;

    public c() {
        this.b = TraceStatus.NONE;
    }

    private final MonitorBaseConfig b() {
        MonitorBaseConfig r0 = this.a;
        if (r0 != null) goto L6;
        MonitorBaseConfig r1 = new MonitorBaseConfig();
        this.a = r1;
        return r1;
    L6:
        return r0;
    }

    @NotNull
    protected final MonitorBaseConfig a() {
        MonitorBaseConfig r0 = b();
        Intrinsics.e(r0);
        return r0;
    }

    public abstract boolean c();

    public void d(@NotNull MonitorBaseConfig r2) {
        Intrinsics.checkNotNullParameter(r2, "monitorConfig");
        this.a = r2;
    }

    public abstract boolean e();

    @NotNull
    public abstract String f();

    public abstract void g();

    @NotNull
    public final TraceStatus h() {
        if (c() == false) goto L6;
        TraceStatus r0 = TraceStatus.HIT;
    L11:
        this.b = r0;
        return r0;
    L6:
        if (this.b == TraceStatus.HIT) goto L8;
    L10:
        r0 = TraceStatus.NONE;
        goto L11
    L8:
        if (e() == false) goto L10;
        r0 = TraceStatus.RECOVER;
        goto L11
    }
}
