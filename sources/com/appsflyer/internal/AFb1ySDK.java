package com.appsflyer.internal;

import android.content.pm.PackageManager;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface AFb1ySDK {
    void AFInAppEventParameterName();

    void AFInAppEventParameterName(@Nullable String r1, @Nullable PackageManager r2, @Nullable AFb1bSDK r3);

    void AFInAppEventParameterName(@NotNull String r1, @NotNull String r2);

    void AFInAppEventParameterName(@NotNull String r1, @NotNull String... r2);

    void AFInAppEventParameterName(@NotNull Throwable r1);

    void AFInAppEventType();

    void AFInAppEventType(@NotNull String r1, int r2, @NotNull String r3);

    void AFInAppEventType(@NotNull String r1, @NotNull String r2);

    void AFKeystoreWrapper();

    boolean afErrorLog();

    void valueOf();

    void values();

    void values(@Nullable String r1);
}
