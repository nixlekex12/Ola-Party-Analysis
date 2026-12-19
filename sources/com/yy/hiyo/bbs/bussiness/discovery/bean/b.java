package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.s0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends com.yy.hiyo.bbs.base.bean.c {

    @NotNull
    private final List<BasePostInfo> i;

    @Nullable
    private final s0 j;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends BasePostInfo> r13, @NotNull UserInfoKS r14, @NotNull String r15, @NotNull String r16, boolean r17, long r18, @NotNull String r20, @Nullable s0 r21, long r22) {
        Intrinsics.checkNotNullParameter(r13, "posts");
        Intrinsics.checkNotNullParameter(r14, "userInfo");
        Intrinsics.checkNotNullParameter(r15, "reason");
        Intrinsics.checkNotNullParameter(r16, "distance");
        Intrinsics.checkNotNullParameter(r20, "token");
        super(r14, r15, r16, r17, r18, r20, r22);
        this.i = r13;
        this.j = r21;
    }

    @NotNull
    public final List<BasePostInfo> j() {
        return this.i;
    }

    @Nullable
    public final s0 k() {
        return this.j;
    }
}
