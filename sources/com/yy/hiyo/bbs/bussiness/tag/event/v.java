package com.yy.hiyo.bbs.bussiness.tag.event;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends u {

    @NotNull
    private final String a;

    public v(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tagId");
        super(null);
        this.a = r2;
    }
}
