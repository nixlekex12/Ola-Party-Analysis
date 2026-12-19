package com.hgrouter.lifecycle.flow;

import com.hgrouter.HgRouter;
import com.hgrouter.history.HistoryRecorder;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public class e {
    private final boolean a;

    @NotNull
    private final String b;

    @Nullable
    private final Runnable c;
    private volatile int d;

    @NotNull
    private final HashSet<String> e;

    public e(boolean r7, @NotNull String r8, @NotNull String r9, @Nullable Runnable r10) {
        Intrinsics.checkNotNullParameter(r8, "taskName");
        Intrinsics.checkNotNullParameter(r9, "dependsOn");
        this.a = r7;
        this.b = r8;
        this.c = r10;
        this.e = new HashSet();
        Iterator r11 = h.J0(r9, new String[]{","}, false, 0, 6, null).iterator();
    L4:
        if (r11.hasNext() == false) goto L9;
        String r12 = (String) r11.next();
        if ((!h.C(r12)) == false) goto L4;
        this.e.add(h.f1(r12).toString());
        goto L4
    L9:
        if (this.e.contains(this.b) == true) goto L19;
        if (this.e.isEmpty() == true) goto L13;
        return;
    L13:
        if (Intrinsics.c(this.b, "HgRouter_Flow_Task_Initialization") == false) goto L15;
        return;
    L15:
        if (Intrinsics.c(this.b, "HgRouter_Before_Flow_Task_Initialization") == true) goto L27;
        this.e.add("HgRouter_Flow_Task_Initialization");
        return;
    L27:
        return;
    L19:
        throw new IllegalArgumentException("HgRouter::Task::The task cannot depend on himself : " + this.b);
    }

    public static /* synthetic */ void a(e r0) {
        j(r0);
    }

    public static /* synthetic */ void b(e r0) {
        i(r0);
    }

    private static final void i(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Runnable r0 = r1.c;
        if (r0 == null) goto L5;
        r0.run();
    L5:
        r1.d = 2;
        HgRouter.e().p();
    }

    private static final void j(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Runnable r0 = r1.c;
        if (r0 == null) goto L5;
        r0.run();
    L5:
        r1.d = 2;
        HgRouter.e().p();
    }

    public final boolean c() {
        return this.a;
    }

    @NotNull
    public final HashSet<String> d() {
        return this.e;
    }

    protected final int e() {
        return this.d;
    }

    @NotNull
    public final String f() {
        return this.b;
    }

    public final boolean g() {
        if (this.d != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean h() {
        if (this.d != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public void k() {
        if (h() == false) goto L29;
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L6:
        if (h() == false) goto L23;
        this.d = 1;     // Catch: Throwable -> L26
        if (com.yy.base.a.b == false) goto L18;
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L26
        r0.append("Task ");     // Catch: Throwable -> L26
        r0.append(this.b);     // Catch: Throwable -> L26
        r0.append(" on ");     // Catch: Throwable -> L26
        if (this.a == false) goto L12;
        String r2 = "Async";
    L13:
        r0.append(r2);     // Catch: Throwable -> L26
        r0.append("Thread");     // Catch: Throwable -> L26
        if ((this.c instanceof b) == false) goto L16;
        String r3 = " Exec " + ((b) this.c).N7() + '.';     // Catch: Throwable -> L26
    L17:
        r0.append(r3);     // Catch: Throwable -> L26
        String r1 = r0.toString();     // Catch: Throwable -> L26
        com.yy.base.a.l("FlowTask", r1, new Object[0]);     // Catch: Throwable -> L26
        HistoryRecorder.b(new com.hgrouter.history.a(r1));     // Catch: Throwable -> L26
    L20:
        if (this.a == false) goto L22;
        com.yy.base.f.e(new c(this));     // Catch: Throwable -> L26
        goto L23
    L22:
        com.yy.base.f.i(new d(this));     // Catch: Throwable -> L26
        goto L23
    L16:
        r3 = ".";
        goto L17
    L12:
        r2 = "Main";
        goto L13
    L18:
        com.yy.base.a.l("FlowTask", "Task " + this.b, new Object[0]);     // Catch: Throwable -> L26
    L23:
        Unit r4 = Unit.a;     // Catch: Throwable -> L26
        monitor-exit(this);
        return;
    }

    protected final void l(int r1) {
        this.d = r1;
    }
}
