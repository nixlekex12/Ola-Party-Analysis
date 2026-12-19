package com.yy.base.imageloader;

import com.hiyo.hgimage.api.ImageData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ImageLoaderKtKt$loadImagePx$1 extends Lambda implements Function1<ImageData.Builder<?>, Unit> {
    public static final ImageLoaderKtKt$loadImagePx$1 INSTANCE = null;

    static {
        INSTANCE = new ImageLoaderKtKt$loadImagePx$1();
    }

    public ImageLoaderKtKt$loadImagePx$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ImageData.Builder<?> r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ImageData.Builder<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "$this$null");
    }
}
