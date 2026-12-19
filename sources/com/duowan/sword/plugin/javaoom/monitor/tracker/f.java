package com.duowan.sword.plugin.javaoom.monitor.tracker;

import com.duowan.sword.plugin.javaoom.monitor.OOMFileManager;
import com.duowan.sword.plugin.javaoom.monitor.tracker.model.SystemInfo;
import com.duowan.sword.plugin.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class f extends d {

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

    public f() {
    }

    private final void e() {
        s.f("OOMMonitor_ThreadOOMTracker", "over threshold dumpThreadIfNeed", new Object[0]);
        if (this.c <= a().getMaxOverThresholdCount()) goto L44;
        return;
    L44:
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L7
        Object r2 = Result.m826constructorimpl(new File("/proc/self/task").listFiles());     // Catch: Throwable -> L7
    L10:
        if (Result.m829exceptionOrNullimpl(r2) == null) goto L13;
        s.f("OOMMonitor_ThreadOOMTracker", "/proc/self/task child files is empty", new Object[0]);
        r2 = new File[0];
    L13:
        File[] r3 = (File[]) r2;
        if (r3 == null) goto L35;
        ArrayList r5 = new ArrayList(r3.length);
        int r6 = r3.length;
        int r7 = 0;
    L17:
        if (r7 >= r6) goto L28;
        File r9 = r3[r7];
        Result.a r10 = Result.Companion;     // Catch: Throwable -> L21
        Object r8 = Result.m826constructorimpl(kotlin.io.g.k(new File(r9, "comm"), null, 1, null));     // Catch: Throwable -> L21
    L23:
        Throwable r11 = Result.m829exceptionOrNullimpl(r8);
        if (r11 == null) goto L27;
        r8 = "failed to read " + r11 + "/comm";
    L27:
        r5.add((String) r8);
        r7 = r7 + 1;
    L21:
        th = move-exception;
        Result.a r12 = Result.Companion;
        r8 = Result.m826constructorimpl(n.a(th));
        goto L23
    L28:
        Collection r4 = new ArrayList(r.w(r5, 10));
        Iterator r13 = r5.iterator();
    L30:
        if (r13.hasNext() == false) goto L36;
        String r14 = (String) r13.next();
        if (h.y(r14, "\n", false, 2, null) == false) goto L34;
        r14 = r14.substring(0, r14.length() - 1);
        Intrinsics.checkNotNullExpressionValue(r14, "this as java.lang.String…ing(startIndex, endIndex)");
    L34:
        r4.add(r14);
    L36:
        Collection r15 = r4;
        s.f("OOMMonitor_ThreadOOMTracker", "threadNames = " + r15, new Object[0]);
        File r0 = OOMFileManager.c(OOMFileManager.j());
        Result.a r16 = Result.Companion;     // Catch: Throwable -> L39
        kotlin.io.g.n(r0, r.r0(r15, ",", null, null, 0, null, null, 62, null), null, 2, null);     // Catch: Throwable -> L39
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L39
        return;
    L39:
        th = move-exception;
        Result.a r17 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    L35:
        r4 = r.m();
    L7:
        th = move-exception;
        Result.a r18 = Result.Companion;
        r2 = Result.m826constructorimpl(n.a(th));
        goto L10
    }

    private final int f() {
        return SystemInfo.a.o().b();
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    @NotNull
    public String c() {
        return "reason_thread_oom";
    }

    @Override // com.duowan.sword.plugin.javaoom.monitor.tracker.d
    public boolean d() {
        int r0 = f();
        if (r0 > a().getThreadThreshold()) goto L5;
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
        s.f("OOMMonitor_ThreadOOMTracker", "[meet condition] overThresholdCount:" + r1 + ", threadCount: " + r0, new Object[0]);
        e();
        goto L8
    }

    public void g() {
        this.b = 0;
        this.c = 0;
    }
}
