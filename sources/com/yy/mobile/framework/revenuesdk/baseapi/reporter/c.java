package com.yy.mobile.framework.revenuesdk.baseapi.reporter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class c {

    @NotNull
    private final String a;
    private final float b;

    @Nullable
    private final b c;

    public c(@NotNull String r2, float r3, @Nullable b r4) {
        Intrinsics.checkNotNullParameter(r2, "appName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final float b() {
        return this.b;
    }

    @Nullable
    public final b c() {
        return this.c;
    }
}
