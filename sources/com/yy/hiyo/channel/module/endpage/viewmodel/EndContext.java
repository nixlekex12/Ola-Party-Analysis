package com.yy.hiyo.channel.module.endpage.viewmodel;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.mvp.base.PageMvpContext;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class EndContext extends PageMvpContext {

    @NotNull
    private final com.yy.hiyo.channel.module.endpage.data.a l;

    @NotNull
    private final com.yy.hiyo.channel.module.endpage.data.b m;
    private final boolean n;

    public EndContext(@NotNull FragmentActivity r2, @NotNull com.yy.hiyo.channel.module.endpage.data.a r3, @NotNull com.yy.hiyo.channel.module.endpage.data.b r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "plugin");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super(r2, "EndPage");
        this.l = r3;
        this.m = r4;
        if (r3.c().mode != 14) goto L5;
        boolean r5 = true;
    L6:
        this.n = r5;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @NotNull
    public final com.yy.hiyo.channel.module.endpage.data.b g() {
        return this.m;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.endpage.data.a h() {
        return this.l;
    }

    public final boolean i() {
        return this.n;
    }
}
