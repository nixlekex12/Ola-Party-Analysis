package com.yy.hiyo.channel.module.recommend.v2.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends s {

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 d;

    public c(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.g0 r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(r2);
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 f() {
        return this.d;
    }

    public final void g(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.common.s
    @NotNull
    public String toString() {
        return "MlbbGangupGroupClick(groupId=" + a().c() + ", jumpUrl='" + a().t() + "')";
    }
}
