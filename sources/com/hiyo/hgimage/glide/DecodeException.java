package com.hiyo.hgimage.glide;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public class DecodeException extends IOException {
    public DecodeException(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        super(r2);
    }
}
