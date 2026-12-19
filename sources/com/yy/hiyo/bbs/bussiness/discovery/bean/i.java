package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final q i;

    public i(@NotNull q r13, @NotNull UserInfoKS r14, @NotNull String r15, @NotNull String r16, boolean r17, long r18, @NotNull String r20, long r21) {
        Intrinsics.checkNotNullParameter(r13, "medal");
        Intrinsics.checkNotNullParameter(r14, "userInfo");
        Intrinsics.checkNotNullParameter(r15, "reason");
        Intrinsics.checkNotNullParameter(r16, "distance");
        Intrinsics.checkNotNullParameter(r20, "token");
        super(r14, r15, r16, r17, r18, r20, r21);
        this.i = r13;
    }

    @NotNull
    public final q j() {
        return this.i;
    }
}
