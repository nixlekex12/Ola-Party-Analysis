package com.yy.hiyo.channel.creator.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private String a;

    @Nullable
    private String b;

    @Nullable
    private final String c;

    public d(@NotNull String r2, @Nullable String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "roomName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Nullable
    public final String a() {
        return this.b;
    }

    @Nullable
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final void d(@Nullable String r1) {
        this.b = r1;
    }

    public final void e(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }
}
