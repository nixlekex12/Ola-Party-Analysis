package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ApplyJoinResp {

    @NotNull
    private final String applyId;

    public ApplyJoinResp(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "applyId");
        this.applyId = r2;
    }

    @NotNull
    public final String getApplyId() {
        return this.applyId;
    }
}
