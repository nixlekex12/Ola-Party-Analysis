package com.duowan.sword.plugin.javaoom.monitor.tracker;

import android.system.Os;
import com.duowan.sword.plugin.javaoom.monitor.OOMFileManager;
import com.duowan.sword.plugin.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class b extends d {

    @NotNull
    public static final a d = null;
    private int b;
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

    public b() {
    }

    private final void e() {
        int r0 = 0;
        s.f("OOMMonitor_FdOOMTracker", "over threshold dumpFdIfNeed", new Object[0]);
        if (this.c <= a().getMaxOverThresholdCount()) goto L36;
        return;
    L36:
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L7
        Object r2 = Result.m826constructorimpl(new File("/proc/self/fd").listFiles());     // Catch: Throwable -> L7
    L10:
        if (Result.m829exceptionOrNullimpl(r2) == null) goto L13;
        s.f("OOMMonitor_FdOOMTracker", "/proc/self/fd child files is empty", new Object[0]);
        r2 = new File[0];
    L13:
        File[] r3 = (File[]) r2;
        if (r3 == null) goto L27;
        Collection r4 = new ArrayList(r3.length);
        int r5 = r3.length;
    L16:
        if (r0 >= r5) goto L28;
        File r6 = r3[r0];
        Result.a r7 = Result.Companion;     // Catch: Throwable -> L20
        Object r8 = Result.m826constructorimpl(Os.readlink(r6.getPath()));     // Catch: Throwable -> L20
    L23:
        if (Result.m829exceptionOrNullimpl(r8) == null) goto L26;
        r8 = "failed to read link " + r6.getPath();
    L26:
        r4.add((String) r8);
        r0 = r0 + 1;
    L20:
        th = move-exception;
        Result.a r9 = Result.Companion;
        r8 = Result.m826constructorimpl(n.a(th));
    L28:
        File r10 = OOMFileManager.c(OOMFileManager.f());
        Result.a r11 = Result.Companion;     // Catch: Throwable -> L31
        kotlin.io.g.n(r10, r.r0(r.I0(r4), ",", null, null, 0, null, null, 62, null), null, 2, null);     // Catch: Throwable -> L31
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L31
        return;
    L31:
        th = move-exception;
        Result.a r12 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    L27:
        r4 = r.m();
    L7:
        th = move-exception;
        Result.a r13 = Result.Companion;
        r2 = Result.m826constructorimpl(n.a(th));
        goto L10
    }

    private final int f() {
        File[] r0 = new File("/proc/self/fd").listFiles();
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.length;
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    @NotNull
    public String c() {
        return "reason_fd_oom";
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    public boolean d() {
        int r0 = f();
        if (r0 > a().getFdThreshold()) goto L5;
    L7:
        g();
    L8:
        this.b = r0;
        if (this.c < a().getMaxOverThresholdCount()) goto L12;
        return true;
    L12:
        return false;
    L5:
        if (r0 < (this.b - 50)) goto L7;
        int r1 = this.c + 1;
        this.c = r1;
        s.f("OOMMonitor_FdOOMTracker", "[meet condition] overThresholdCount: " + r1 + ", fdCount: " + r0, new Object[0]);
        e();
        goto L8
    }

    public void g() {
        this.b = 0;
        this.c = 0;
    }
}
