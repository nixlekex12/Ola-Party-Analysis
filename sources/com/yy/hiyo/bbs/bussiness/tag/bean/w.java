package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.TagBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    @NotNull
    private final TagBean a;

    public w(@NotNull TagBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        this.a = r2;
    }

    @NotNull
    public final TagBean a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof w) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((w) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "PostPublishGuideArg(tag=" + this.a + ')';
    }
}
