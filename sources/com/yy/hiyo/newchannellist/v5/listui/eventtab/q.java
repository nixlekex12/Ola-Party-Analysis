package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends com.yy.hiyo.newchannellist.l {

    @NotNull
    private final String x;
    private final boolean y;

    public q(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "title");
        this.x = r2;
        this.y = r3;
    }

    public /* synthetic */ q(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        this(r1, r2);
    }

    @NotNull
    public final String G() {
        return this.x;
    }

    public final boolean H() {
        return this.y;
    }
}
