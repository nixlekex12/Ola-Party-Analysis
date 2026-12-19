package com.yy.appbase.http.duplicator;

import com.hiyo.grace.Grace;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.e;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class GraceTrimMemoryWatcher {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final t notify = null;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new Companion(null);
        notify = new b();
    }

    public GraceTrimMemoryWatcher() {
    }

    public static /* synthetic */ void a(y r0) {
        notify$lambda$1(r0);
    }

    public static /* synthetic */ void b() {
        registerNotify$lambda$0();
    }

    private static final void notify$lambda$1(y r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        Grace.n.d();
    }

    private static final void registerNotify$lambda$0() {
        z r0 = z.i();
        int r1 = e.p;
        t r2 = notify;
        r0.p(r1, r2);
        z.i().p(e.r, r2);
        z.i().p(e.o, r2);
    }

    public final void registerNotify() {
        u.W(new a());
    }
}
