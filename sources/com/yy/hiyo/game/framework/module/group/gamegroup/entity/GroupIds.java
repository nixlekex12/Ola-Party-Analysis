package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GroupIds {

    @NotNull
    private final List<String> groupIds;

    public GroupIds(@NotNull List<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "groupIds");
        this.groupIds = r2;
    }

    @NotNull
    public final List<String> getGroupIds() {
        return this.groupIds;
    }
}
