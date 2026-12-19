package com.joyy.hagorpc.birdge;

import com.joyy.hagorpc.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class ExecutorFactory {

    @NotNull
    public static final ExecutorFactory a = null;

    static {
        a = new ExecutorFactory();
    }

    private ExecutorFactory() {
    }

    @NotNull
    public final k a() {
        return new ExecutorFactory$createMain$1();
    }

    @NotNull
    public final k b(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        return new ExecutorFactory$createQueue$1(r2);
    }
}
