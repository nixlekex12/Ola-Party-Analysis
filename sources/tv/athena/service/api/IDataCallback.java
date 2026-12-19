package tv.athena.service.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IDataCallback {
    void onMessageFail(@NotNull ServiceFailResult r1, @Nullable Exception r2);

    void onMessageSuccess(@NotNull DataResponse r1);
}
