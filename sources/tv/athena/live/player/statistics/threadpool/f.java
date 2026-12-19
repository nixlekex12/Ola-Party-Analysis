package tv.athena.live.player.statistics.threadpool;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class f {
    private static final String h = null;

    @Nullable
    private static f i;
    public static final b j = null;
    private ExecutorService a;
    private ExecutorService b;
    private ScheduledExecutorService c;
    private d d;
    private tv.athena.live.player.statistics.threadpool.b e;
    private ScheduledExecutorService f;

    @NotNull
    private final e g;

    @Metadata
    static final class a implements ThreadFactory {
        public static final a a = null;

        static {
            a = new a();
        }

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        @NotNull
        public final Thread newThread(Runnable r4) {
            com.yy.base.taskexecutor.hook.f r0 = new com.yy.base.taskexecutor.hook.f(r4, "\u200btv.athena.live.player.statistics.threadpool.ThreadPool$1", "tv.athena.live.player.statistics.threadpool.ThreadPool$1#newThread");
            r0.setPriority(1);
            return r0;
        }
    }

    @Metadata
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final f a() {
            if (f.a() != null) goto L16;
            monitor-enter(f.class);
        L12:
            th = move-exception;
            throw th;
        L7:
            if (f.a() != null) goto L9;
            f.b(new f(null));     // Catch: Throwable -> L12
        L9:
            Unit r1 = Unit.a;     // Catch: Throwable -> L12
            monitor-exit(f.class);
        L16:
            return f.a();
        }
    }

    static {
        j = new b(null);
        String r0 = f.class.getSimpleName();
        Intrinsics.d(r0, "ThreadPool::class.java.simpleName");
        h = r0;
    }

    private f() {
        this.g = new e();
        if (tv.athena.live.player.statistics.threadpool.a.a() != null) goto L5;
        this.a = com.yy.base.taskexecutor.hook.a.d(5, "\u200btv.athena.live.player.statistics.threadpool.ThreadPool", "tv.athena.live.player.statistics.threadpool.ThreadPool#<init>");
        this.b = com.yy.base.taskexecutor.hook.a.h("\u200btv.athena.live.player.statistics.threadpool.ThreadPool", "tv.athena.live.player.statistics.threadpool.ThreadPool#<init>");
        this.c = com.yy.base.taskexecutor.hook.a.g(1, a.a, "\u200btv.athena.live.player.statistics.threadpool.ThreadPool", "tv.athena.live.player.statistics.threadpool.ThreadPool#<init>");
        return;
    L5:
        d r0 = tv.athena.live.player.statistics.threadpool.a.a();
        this.d = r0;
        if (r0 != null) goto L8;
        Intrinsics.r();
    L8:
        tv.athena.live.player.statistics.threadpool.b r1 = r0.a();
        this.e = r1;
        if (r1 != null) goto L13;
        this.b = com.yy.base.taskexecutor.hook.a.h("\u200btv.athena.live.player.statistics.threadpool.ThreadPool", "tv.athena.live.player.statistics.threadpool.ThreadPool#<init>");
        return;
    }

    public /* synthetic */ f(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ f a() {
        return i;
    }

    public static final /* synthetic */ void b(f r0) {
        i = r0;
    }

    private final ScheduledExecutorService d() {
        ScheduledExecutorService r0 = this.f;
        if (r0 == null) goto L5;
        return r0;
    L5:
        monitor-enter(this);
        ScheduledExecutorService r1 = this.f;     // Catch: Throwable -> L12
        if (r1 != null) goto L10;
        r1 = com.yy.base.taskexecutor.hook.a.f(1, "\u200btv.athena.live.player.statistics.threadpool.ThreadPool", "tv.athena.live.player.statistics.threadpool.ThreadPool#getSpareExecutor");     // Catch: Throwable -> L12
        this.f = r1;     // Catch: Throwable -> L12
    L10:
        monitor-exit(this);
        return r1;
    L12:
        th = move-exception;
        throw th;
    }

    public final void c(@Nullable Runnable r4) {
        d r0 = this.d;
        if (r0 == null) goto L11;
        if (r0 != null) goto L16;
        return;
    L16:
        r0.execute(r4, 0);     // Catch: Throwable -> L8
        return;
    L8:
        Executor r1 = d();
        if (r1 == null) goto L13;
    L14:
        r1.execute(r4);
        return;
    L13:
        Intrinsics.r();
        goto L14
    L11:
        r1 = this.a;
        if (r1 != null) goto L14;
        goto L13
    }
}
