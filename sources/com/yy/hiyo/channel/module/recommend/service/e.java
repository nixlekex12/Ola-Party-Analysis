package com.yy.hiyo.channel.module.recommend.service;

import android.content.Context;
import android.view.View;
import com.yy.appbase.recommend.bean.p;
import com.yy.hiyo.channel.module.recommend.base.k;
import com.yy.hiyo.channel.module.recommend.base.s;
import com.yy.hiyo.channel.module.recommend.v2.specialtab.mychannel.MyChannelListPage;
import com.yy.hiyo.mvp.base.h;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements s {

    @NotNull
    private final String a;

    public e() {
        this.a = "RecommendService";
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.s
    @NotNull
    public k HG() {
        return com.yy.hiyo.channel.module.recommend.v2.common.b.a;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.s
    @NotNull
    public View S3(@NotNull Context r2, @NotNull p r3, @NotNull h r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "tab");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        MyChannelListPage r0 = new MyChannelListPage(r2);
        r3.H(3);
        r0.Ba(r3, r4);
        return r0;
    }
}
