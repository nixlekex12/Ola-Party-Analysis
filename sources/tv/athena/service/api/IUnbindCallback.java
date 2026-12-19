package tv.athena.service.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IUnbindCallback {
    void onBindFail(@NotNull ServiceFailResult r1, @Nullable Exception r2);

    void onBindSuccess(@NotNull String r1, int r2, @NotNull String r3);
}
