package tv.athena.service.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IBindCallback {
    void onBindFail(@NotNull ServiceFailResult r1, @Nullable Exception r2);

    void onBindSuccess(@NotNull BindResponse r1);

    void onKickOut(long r1, int r3, @NotNull String r4);
}
