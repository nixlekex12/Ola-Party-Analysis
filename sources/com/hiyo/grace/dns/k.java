package com.hiyo.grace.dns;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class k implements com.yy.gslbsdk.thread.b.e {

    @NotNull
    public static final a d = null;
    private static final int e = 0;

    @NotNull
    private final f a;

    @NotNull
    private final kotlinx.atomicfu.c b;

    @NotNull
    private final ArrayList<b> c;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    private static final class b implements Runnable {

        @NotNull
        private final k a;

        @Nullable
        private final Runnable b;

        public b(@NotNull k r2, @Nullable Runnable r3) {
            Intrinsics.checkNotNullParameter(r2, "mExecutor");
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable r0 = this.b;     // Catch: Throwable -> L14
            if (r0 == null) goto L5;
            r0.run();     // Catch: Throwable -> L14
        L5:
            k r1 = this.a;     // Catch: Throwable -> L14
            monitor-enter(r1);     // Catch: Throwable -> L14
            k.a(this.a).d("GSLBDnsExecutor", "gslb runnable finish, next size: " + k.b(this.a).size());     // Catch: Throwable -> L11
            Unit r2 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(r1);     // Catch: Throwable -> L14
            k.c(this.a, this);     // Catch: Throwable -> L14
            return;
        L11:
            th = move-exception;
            throw th;     // Catch: Throwable -> L14
        L14:
            th = move-exception;
            k.a(this.a).e("GSLBDnsExecutor", "gslb runnable run error", th);
            k.c(this.a, this);
            throw th;
        }
    }

    static {
        d = new a(null);
        if (Runtime.getRuntime().availableProcessors() < 4) goto L5;
        int r0 = 12;
    L6:
        e = r0;
        return;
    L5:
        r0 = 8;
        goto L6
    }

    public k(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        this.a = r2;
        this.b = kotlinx.atomicfu.b.c(0);
        this.c = new ArrayList(0);
    }

    public static final /* synthetic */ f a(k r0) {
        return r0.a;
    }

    public static final /* synthetic */ ArrayList b(k r0) {
        return r0.c;
    }

    public static final /* synthetic */ void c(k r0, b r1) {
        r0.e(r1);
    }

    private final void d() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if ((!this.c.isEmpty()) == true) goto L6;
    L10:
        b r0 = null;
    L11:
        Unit r1 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(this);
        if (r0 == null) goto L21;
        this.a.pool().execute(r0);
        return;
    L21:
        return;
    L6:
        if (this.b.e() >= e) goto L10;
        r0 = this.c.get(0);     // Catch: Throwable -> L16
        this.c.remove(0);     // Catch: Throwable -> L16
        if (r0 == null) goto L11;
        this.b.f();     // Catch: Throwable -> L16
        goto L11
    }

    private final void e(b r1) {
        this.b.b();
        d();
    }

    @Override // com.yy.gslbsdk.thread.b.e
    public boolean addTask(@NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r3, "task");
        monitor-enter(this);
        this.c.add(new b(this, r3));     // Catch: Throwable -> L8
        monitor-exit(this);
        d();
        return true;
    L8:
        th = move-exception;
        throw th;
    }
}
