package com.hago.kmmbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class GlobalDispatcher {

    @NotNull
    public static final GlobalDispatcher a = null;

    @NotNull
    private static final kotlin.j b = null;

    @NotNull
    private static final kotlin.j c = null;

    @NotNull
    private static final kotlin.j d = null;

    static {
        a = new GlobalDispatcher();
        b = kotlin.k.b(GlobalDispatcher$MAIN$2.INSTANCE);
        c = kotlin.k.b(GlobalDispatcher$IO$2.INSTANCE);
        d = kotlin.k.b(GlobalDispatcher$QUEUE$2.INSTANCE);
    }

    private GlobalDispatcher() {
    }

    @NotNull
    public final IODispatcher a() {
        return (IODispatcher) c.getValue();
    }

    @NotNull
    public final j b() {
        return (j) b.getValue();
    }

    @NotNull
    public final QueueDispatcher c() {
        return (QueueDispatcher) d.getValue();
    }
}
