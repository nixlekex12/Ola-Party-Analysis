package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class x8 extends o8 {
    public x8(@NotNull String r9, @NotNull String r10, @NotNull p8 r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r9, "assetId");
        Intrinsics.checkNotNullParameter(r10, "assetName");
        Intrinsics.checkNotNullParameter(r11, "assetStyle");
        Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.Notification.URL);
        super(r9, r10, "ICON", r11, null, 16);
        a(r12);
    }
}
