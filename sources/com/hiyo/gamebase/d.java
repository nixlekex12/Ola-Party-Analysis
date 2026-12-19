package com.hiyo.gamebase;

import android.content.res.AssetManager;
import com.hiyo.gamebase.log.ILogger;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public interface d {
    @NotNull
    com.hiyo.gamebase.launcher.a createLauncher(boolean r1);

    void initScriptVM(@NotNull AssetManager r1);

    void setAutoLoadRuntimeSo(boolean r1);

    void setLogger(@NotNull ILogger r1);
}
