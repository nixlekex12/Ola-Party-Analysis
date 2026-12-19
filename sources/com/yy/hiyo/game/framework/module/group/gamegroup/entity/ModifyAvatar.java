package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ModifyAvatar {

    @NotNull
    private final String avatarUrl;

    public ModifyAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "avatarUrl");
        this.avatarUrl = r2;
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }
}
