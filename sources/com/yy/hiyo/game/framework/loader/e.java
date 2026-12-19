package com.yy.hiyo.game.framework.loader;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface e {

    public static final class a {
        public static void a(@NotNull e r0, @NotNull String r1, int r2) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
        }

        public static void b(@NotNull e r0, @Nullable IGameDownloadInterface r1) {
        }
    }

    @NotNull
    i Ao();

    @Nullable
    String co(long r1);

    boolean vC();
}
