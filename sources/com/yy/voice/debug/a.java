package com.yy.voice.debug;

import java.util.HashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface a extends com.hgrouter.service.b {
    void Ag();

    void ay(long r1, @NotNull String r3);

    void br(long r1, @NotNull String r3, @NotNull HashMap<MediaDebugInfoKey, String> r4);

    void eB(long r1, @NotNull HashMap<MediaDebugInfoKey, String> r3);

    void g3(long r1, @NotNull String r3, @NotNull HashMap<MediaDebugInfoKey, String> r4);

    @NotNull
    MediaRoomDebugInfoData getData();

    void ly(@NotNull List<Float> r1);

    void ro(long r1);

    void v8(@NotNull String r1);
}
