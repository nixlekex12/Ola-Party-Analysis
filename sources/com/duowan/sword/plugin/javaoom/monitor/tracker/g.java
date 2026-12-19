package com.duowan.sword.plugin.javaoom.monitor.tracker;

import com.duowan.sword.plugin.javaoom.monitor.tracker.model.SystemInfo;
import com.duowan.sword.plugin.s;
import com.duowan.sword.utils.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class g extends d {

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

    public g() {
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    @NotNull
    public String c() {
        return "reason_vss_oom";
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    public boolean d() {
        SystemInfo r0 = SystemInfo.a;
        SystemInfo.c r1 = r0.o();
        if (r0.p() == false) goto L5;
    L8:
        return false;
    L5:
        if (r1.c() <= a().getVssSizeThreshold()) goto L8;
        s.b("OOMMonitor_VssMemoryOOMTracker", "oom vss  < " + k.b.a.b(r1.c()) + "M", new Object[0]);
        return true;
    }
}
