package com.yy.hiyo.bbs.base.bean.sectioninfo;

import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends b {

    @NotNull
    private final BasePostInfo a;

    public n(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "parentPost");
        this.a = r2;
    }

    @NotNull
    public final BasePostInfo a() {
        return this.a;
    }
}
