package com.hiyo.kmm.feedback.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    @NotNull
    public final String a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        return com.hiyo.kmm.feedback.internal.bridge.a.a.a(r4, "QDzntfKAVgEdbTc5", "0123456789ABCDEF");
    }
}
