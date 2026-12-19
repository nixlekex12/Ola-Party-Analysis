package com.yy.appbase.roomfloat;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {

    @NotNull
    private final String x;
    private final int y;

    public c(@NotNull String r21, int r22, @Nullable Integer r23, @Nullable String r24, @Nullable String r25) {
        Intrinsics.checkNotNullParameter(r21, "cid");
        super(r23, "", "", r24, r25, "", "local_room_follow", JumpType.FOLLOW_ROOM, "", null, null, 0, 0, 0, 15872, null);
        this.x = r21;
        this.y = r22;
    }

    @NotNull
    public final String c0() {
        return this.x;
    }
}
