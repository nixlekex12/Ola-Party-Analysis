package com.yy.hiyo.bbs.bussiness.tag.event;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends u {

    @NotNull
    private final BasePostInfo a;

    public b(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        super(null);
        this.a = r2;
    }

    @NotNull
    public final BasePostInfo a() {
        return this.a;
    }
}
