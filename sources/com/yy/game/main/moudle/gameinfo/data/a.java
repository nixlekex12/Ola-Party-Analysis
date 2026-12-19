package com.yy.game.main.moudle.gameinfo.data;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @NotNull
    private final String a;
    private final boolean b;

    public a(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ a(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    public final boolean a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }
}
