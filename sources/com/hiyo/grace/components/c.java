package com.hiyo.grace.components;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata
public final class c {

    @NotNull
    public static final c a = null;

    static {
        a = new c();
    }

    private c() {
    }

    private final int b(String r2, String r3, boolean r4) {
        if (r4 == false) goto L5;
        StringBuilder r5 = new StringBuilder();
        r5.append(r2);
        r5.append('p');
        r5.append(r3);
        r5.append("@dir");
    L7:
        return c(r5.toString()).hashCode();
    L5:
        r5 = new StringBuilder();
        r5.append(r2);
        r5.append('p');
        r5.append(r3);
        goto L7
    }

    private final String c(String r7) {
        return ByteString.Companion.of$default(ByteString.Companion, h.w(r7), 0, 0, 3, null).md5().toString();
    }

    public final int a(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "path");
        return b(r2, r3, false);
    }
}
