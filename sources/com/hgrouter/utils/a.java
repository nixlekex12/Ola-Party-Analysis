package com.hgrouter.utils;

import android.os.SystemClock;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    @NotNull
    public static final C0480a c = null;

    @NotNull
    private final String a;
    private boolean b;

    /* JADX INFO: renamed from: com.hgrouter.utils.a$a, reason: collision with other inner class name */
    public static final class C0480a {
        private C0480a() {
        }

        public /* synthetic */ C0480a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new C0480a(null);
    }

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = r2;
    }

    private final void d() {
        if (this.b == true) goto L24;
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L6:
        if (this.b == true) goto L18;
        long r0 = 0;
        if (com.yy.base.a.c == false) goto L27;
        r0 = SystemClock.uptimeMillis();     // Catch: Throwable -> L21
    L27:
        a();     // Catch: Throwable -> L13
        this.b = true;     // Catch: Throwable -> L13
    L16:
        if (com.yy.base.a.c == false) goto L18;
        com.yy.base.a.l("LazyInitHelper", "%s init cost %s ms", new Object[]{this.a, Long.valueOf(SystemClock.uptimeMillis() - r0)});     // Catch: Throwable -> L21
    L13:
        th = move-exception;
        com.yy.base.a.h("LazyInitHelper", th);     // Catch: Throwable -> L21
    L18:
        Unit r1 = Unit.a;     // Catch: Throwable -> L21
        monitor-exit(this);
        return;
    }

    protected abstract void a();

    public final void b() {
        d();
    }

    public final void c() {
        d();
    }
}
