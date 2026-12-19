package com.yy.hiyo.bbs.bussiness.tag.topcontribution.callback;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.c;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public interface b {

    public static final class a {
        public static void a(@NotNull b r0, @NotNull String r1) {
            Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.URL);
        }
    }

    void a(@NotNull c r1, int r2);

    void b(@NotNull String r1);

    void c(@NotNull List<com.yy.hiyo.bbs.bussiness.tag.topcontribution.bean.a> r1);
}
