package com.yy.hiyo.newchannellist.v5.listui.holder;

import com.yy.hiyo.newchannellist.h0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends h0 {

    @NotNull
    private final String A;

    @NotNull
    private final String B;

    @NotNull
    private final String y;

    @NotNull
    private final String z;

    public b(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "title");
        Intrinsics.checkNotNullParameter(r3, "cover");
        Intrinsics.checkNotNullParameter(r4, "moreBtnText");
        Intrinsics.checkNotNullParameter(r5, "jumpUri");
        super(r5);
        this.y = r2;
        this.z = r3;
        this.A = r4;
        this.B = r5;
    }

    @NotNull
    public final String H() {
        return this.z;
    }

    @NotNull
    public final String I() {
        return this.A;
    }

    @NotNull
    public final String J() {
        return this.y;
    }
}
