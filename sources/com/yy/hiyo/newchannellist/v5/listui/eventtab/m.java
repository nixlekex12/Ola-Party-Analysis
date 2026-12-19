package com.yy.hiyo.newchannellist.v5.listui.eventtab;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends b {

    @NotNull
    private final List<l> x;

    public m(@NotNull List<l> r2) {
        Intrinsics.checkNotNullParameter(r2, "events");
        this.x = r2;
    }

    @NotNull
    public final List<l> G() {
        return this.x;
    }
}
