package com.yy.hiyo.teamup.list.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.teamup.list.bean.FilterContentBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class c extends com.yy.appbase.common.event.a {

    @NotNull
    private final FilterContentBean a;

    public c(@NotNull FilterContentBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
    }

    @NotNull
    public final FilterContentBean a() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "OnFilterContentClick()";
    }
}
