package com.hiyo.sepservice.awake;

import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import com.apm.insight.b.l;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class f implements MessageQueue.IdleHandler {

    @NotNull
    private static final a b = null;

    @Deprecated
    @Nullable
    private static MessageQueue c;

    @NotNull
    private final Runnable a;

    @Metadata
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ MessageQueue a(a r0) {
            return r0.b();
        }

        private final MessageQueue b() {
            if (f.a() != null) goto L6;
            f.b(c());
        L6:
            return f.a();
        }

        private final MessageQueue c() {
            Looper r0 = Looper.getMainLooper();
            if (Build.VERSION.SDK_INT >= 23) goto L5;
            Result.a r1 = Result.Companion;     // Catch: Throwable -> L12
            Object r2 = com.hiyo.gamebase.utils.a.a(r0, "mQueue");     // Catch: Throwable -> L12
            if (r2 == null) goto L11;
            return (MessageQueue) r2;
        L11:
            throw new NullPointerException("null cannot be cast to non-null type android.os.MessageQueue");     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            Result.a r3 = Result.Companion;
            Throwable r4 = Result.m829exceptionOrNullimpl(Result.m826constructorimpl(n.a(th)));
            if (r4 == null) goto L19;
            com.hiyo.gamebase.log.a.b("GameServiceIdleHandler", "init", r4, new Object[0]);
            return null;
        L19:
            return null;
        L5:
            return l.a(r0);
        }
    }

    static {
        b = new a(null);
    }

    public f(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "r");
        this.a = r2;
        MessageQueue r3 = a.a(b);
        if (r3 == null) goto L7;
        r3.addIdleHandler(this);
        return;
    }

    public static final /* synthetic */ MessageQueue a() {
        return c;
    }

    public static final /* synthetic */ void b(MessageQueue r0) {
        c = r0;
    }

    public final void c() {
        MessageQueue r0 = a.a(b);
        if (r0 == null) goto L7;
        r0.removeIdleHandler(this);
        return;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        com.hiyo.gamebase.log.a.a("GameServiceIdleHandler", "run action", new Object[0]);
        this.a.run();
        return false;
    }
}
