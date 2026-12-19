package com.yy.appbase.im;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface c {

    public static final class a {
        public static void a(@NotNull c r0, long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "gameId");
        }

        public static void b(@NotNull c r0, long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
        }
    }

    void c(long r1, @NotNull String r3);

    void d(long r1, @NotNull String r3);
}
