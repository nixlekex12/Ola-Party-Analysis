package com.yy.hiyo.channel.plugins.multivideo.mainpage.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final List<String> c;
    private final long d;

    public c(@NotNull String r2, @NotNull String r3, @NotNull List<String> r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "id");
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "avatarList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final long b() {
        return this.d;
    }
}
