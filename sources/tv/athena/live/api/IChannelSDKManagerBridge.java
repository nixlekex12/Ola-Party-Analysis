package tv.athena.live.api;

import android.content.Context;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public interface IChannelSDKManagerBridge {
    void init(@NotNull Context r1, long r2, @Nullable String r4, @NotNull String r5, boolean r6, @NotNull String r7);

    void setChatRoomRegion(@NotNull String r1);
}
