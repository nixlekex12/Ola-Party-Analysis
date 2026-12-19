package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class g0 extends y {
    public g0(long r2, @NotNull String r4, @NotNull List<String> r5, @NotNull String r6, @NotNull String r7, @NotNull String r8) {
        Intrinsics.checkNotNullParameter(r4, "subTitle");
        Intrinsics.checkNotNullParameter(r5, "avatarList");
        Intrinsics.checkNotNullParameter(r6, "cover");
        Intrinsics.checkNotNullParameter(r7, "jumpUrl");
        Intrinsics.checkNotNullParameter(r8, "btnMsg");
        super(r2, r4, r5, r6, r7, r8);
    }
}
