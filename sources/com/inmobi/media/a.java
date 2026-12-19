package com.inmobi.media;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends s3 {
    public final long b;

    @NotNull
    public final RunnableC0562a c;

    @NotNull
    public final AtomicBoolean d;

    @NotNull
    public final AtomicBoolean e;

    @NotNull
    public Handler f;

    @Nullable
    public ScheduledExecutorService g;

    /* JADX INFO: renamed from: com.inmobi.media.a$a, reason: collision with other inner class name */
    public final class RunnableC0562a implements Runnable {
        public final /* synthetic */ a a;

        public RunnableC0562a(a r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.d.get() == true) goto L5;
            return;
        L5:
            if (this.a.f.hasMessages(2023) == false) goto L11;
            this.a.f.removeMessages(2023);
            if (a.a(this.a) == true) goto L11;
            if (this.a.e.get() == false) goto L11;
            this.a.getClass();
            StackTraceElement[] r0 = Looper.getMainLooper().getThread().getStackTrace();
            s3.a r2 = this.a.a;
            Intrinsics.checkNotNullExpressionValue(r0, "stacktrace");
            r2.a(new ff(r0));
        L11:
            this.a.e.getAndSet(true);
            this.a.f.sendEmptyMessage(2023);
        }
    }

    public a(long r2, @NotNull s3.a r4) {
        Intrinsics.checkNotNullParameter(r4, "listener");
        super(r4);
        this.b = r2;
        this.c = new RunnableC0562a(this);
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new Handler(Looper.getMainLooper());
    }

    public static final boolean a(a r0) {
        r0.getClass();
        if (Debug.isDebuggerConnected() == false) goto L5;
    L8:
        return true;
    L5:
        if (Debug.waitingForDebugger() == true) goto L8;
        return false;
    }

    public static final void b(a r10) {
        Intrinsics.checkNotNullParameter(r10, "this$0");
        if (r10.d.getAndSet(true) == true) goto L14;
        ScheduledExecutorService r1 = r10.g;
        if (r1 != null) goto L7;
        ScheduledFuture<?> r0 = null;
    L8:
        if (r0 != null) goto L15;
        ScheduledExecutorService r3 = com.yy.base.taskexecutor.hook.a.k(new q5("ANRWatchDog"), "\u200bcom.inmobi.media.a", "com.inmobi.media.a#b");
        r10.g = r3;
        if (r3 == null) goto L16;
        r3.scheduleAtFixedRate(r10.c, 0, r10.b, TimeUnit.MILLISECONDS);
        return;
    L16:
        return;
    L15:
        return;
    L7:
        r0 = r1.scheduleAtFixedRate(r10.c, 0, r10.b, TimeUnit.MILLISECONDS);
        goto L8
    }

    @Override // com.inmobi.media.s3
    public void a() {
        me.a(new nf(this));
    }

    @Override // com.inmobi.media.s3
    public void b() {
        if (this.d.getAndSet(false) == false) goto L10;
        this.d.set(false);
        this.e.set(false);
        ScheduledExecutorService r0 = this.g;
        if (r0 == null) goto L8;
        r0.shutdown();
    L8:
        this.g = null;
        return;
    }
}
