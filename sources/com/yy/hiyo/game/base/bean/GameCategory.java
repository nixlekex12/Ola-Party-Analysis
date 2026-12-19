package com.yy.hiyo.game.base.bean;

import androidx.annotation.Nullable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GameCategory {
    private final int catGameType;

    @NotNull
    private final String catName;

    @NotNull
    private final List<String> gameIds;
    private final boolean isOutter;

    public GameCategory(@NotNull String r2, @Nullable @NotNull List<String> r3, boolean r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "catName");
        Intrinsics.checkNotNullParameter(r3, "gameIds");
        this.catName = r2;
        this.gameIds = r3;
        this.isOutter = r4;
        this.catGameType = r5;
    }

    public final int getCatGameType() {
        return this.catGameType;
    }

    @NotNull
    public final String getCatName() {
        return this.catName;
    }

    @NotNull
    public final List<String> getGameIds() {
        return this.gameIds;
    }

    public final boolean isOutter() {
        return this.isOutter;
    }
}
