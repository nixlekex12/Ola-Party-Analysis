package com.hiyo.hgimage.urlhandler;

import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface c {
    @Nullable
    Pair<Integer, Integer> a(@NotNull String r1);

    @Nullable
    String b(@NotNull ImageData<?> r1, @NotNull ImgTransformFormat r2);
}
