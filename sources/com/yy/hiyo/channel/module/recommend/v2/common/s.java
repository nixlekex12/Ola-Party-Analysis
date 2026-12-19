package com.yy.hiyo.channel.module.recommend.v2.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class s extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.y a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 c;

    public s(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.y a() {
        return this.a;
    }

    @Nullable
    public final com.yy.hiyo.channel.module.recommend.base.bean.a0 b() {
        return this.c;
    }

    @Nullable
    public final com.yy.appbase.recommend.bean.p c() {
        return this.b;
    }

    public final void d(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a0 r1) {
        this.c = r1;
    }

    public final void e(@Nullable com.yy.appbase.recommend.bean.p r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "onH5GroupClick()";
    }
}
