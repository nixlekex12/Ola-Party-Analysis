package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class n9 extends o8 {

    @NotNull
    public final m9 x;
    public boolean y;

    public n9(@NotNull String r9, @NotNull String r10, @NotNull p8 r11, @NotNull m9 r12) {
        Intrinsics.checkNotNullParameter(r9, "assetId");
        Intrinsics.checkNotNullParameter(r10, "assetName");
        Intrinsics.checkNotNullParameter(r11, "assetStyle");
        Intrinsics.checkNotNullParameter(r12, "timer");
        super(r9, r10, "TIMER", r11, null, 16);
        this.x = r12;
    }
}
