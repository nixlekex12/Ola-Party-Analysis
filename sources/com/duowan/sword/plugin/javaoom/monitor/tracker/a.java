package com.duowan.sword.plugin.javaoom.monitor.tracker;

import com.duowan.sword.plugin.javaoom.monitor.tracker.model.SystemInfo;
import com.duowan.sword.plugin.s;
import com.duowan.sword.utils.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a extends d {

    @NotNull
    public static final C0302a c = null;

    @NotNull
    private String b;

    /* JADX INFO: renamed from: com.duowan.sword.plugin.javaoom.monitor.tracker.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0302a {
        private C0302a() {
        }

        public /* synthetic */ C0302a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C0302a(null);
    }

    public a() {
        this.b = "";
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    @NotNull
    public String c() {
        return "reason_fast_huge_" + this.b;
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    public boolean d() {
        SystemInfo r0 = SystemInfo.a;
        SystemInfo.a r1 = r0.l();
        if (r1.c() <= a().getForceDumpJavaHeapMaxThreshold()) goto L6;
        this.b = "high_watermark";
        s.f("OOMMonitor_FastHugeMemoryTracker", "[meet condition] fast huge memory allocated detected, high memory watermark, force dump analysis!", new Object[0]);
        return true;
    L6:
        SystemInfo.a r2 = r0.m();
        if (r2.b() != 0) goto L9;
    L12:
        return false;
    L9:
        if ((r1.e() - r2.e()) <= k.b.a.a(a().getForceDumpJavaHeapDeltaThreshold())) goto L12;
        this.b = "delta";
        s.f("OOMMonitor_FastHugeMemoryTracker", "[meet condition] fast huge memory allocated detected, over the delta threshold!", new Object[0]);
        return true;
    }
}
