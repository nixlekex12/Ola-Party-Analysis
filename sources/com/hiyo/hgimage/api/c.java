package com.hiyo.hgimage.api;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ImageData<File> {
    public c(@NotNull ImageData<?> r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(r2);
    }
}
