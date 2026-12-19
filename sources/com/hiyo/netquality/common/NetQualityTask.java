package com.hiyo.netquality.common;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.hiyo.grace.Grace;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class NetQualityTask implements Executor {

    @NotNull
    public static final NetQualityTask a = null;

    @NotNull
    private static final ConcurrentHashMap<Integer, CopyOnWriteArrayList<a>> b = null;

    @NotNull
    private static final j c = null;

    @NotNull
    private static final Handler d = null;

    @Metadata
    public interface a {
        void a(@NotNull Message r1);
    }

    @Metadata
    private static final class b implements Runnable {

        @NotNull
        private final Runnable a;

        public b(@NotNull Runnable r2) {
            Intrinsics.checkNotNullParameter(r2, "r");
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (Grace.n.c() == false) goto L10;
            this.a.run();
            return;
        L10:
            Result.a r0 = Result.Companion;     // Catch: Throwable -> L7
            this.a.run();     // Catch: Throwable -> L7
            Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            Result.a r1 = Result.Companion;
            Result.m826constructorimpl(n.a(th));
        }
    }

    static {
        a = new NetQualityTask();
        b = new ConcurrentHashMap();
        c = k.b(NetQualityTask$executor$2.INSTANCE);
        d = new Handler(Looper.getMainLooper());
    }

    private NetQualityTask() {
    }

    public static final /* synthetic */ ConcurrentHashMap a() {
        return b;
    }

    private final NetQualityTask$executor$2.a b() {
        return (NetQualityTask$executor$2.a) c.getValue();
    }

    public final void c(@NotNull Runnable r2) {
        Intrinsics.checkNotNullParameter(r2, "runnable");
        d.post(r2);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r3, "runnable");
        b().post(new b(r3));
    }
}
