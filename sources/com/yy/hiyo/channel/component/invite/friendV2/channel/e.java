package com.yy.hiyo.channel.component.invite.friendV2.channel;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final long e;
    private boolean f;

    public e(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, long r6) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, "cvId");
        Intrinsics.checkNotNullParameter(r4, "cover");
        Intrinsics.checkNotNullParameter(r5, "name");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.d;
    }

    public final boolean d() {
        return this.f;
    }

    public final void e(boolean r1) {
        this.f = r1;
    }
}
