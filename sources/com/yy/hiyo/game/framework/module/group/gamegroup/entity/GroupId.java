package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GroupId {

    @NotNull
    private final String groupId;

    public GroupId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "groupId");
        this.groupId = r2;
    }

    @NotNull
    public final String getGroupId() {
        return this.groupId;
    }
}
