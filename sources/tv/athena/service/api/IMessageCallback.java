package tv.athena.service.api;

import com.google.protobuf.nano.h;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IMessageCallback<T extends h> {
    @NotNull
    T get();

    void onMessageFail(@NotNull ServiceFailResult r1, @Nullable Exception r2);

    void onMessageSuccess(@NotNull MessageResponse<T> r1);
}
