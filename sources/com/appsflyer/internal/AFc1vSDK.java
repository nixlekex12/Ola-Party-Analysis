package com.appsflyer.internal;

import androidx.annotation.WorkerThread;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface AFc1vSDK {
    @WorkerThread
    int AFInAppEventType();

    @WorkerThread
    @Nullable
    String AFInAppEventType(@NotNull Throwable r1, @NotNull String r2);

    @WorkerThread
    @NotNull
    List<AFc1xSDK> AFKeystoreWrapper();

    @WorkerThread
    boolean valueOf(@NotNull String... r1);

    @WorkerThread
    boolean values();
}
