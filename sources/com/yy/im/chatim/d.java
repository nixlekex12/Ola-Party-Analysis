package com.yy.im.chatim;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public interface d {

    public static final class a {
        public static void a(@NotNull d r0, @NotNull List<com.yy.hiyo.im.base.data.c> r1, @NotNull com.yy.hiyo.im.base.data.c r2) {
            Intrinsics.checkNotNullParameter(r1, "imList");
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        }

        public static void b(@NotNull d r0, @NotNull List<com.yy.hiyo.im.base.data.c> r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, "imList");
        }
    }

    void a(@NotNull List<com.yy.hiyo.im.base.data.c> r1, @NotNull com.yy.hiyo.im.base.data.c r2);

    void b(@NotNull List<com.yy.hiyo.im.base.data.c> r1, boolean r2);
}
