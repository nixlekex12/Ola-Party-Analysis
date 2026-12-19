package com.duowan.sword.plugin.monitor.base;

import kotlin.Metadata;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class MonitorConstants {

    @NotNull
    public static final MonitorConstants a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @NotNull
    private static final j d = null;

    @NotNull
    private static final j e = null;

    static {
        a = new MonitorConstants();
        b = k.b(MonitorConstants$DEFAULT_HEAP_THRESHOLD$2.INSTANCE);
        c = k.b(MonitorConstants$DEFAULT_NORMAL_HEAP_THRESHOLD$2.INSTANCE);
        d = k.b(MonitorConstants$DEFAULT_THREAD_THRESHOLD$2.INSTANCE);
        e = k.b(MonitorConstants$ROM$2.INSTANCE);
    }

    private MonitorConstants() {
    }

    @NotNull
    public static final String d() {
        return (String) e.getValue();
    }

    public final float a() {
        return ((Number) b.getValue()).floatValue();
    }

    public final float b() {
        return ((Number) c.getValue()).floatValue();
    }

    public final int c() {
        return ((Number) d.getValue()).intValue();
    }
}
