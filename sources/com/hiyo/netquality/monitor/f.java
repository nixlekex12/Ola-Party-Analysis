package com.hiyo.netquality.monitor;

import com.hiyo.grace.a0;
import com.hiyo.grace.n0;
import com.hiyo.netquality.common.NetQualityTask;
import com.hiyo.netquality.config.NetRequestMonitorConfig;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class f implements n0.a {

    @NotNull
    private final com.hiyo.netquality.api.c a;

    @NotNull
    private final ArrayList<Long> b;

    @Nullable
    private Function0<Unit> c;

    @NotNull
    private volatile LinkedList<Boolean> d;

    public f(@NotNull com.hiyo.netquality.api.c r3) {
        Intrinsics.checkNotNullParameter(r3, "contextGetter");
        this.a = r3;
        this.b = r.g(new Long[]{32L, 404L});
        this.d = new LinkedList();
    }

    public static /* synthetic */ void a(f r0) {
        e(r0);
    }

    private final boolean c(long r3) {
        if (this.b.contains(Long.valueOf(r3)) == false) goto L6;
        return false;
    L6:
        if (f().getErrorCodeList().contains(Long.valueOf(r3)) == false) goto L8;
        return false;
    L8:
        return true;
    }

    private final synchronized void d() {
        monitor-enter(this);
        int r0 = 0;
        Iterator<T> r1 = this.d.iterator();     // Catch: Throwable -> L15
    L6:
        if (r1.hasNext() == false) goto L11;
        if (((Boolean) r1.next()).booleanValue() == true) goto L6;
        r0 = r0 + 1;     // Catch: Throwable -> L15
        goto L6
    L11:
        if (r0 <= f().getErrorLimit()) goto L13;
        NetQualityTask.a.execute(new e(this));     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private static final void e(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Function0<Unit> r2 = r1.c;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private final NetRequestMonitorConfig f() {
        return this.a.t().getNetRequestMonitorConfig();
    }

    private final void i() {
        int r0 = f().getErrorLimit();
        int r1 = this.d.size();
        if (r1 <= (r0 * 2)) goto L7;
        int r2 = 1;
    L5:
        if (r2 >= r0) goto L9;
        this.d.remove(r1 - r2);
        r2 = r2 + 1;
        goto L5
    L9:
        return;
    }

    @Override // com.hiyo.grace.n0.a
    public void b(@NotNull a0 r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "host");
        monitor-enter(this);
        this.d.addFirst(Boolean.TRUE);     // Catch: Throwable -> L7
        i();     // Catch: Throwable -> L7
        Unit r5 = Unit.a;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void g(@Nullable Function0<Unit> r1) {
        this.c = r1;
    }

    @Override // com.hiyo.grace.n0.a
    public void m(@NotNull a0 r2, @NotNull String r3, @NotNull String r4, @NotNull Throwable r5, long r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "host");
        Intrinsics.checkNotNullParameter(r5, "e");
        if (c(r6) == false) goto L11;
        monitor-enter(this);
        this.d.addFirst(Boolean.FALSE);     // Catch: Throwable -> L8
        d();     // Catch: Throwable -> L8
        i();     // Catch: Throwable -> L8
        Unit r7 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
