package com.hiyo.hgimage;

import com.hiyo.hgimage.api.ImageData;
import com.hiyo.hgimage.api.ImgTransformFormat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface q {
    @Nullable
    ImageResizeConfig a();

    @NotNull
    ImgTransformFormat b(@NotNull ImageData<?> r1);
}
