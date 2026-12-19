package kotlinx.coroutines.scheduling;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmField;
import kotlinx.coroutines.internal.e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class k {

    @JvmField
    @NotNull
    public static final String a = null;

    @JvmField
    public static final long b = 0;

    @JvmField
    public static final int c = 0;

    @JvmField
    public static final int d = 0;

    @JvmField
    public static final long e = 0;

    @JvmField
    @NotNull
    public static f f;

    @JvmField
    @NotNull
    public static final h g = null;

    @JvmField
    @NotNull
    public static final h h = null;

    static {
        a = e0.e("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");
        b = e0.h("kotlinx.coroutines.scheduler.resolution.ns", 100000, 0, 0, 12, null);
        c = e0.g("kotlinx.coroutines.scheduler.core.pool.size", kotlin.ranges.l.c(e0.a(), 2), 1, 0, 8, null);
        d = e0.g("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4, null);
        e = TimeUnit.SECONDS.toNanos(e0.h("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 0, 0, 12, null));
        f = d.a;
        g = new i(0);
        h = new i(1);
    }
}
