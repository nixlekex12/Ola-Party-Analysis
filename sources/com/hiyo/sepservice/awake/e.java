package com.hiyo.sepservice.awake;

import com.hiyo.gamebase.GameBaseThreadHandler;
import com.hiyo.sepservice.service.GameServiceManager;
import com.inmobi.commons.core.configs.CrashConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class e {

    @NotNull
    private static final a c = null;
    private volatile boolean a;

    @Nullable
    private f b;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public e() {
    }

    public static /* synthetic */ void a(e r0) {
        j(r0);
    }

    public static /* synthetic */ void b(e r0) {
        f(r0);
    }

    public static /* synthetic */ void c(e r0) {
        e(r0);
    }

    private final void d() {
        GameBaseThreadHandler.a.d(new b(this));
    }

    private static final void e(final e r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.a == false) goto L6;
        GameServiceManager.a.g();
        GameBaseThreadHandler.a.e(new c(r4), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        return;
    }

    private static final void f(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
    }

    private final void i() {
        if (this.b == null) goto L5;
        return;
    L5:
        if (this.a == false) goto L10;
        this.b = new f(new d(this));
        return;
    }

    private static final void j(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d();
        r1.b = null;
    }

    private final synchronized void k() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.a == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.a = true;     // Catch: Throwable -> L11
        d();     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    public final void g() {
        k();
        com.hiyo.gamebase.log.a.a("WatchDog", "onStart", new Object[0]);
    }

    public final void h() {
        f r0 = this.b;
        if (r0 == null) goto L6;
        r0.c();
    L6:
        this.b = null;
        this.a = false;
        com.hiyo.gamebase.log.a.a("WatchDog", "onStop", new Object[0]);
    }
}
