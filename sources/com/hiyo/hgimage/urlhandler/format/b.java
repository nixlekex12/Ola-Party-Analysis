package com.hiyo.hgimage.urlhandler.format;

import android.net.Uri;
import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import com.hiyo.hgimage.urlhandler.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public interface b {
    boolean a(@NotNull ImgTransformFormat r1);

    @NotNull
    Uri.Builder b(@NotNull d r1, @NotNull ImageData<?> r2, @NotNull Uri.Builder r3);
}
