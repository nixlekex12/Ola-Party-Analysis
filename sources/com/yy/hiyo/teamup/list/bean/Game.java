package com.yy.hiyo.teamup.list.bean;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class Game extends FilterContentBean {

    @NotNull
    private final String gid;

    public Game(@NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "gid");
        Intrinsics.checkNotNullParameter(r10, "name");
        super(r9, r10, false, false, 12, null);
        this.gid = r9;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }
}
