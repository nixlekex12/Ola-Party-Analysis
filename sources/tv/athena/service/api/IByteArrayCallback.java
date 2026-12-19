package tv.athena.service.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.service.api.IUnPack;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IByteArrayCallback<K extends IUnPack> {
    @NotNull
    K get();

    void onMessageFail(@NotNull ServiceFailResult r1, @Nullable Exception r2);

    void onMessageSuccess(@NotNull ByteArrayResponse<K> r1);
}
