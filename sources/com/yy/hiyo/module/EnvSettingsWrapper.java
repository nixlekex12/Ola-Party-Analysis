package com.yy.hiyo.module;

import androidx.annotation.Keep;
import com.yy.framework.core.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class EnvSettingsWrapper {

    @NotNull
    public static final EnvSettingsWrapper INSTANCE = null;

    static {
        INSTANCE = new EnvSettingsWrapper();
    }

    private EnvSettingsWrapper() {
    }

    public static /* synthetic */ void registerDebugRoutingController$default(EnvSettingsWrapper r0, r r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.registerDebugRoutingController(r1);
    }

    public static /* synthetic */ void registerDebugSvgaController$default(EnvSettingsWrapper r0, r r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.registerDebugSvgaController(r1);
    }

    public static /* synthetic */ void registerEnvSettingController$default(EnvSettingsWrapper r0, r r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.registerEnvSettingController(r1);
    }

    public static /* synthetic */ void registerScanController$default(EnvSettingsWrapper r0, r r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = null;
    L5:
        r0.registerScanController(r1);
    }

    public final void registerDebugRoutingController(@Nullable r r1) {
    }

    public final void registerDebugSvgaController(@Nullable r r1) {
    }

    public final void registerEnvSettingController(@Nullable r r1) {
    }

    public final void registerScanController(@Nullable r r1) {
    }
}
