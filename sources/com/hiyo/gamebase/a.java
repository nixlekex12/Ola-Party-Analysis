package com.hiyo.gamebase;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    @Nullable
    private static Function2<? super String, ? super String, Unit> b;

    static {
        a = new a();
    }

    private a() {
    }

    public final void a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "key");
        Intrinsics.checkNotNullParameter(r3, "value");
        Function2<? super String, ? super String, Unit> r0 = b;
        if (r0 == null) goto L7;
        r0.invoke(r2, r3);
        return;
    }

    public final void b(@Nullable Function2<? super String, ? super String, Unit> r1) {
        b = r1;
    }
}
