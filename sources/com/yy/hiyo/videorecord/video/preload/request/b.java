package com.yy.hiyo.videorecord.video.preload.request;

import android.util.LruCache;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.videorecord.video.preload.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @NotNull
    private static final LruCache<String, c> b = null;

    static {
        a = new b();
        b = new LruCache(100);
    }

    private b() {
    }

    @JvmStatic
    @Nullable
    public static final c a(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
        return b.get(r1);
    }

    @Nullable
    public final c b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "originUrl");
        return a(h.a.e(r2));
    }

    public final void c(@NotNull String r2, @NotNull c r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "request");
        b.put(r2, r3);
    }
}
