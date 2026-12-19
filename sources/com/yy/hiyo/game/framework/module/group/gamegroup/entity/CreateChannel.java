package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class CreateChannel {

    @NotNull
    private final String avatarUrl;
    private final int beRoleMode;

    @NotNull
    private final String name;

    public CreateChannel(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "avatarUrl");
        this.name = r2;
        this.avatarUrl = r3;
        this.beRoleMode = r4;
    }

    @NotNull
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final int getBeRoleMode() {
        return this.beRoleMode;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }
}
