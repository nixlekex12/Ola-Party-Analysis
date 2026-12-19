package com.yy.hago.gamesdk.interfaces;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public interface c {
    void a(@NotNull String r1, long r2, long r4, @Nullable byte[] r6, int r7);

    void b(@NotNull String r1, @NotNull String r2, @NotNull com.yy.hago.gamesdk.download.a r3, int r4);

    void fileNotInManifest(int r1);

    void onGetFileFail(@NotNull String r1, int r2, int r3, @Nullable String r4);

    void onGetFileSuccess(@NotNull String r1, @NotNull String r2, int r3, boolean r4);
}
