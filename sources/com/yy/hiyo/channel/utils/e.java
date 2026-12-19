package com.yy.hiyo.channel.utils;

import com.yy.hiyo.channel.base.service.j;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.follow.EPath;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {
    @NotNull
    public static final EPath a(@NotNull j r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        int r0 = r2.R2().yf().mode;
        if (r0 == 1) goto L11;
        if (r0 == 14) goto L8;
    L12:
        return EPath.PATH_VOICE;
    L8:
        if (r2.R2().yf().isVideoMode() == false) goto L12;
        return EPath.PATH_VIDEO;
    L11:
        return EPath.PATH_GROUP;
    }
}
