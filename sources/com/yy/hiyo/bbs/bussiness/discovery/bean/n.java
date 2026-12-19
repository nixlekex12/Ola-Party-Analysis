package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends com.yy.hiyo.bbs.base.bean.c {
    public n(@NotNull UserInfoKS r2, @NotNull String r3, @NotNull String r4, boolean r5, long r6, @NotNull String r8, long r9) {
        Intrinsics.checkNotNullParameter(r2, "userInfo");
        Intrinsics.checkNotNullParameter(r3, "reason");
        Intrinsics.checkNotNullParameter(r4, "distance");
        Intrinsics.checkNotNullParameter(r8, "token");
        super(r2, r3, r4, r5, r6, r8, r9);
    }
}
