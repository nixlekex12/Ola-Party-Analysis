package com.yy.hiyo.game.framework.module.group.gamegroup.entity;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ModifyAnnouncement {

    @NotNull
    private final String anno;

    public ModifyAnnouncement(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "anno");
        this.anno = r2;
    }

    @NotNull
    public final String getAnno() {
        return this.anno;
    }
}
