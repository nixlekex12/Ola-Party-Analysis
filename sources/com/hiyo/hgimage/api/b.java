package com.hiyo.hgimage.api;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b extends ImageData<Drawable> {
    public b(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public b(@NotNull ImageData<?> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(r2);
    }
}
