package com.hiyo.grace.bridge;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class j {
    public j() {
    }

    public final void a(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        URLConnection r4 = new URL(r2).openConnection();
        Intrinsics.f(r4, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection r5 = (HttpURLConnection) r4;
        r5.setRequestMethod("GET");
        r5.setConnectTimeout(r3);
        r5.connect();
        r5.disconnect();
    }
}
