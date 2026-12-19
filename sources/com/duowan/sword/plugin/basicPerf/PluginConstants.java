package com.duowan.sword.plugin.basicPerf;

import kotlin.Metadata;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class PluginConstants {

    @NotNull
    public static final PluginConstants a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @NotNull
    private static final j d = null;

    static {
        a = new PluginConstants();
        b = k.b(PluginConstants$DEFAULT_HEAP_THRESHOLD$2.INSTANCE);
        c = k.b(PluginConstants$DEFAULT_THREAD_THRESHOLD$2.INSTANCE);
        d = k.b(PluginConstants$ROM$2.INSTANCE);
    }

    private PluginConstants() {
    }

    @NotNull
    public static final String b() {
        return (String) d.getValue();
    }

    public final int a() {
        return ((Number) c.getValue()).intValue();
    }
}
