package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class SetRole {

    @NotNull
    private final HashMap<Long, Integer> roles;

    public SetRole(@NotNull HashMap<Long, Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "roles");
        this.roles = r2;
    }

    @NotNull
    public final HashMap<Long, Integer> getRoles() {
        return this.roles;
    }
}
