package com.yy.hiyo.channel.module.recommend.v2.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.h a;

    public h(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.h r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.h a() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "OnFollowRemindModuleShow";
    }
}
