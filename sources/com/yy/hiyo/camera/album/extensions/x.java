package com.yy.hiyo.camera.album.extensions;

import android.os.Environment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class x {
    public static final boolean a(@NotNull com.yy.hiyo.camera.album.models.b r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        return kotlin.text.h.z(r2.q(), Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).toString(), true);
    }
}
