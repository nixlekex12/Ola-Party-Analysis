package com.yy.hiyo.camera.audio.util;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    @NotNull
    public static final a a = null;

    @NotNull
    private static final MediaMetadataRetriever b = null;

    static {
        a = new a();
        b = new MediaMetadataRetriever();
    }

    private a() {
    }

    @Nullable
    public final Bitmap a(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "path");
        MediaMetadataRetriever r0 = b;     // Catch: Exception -> L9
        r0.setDataSource(r3);     // Catch: Exception -> L9
        byte[] r4 = r0.getEmbeddedPicture();     // Catch: Exception -> L9
        if (r4 == null) goto L7;
        return com.yy.base.memoryrecycle.b.g(r4, 0, r4.length);
    L7:
        return null;
    L12:
        return null;
    }

    @Nullable
    public final String b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        MediaMetadataRetriever r0 = b;     // Catch: Exception -> L5
        r0.setDataSource(r2);     // Catch: Exception -> L5
        return r0.extractMetadata(2);
    L5:
        return "";
    }

    @Nullable
    public final String c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "path");
        MediaMetadataRetriever r0 = b;     // Catch: Exception -> L5
        r0.setDataSource(r2);     // Catch: Exception -> L5
        return r0.extractMetadata(9);
    L5:
        return "";
    }
}
