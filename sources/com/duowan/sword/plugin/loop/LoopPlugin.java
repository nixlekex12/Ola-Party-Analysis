package com.duowan.sword.plugin.loop;

import android.os.Handler;
import com.duowan.sword.plugin.Plugin;
import com.duowan.sword.plugin.loop.LoopPluginConfig;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class LoopPlugin<C extends LoopPluginConfig> extends Plugin<C> implements Callable<b> {

    @NotNull
    public static final a Companion = null;
    private volatile boolean mIsLoopStopped;
    private volatile boolean mIsPaused;

    @NotNull
    private final c mLoopRunnable;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static abstract class b {

        @Metadata
        public static final class a extends b {

            @NotNull
            public static final a a = null;

            static {
                a = new a();
            }

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.duowan.sword.plugin.loop.LoopPlugin$b$b, reason: collision with other inner class name */
        @Metadata
        public static final class C0305b extends b {

            @NotNull
            public static final C0305b a = null;

            static {
                a = new C0305b();
            }

            private C0305b() {
                super(null);
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class c implements Runnable {
        final /* synthetic */ LoopPlugin<C> a;

        c(LoopPlugin<C> r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
        L13:
            e = move-exception;
            if (t.f() == true) goto L18;
            s.b("LoopPlugin", "LoopRunnable run error: %s", new Object[]{e.getMessage()});
            return;
        L18:
            throw e;
        L3:
            if (Intrinsics.c(this.a.call(), b.C0305b.a) == false) goto L6;
            return;
        L6:
            if (LoopPlugin.access$getMIsLoopStopped$p(this.a) == false) goto L9;
            return;
        L9:
            if (LoopPlugin.access$getMIsPaused$p(this.a) == false) goto L11;
            return;
        L11:
            this.a.getLoopHandler().removeCallbacks(this);     // Catch: Exception -> L13
            this.a.getLoopHandler().postDelayed(this, this.a.getLoopInterval());     // Catch: Exception -> L13
        }
    }

    static {
        Companion = new a(null);
    }

    public LoopPlugin() {
        this.mIsLoopStopped = true;
        this.mLoopRunnable = new c(this);
    }

    public static final /* synthetic */ boolean access$getMIsLoopStopped$p(LoopPlugin r0) {
        return r0.mIsLoopStopped;
    }

    public static final /* synthetic */ boolean access$getMIsPaused$p(LoopPlugin r0) {
        return r0.mIsPaused;
    }

    public static /* synthetic */ void startLoop$default(LoopPlugin r0, boolean r1, long r2, int r4, Object r5) {
        if (r5 != null) goto L12;
        if ((r4 & 1) == 0) goto L7;
        r1 = false;
    L7:
        if ((r4 & 2) == 0) goto L9;
        r2 = 0;
    L9:
        r0.startLoop(r1, r2);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLoop");
    }

    public static /* synthetic */ void startLoop$default(LoopPlugin r0, boolean r1, boolean r2, long r3, int r5, Object r6) {
        if (r6 != null) goto L15;
        if ((r5 & 1) == 0) goto L7;
        r1 = true;
    L7:
        if ((r5 & 2) == 0) goto L10;
        r2 = false;
    L10:
        if ((r5 & 4) == 0) goto L12;
        r3 = 0;
    L12:
        r0.startLoop(r1, r2, r3);
        return;
    L15:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startLoop");
    }

    @NotNull
    protected Handler getLoopHandler() {
        return com.duowan.sword.plugin.loop.a.a.a();
    }

    protected long getLoopInterval() {
        return 120000;
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
        stopLoop();
    }

    @Override // com.duowan.sword.plugin.Plugin
    protected void onForeground(boolean r2) {
        super.onForeground(r2);
        if (t.g() == false) goto L8;
        if (r2 == false) goto L6;
        resumeLoop();
        return;
    L6:
        pauseLoop();
        return;
    }

    public void pauseLoop() {
        if (this.mIsLoopStopped == false) goto L5;
        return;
    L5:
        this.mIsPaused = true;
    }

    public void resumeLoop() {
        if (this.mIsLoopStopped == false) goto L5;
        return;
    L5:
        this.mIsPaused = false;
        startLoop(true, true, 0);
    }

    public void startLoop(boolean r2, long r3) {
        startLoop(true, r2, r3);
    }

    public void startLoop(boolean r3, boolean r4, long r5) {
        if (r3 == true) goto L17;
    L7:
        if (r4 == false) goto L9;
        getLoopHandler().postAtFrontOfQueue(this.mLoopRunnable);     // Catch: Exception -> L5
    L10:
        this.mIsLoopStopped = false;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (t.f() == true) goto L16;
        s.b("LoopPlugin", "startLoop error: %s", new Object[]{e.getMessage()});
        return;
    L16:
        throw e;
    L9:
        getLoopHandler().postDelayed(this.mLoopRunnable, r5);     // Catch: Exception -> L5
        goto L10
    L17:
        getLoopHandler().removeCallbacks(this.mLoopRunnable);     // Catch: Exception -> L5
        goto L7
    }

    public void stopLoop() {
        this.mIsLoopStopped = true;
        getLoopHandler().removeCallbacks(this.mLoopRunnable);
    }
}
