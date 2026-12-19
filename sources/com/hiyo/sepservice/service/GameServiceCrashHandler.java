package com.hiyo.sepservice.service;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Keep
@Metadata
public final class GameServiceCrashHandler {

    @NotNull
    public static final GameServiceCrashHandler INSTANCE = null;

    @Nullable
    private static IGameCrashProtectConfigProvider crashProtectConfigProvider;

    @Keep
    @Metadata
    public interface IGameCrashProtectConfigProvider {
        @Nullable
        String getConfig();
    }

    static {
        INSTANCE = new GameServiceCrashHandler();
    }

    private GameServiceCrashHandler() {
    }

    @Nullable
    public final IGameCrashProtectConfigProvider getCrashProtectConfigProvider() {
        return crashProtectConfigProvider;
    }

    public final void setCrashProtectConfig(@NotNull IGameCrashProtectConfigProvider r2) {
        Intrinsics.checkNotNullParameter(r2, "provider");
        crashProtectConfigProvider = r2;
    }

    public final void setCrashProtectConfigProvider(@Nullable IGameCrashProtectConfigProvider r1) {
        crashProtectConfigProvider = r1;
    }
}
