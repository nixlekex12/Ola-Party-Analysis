package com.yy.mediaservice;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hago.media.MediaEntity;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class w0 implements b0 {
    public w0() {
    }

    @Override // com.yy.mediaservice.b0
    public void Ie(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlaybackStatus r3) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        Intrinsics.checkNotNullParameter(r3, "status");
    }

    @Override // com.yy.mediaservice.b0
    public void J3(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "stream");
    }

    @Override // com.yy.mediaservice.b0
    public void W2(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "stream");
    }

    @Override // com.yy.mediaservice.b0
    public void Xd(@Nullable String r1, @NotNull MediaEntity r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
    }

    @Override // com.yy.mediaservice.b0
    public void fe(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2) {
        Intrinsics.checkNotNullParameter(r2, "stream");
    }

    @Override // com.yy.mediaservice.b0
    public void l9(@NotNull com.yy.hiyo.voice.base.mediav1.bean.c r2, @NotNull PlayerErrorReason r3) {
        Intrinsics.checkNotNullParameter(r2, "stream");
        Intrinsics.checkNotNullParameter(r3, "reason");
    }
}
