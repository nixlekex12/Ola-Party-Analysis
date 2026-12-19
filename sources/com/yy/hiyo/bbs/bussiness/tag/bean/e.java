package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.e0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements e0 {

    @NotNull
    private List<BasePostInfo> a;

    @NotNull
    private String b;

    public e() {
        this.a = new ArrayList();
        this.b = "";
    }

    @NotNull
    public final List<BasePostInfo> a() {
        return this.a;
    }

    public final void b(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.b = r2;
    }
}
