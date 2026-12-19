package com.yy.hiyo.festival.screen.extension;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.celebration.GetRoomBackgroundListRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final boolean a(@NotNull GetRoomBackgroundListRes r4) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Long r5 = r4.privilege.remain_secs;
        Intrinsics.checkNotNullExpressionValue(r5, "privilege.remain_secs");
        if (r5.longValue() <= 0) goto L5;
        return true;
    L5:
        return false;
    }
}
