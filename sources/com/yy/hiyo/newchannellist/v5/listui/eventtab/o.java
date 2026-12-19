package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends b {

    @NotNull
    private final List<n> A;

    @NotNull
    private final String x;

    @NotNull
    private final String y;

    @NotNull
    private final String z;

    public o(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull List<n> r5) {
        Intrinsics.checkNotNullParameter(r2, "bgUrl");
        Intrinsics.checkNotNullParameter(r3, "title");
        Intrinsics.checkNotNullParameter(r4, "jumpUri");
        Intrinsics.checkNotNullParameter(r5, "events");
        this.x = r2;
        this.y = r3;
        this.z = r4;
        this.A = r5;
    }

    @NotNull
    public final String G() {
        return this.x;
    }

    @NotNull
    public final List<n> H() {
        return this.A;
    }
}
