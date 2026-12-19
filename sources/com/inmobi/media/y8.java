package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class y8 extends o8 {
    public y8(@NotNull String r8, @NotNull String r9, @NotNull p8 r10, @NotNull String r11, @NotNull List<? extends p9> r12, byte r13, @Nullable JSONObject r14) {
        Intrinsics.checkNotNullParameter(r8, "assetId");
        Intrinsics.checkNotNullParameter(r9, "assetName");
        Intrinsics.checkNotNullParameter(r10, "assetStyle");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r12, "trackers");
        super(r8, r9, "IMAGE", r10, r12);
        a(r11);
        if (r14 == null) goto L6;
        a(r13);
        return;
    }

    public /* synthetic */ y8(String r10, String r11, p8 r12, String r13, List r14, byte r15, JSONObject r16, int r17) {
        if ((r17 & 16) == 0) goto L5;
        ArrayList r0 = new ArrayList();
    L6:
        this(r10, r11, r12, r13, r0, r15, r16);
        return;
    L5:
        r0 = null;
        goto L6
    }
}
