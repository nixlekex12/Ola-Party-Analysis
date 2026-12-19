package com.hgrouter.history;

import com.hgrouter.utils.RecyclerLruCache;
import java.util.WeakHashMap;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@JvmName
public final class HistoryRecorder {
    private static long a = 0;
    private static int b = 30;

    @NotNull
    private static final RecyclerLruCache<String, b> c = null;

    @NotNull
    private static final WeakHashMap<String, b> d = null;

    static {
        RecyclerLruCache<String, b> r0 = new RecyclerLruCache(b);
        r0.a(HistoryRecorder$mCacher$1$1.INSTANCE);
        c = r0;
        d = new WeakHashMap();
    }

    public static final /* synthetic */ WeakHashMap a() {
        return d;
    }

    @Nullable
    public static final synchronized b b(@NotNull b r6) {
        monitor-enter(HistoryRecorder.class);
        Intrinsics.checkNotNullParameter(r6, "event");     // Catch: Throwable -> L7
        RecyclerLruCache<String, b> r1 = c;     // Catch: Throwable -> L7
        long r2 = a;     // Catch: Throwable -> L7
        a = 1 + r2;     // Catch: Throwable -> L7
        b r7 = r1.put(String.valueOf(r2), r6);     // Catch: Throwable -> L7
        monitor-exit(HistoryRecorder.class);
        return r7;
    L7:
        th = move-exception;
        throw th;
    }
}
