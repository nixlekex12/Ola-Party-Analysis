package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class pe {

    @NotNull
    public final String a;
    public final int b;
    public double c;

    public pe(@NotNull String r1, @Nullable String r2, @Nullable String r3, int r4) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
        this.a = r1;
        this.b = r4;
    }

    public /* synthetic */ pe(String r1, String r2, String r3, int r4, int r5) {
        this(r1, null, null, r4);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
