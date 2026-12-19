package com.duowan.sword.plugin.javaoom;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class PluginConstants {

    @NotNull
    public static final PluginConstants a = null;
    private static final long b = 0;
    private static final long c = 0;
    private static final long d = 0;
    private static volatile boolean e;

    @NotNull
    private static String f;

    @NotNull
    private static final j g = null;

    @NotNull
    private static final j h = null;

    @NotNull
    private static final j i = null;

    static {
        a = new PluginConstants();
        TimeUnit r0 = TimeUnit.MINUTES;
        b = r0.toMillis(20);
        c = r0.toMillis(1);
        d = r0.toMillis(1);
        f = "";
        g = k.b(PluginConstants$DEFAULT_HEAP_THRESHOLD$2.INSTANCE);
        h = k.b(PluginConstants$DEFAULT_THREAD_THRESHOLD$2.INSTANCE);
        i = k.b(PluginConstants$ROM$2.INSTANCE);
    }

    private PluginConstants() {
    }

    @NotNull
    public static final String g() {
        return (String) i.getValue();
    }

    public final long a() {
        return c;
    }

    public final long b() {
        return b;
    }

    public final float c() {
        return ((Number) g.getValue()).floatValue();
    }

    public final int d() {
        return ((Number) h.getValue()).intValue();
    }

    public final long e() {
        return d;
    }

    @NotNull
    public final String f() {
        return f;
    }

    public final void h(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        f = r2;
    }

    public final void i(boolean r1) {
        e = r1;
    }
}
