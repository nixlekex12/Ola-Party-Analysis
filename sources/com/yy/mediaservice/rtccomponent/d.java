package com.yy.mediaservice.rtccomponent;

import com.yy.mediaservice.a0;
import java.nio.ByteBuffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public interface d {
    void a(long r1, @NotNull String r3, @Nullable String r4);

    void b(@Nullable a0 r1);

    void c(long r1, @NotNull String r3);

    void release();

    @Nullable
    Integer sendMediaExtraInfo(@NotNull ByteBuffer r1, int r2);

    @Nullable
    Integer sendUserAppMsgData(@NotNull byte[] r1);

    @Nullable
    Integer setMediaMode(int r1);

    @Nullable
    Integer setParameters(@NotNull String r1);

    void setRoomMode(int r1);

    void setSceneId(long r1);

    @Nullable
    Integer updateToken(@NotNull byte[] r1);
}
