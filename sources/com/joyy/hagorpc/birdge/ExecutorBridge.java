package com.joyy.hagorpc.birdge;

import kotlin.Metadata;
import kotlin.j;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ExecutorBridge {

    @NotNull
    public static final ExecutorBridge a = null;

    @NotNull
    private static final j b = null;

    @NotNull
    private static final j c = null;

    @NotNull
    private static final j d = null;

    static {
        a = new ExecutorBridge();
        b = k.b(ExecutorBridge$mMainExecutor$2.INSTANCE);
        c = k.b(ExecutorBridge$mSendExecutor$2.INSTANCE);
        d = k.b(ExecutorBridge$mReceiveExecutor$2.INSTANCE);
    }

    private ExecutorBridge() {
    }

    private final com.joyy.hagorpc.k a() {
        return (com.joyy.hagorpc.k) b.getValue();
    }

    private final com.joyy.hagorpc.k b() {
        return (com.joyy.hagorpc.k) d.getValue();
    }

    private final com.joyy.hagorpc.k c() {
        return (com.joyy.hagorpc.k) c.getValue();
    }

    @NotNull
    public final com.joyy.hagorpc.k d() {
        return a();
    }

    @NotNull
    public final com.joyy.hagorpc.k e() {
        return b();
    }

    @NotNull
    public final com.joyy.hagorpc.k f() {
        return c();
    }
}
