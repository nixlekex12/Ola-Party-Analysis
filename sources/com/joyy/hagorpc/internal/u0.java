package com.joyy.hagorpc.internal;

import com.joyy.hagorpc.RPCCallException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public interface u0 {
    void b(@NotNull RPCRequest r1);

    void c(@NotNull RPCRequest r1, @NotNull RPCCallException r2);
}
