package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.bean.e0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 {

    @NotNull
    private final o a;

    @NotNull
    private final List<a1> b;

    @Nullable
    private final u<e0> c;

    public a0(@NotNull o r2, @NotNull List<a1> r3, @Nullable u<e0> r4) {
        Intrinsics.checkNotNullParameter(r2, "hotTagsData");
        Intrinsics.checkNotNullParameter(r3, "topics");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @Nullable
    public final u<e0> a() {
        return this.c;
    }

    @NotNull
    public final o b() {
        return this.a;
    }

    @NotNull
    public final List<a1> c() {
        return this.b;
    }
}
