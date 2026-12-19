package com.yy.hiyo.channel.module.recommend.v2.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class f extends a {

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.g a;

    @Nullable
    private com.yy.appbase.recommend.bean.p b;

    @Nullable
    private com.yy.hiyo.channel.module.recommend.base.bean.a0 c;

    public f(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.g r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super(null);
        this.a = r2;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.g a() {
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

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof f) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((f) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnFamilyEntranceClick(jumpUrl=" + this.a.q() + ')';
    }
}
