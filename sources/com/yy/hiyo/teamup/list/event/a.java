package com.yy.hiyo.teamup.list.event;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.teamup.list.bean.FilterItemBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends com.yy.appbase.common.event.a {

    @NotNull
    private final FilterItemBean a;

    public a(@NotNull FilterItemBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.a = r2;
    }

    @NotNull
    public final FilterItemBean a() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "FilterCategoryClick()";
    }
}
