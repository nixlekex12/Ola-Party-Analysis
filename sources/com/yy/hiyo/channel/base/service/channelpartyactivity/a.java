package com.yy.hiyo.channel.base.service.channelpartyactivity;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private String c;

    public a(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "aidId");
        this.a = r2;
        this.b = r3;
        this.c = "";
    }

    public /* synthetic */ a(String r1, int r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = 0;
    L5:
        this(r1, r2);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }
}
