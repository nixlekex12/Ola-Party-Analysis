package com.yy.hiyo.im.session.base.data;

import com.yy.appbase.data.oas.OfficialAccountsDb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    private final String a;
    private final long b;

    @NotNull
    private final String c;
    private final long d;

    @NotNull
    private final OfficialAccountsDb e;

    @Nullable
    private String f;

    public b(@NotNull String r2, long r3, @NotNull String r5, long r6, @NotNull OfficialAccountsDb r8) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        Intrinsics.checkNotNullParameter(r5, "seqId");
        Intrinsics.checkNotNullParameter(r8, "oasDb");
        this.a = r2;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r8;
    }

    public final long a() {
        return this.d;
    }

    @NotNull
    public final OfficialAccountsDb b() {
        return this.e;
    }

    @Nullable
    public final String c() {
        return this.f;
    }

    public final long d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    @NotNull
    public final String f() {
        return this.a;
    }

    public final void g(@Nullable String r1) {
        this.f = r1;
    }
}
