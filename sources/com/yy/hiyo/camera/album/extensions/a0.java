package com.yy.hiyo.camera.album.extensions;

import android.graphics.Point;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 {
    @NotNull
    public static final String a(@NotNull Point r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return r2.x + " x " + r2.y + ' ' + b(r2);
    }

    @NotNull
    public static final String b(@NotNull Point r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return '(' + (Math.round(((r2.x * r2.y) / 1000000.0f) * 10) / 10.0f) + "MP)";
    }
}
