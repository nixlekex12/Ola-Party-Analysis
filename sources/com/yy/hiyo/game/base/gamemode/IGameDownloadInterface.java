package com.yy.hiyo.game.base.gamemode;

import androidx.annotation.Nullable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public interface IGameDownloadInterface {
    void fileNotInManifest(int r1);

    void onGetFileFail(@NotNull String r1, int r2, int r3, @Nullable String r4);

    void onGetFileSuccess(@NotNull String r1, @NotNull String r2, int r3, boolean r4);

    void onProgress(String r1, int r2, int r3, @Nullable byte[] r4, int r5);
}
