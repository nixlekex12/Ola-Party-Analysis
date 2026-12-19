package com.yy.hiyo.camera.album.extensions;

import android.database.Cursor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class t {
    public static final int a(@NotNull Cursor r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "key");
        return r1.getInt(r1.getColumnIndex(r2));
    }

    public static final long b(@NotNull Cursor r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "key");
        return r1.getLong(r1.getColumnIndex(r2));
    }

    public static final String c(@NotNull Cursor r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "key");
        return r1.getString(r1.getColumnIndex(r2));
    }
}
