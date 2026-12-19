package com.hiyo.hgimage.api;

import android.graphics.Bitmap;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ImageData<Bitmap> {
    public a(@NotNull ImageData<?> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(r2);
    }
}
