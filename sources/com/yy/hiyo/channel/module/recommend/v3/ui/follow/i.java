package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import com.yy.base.utils.r;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends androidx.recyclerview.widget.h.b {

    @NotNull
    private final List<com.yy.hiyo.channel.module.recommend.base.bean.i> a;

    @NotNull
    private final List<com.yy.hiyo.channel.module.recommend.base.bean.i> b;

    public i(@NotNull List<com.yy.hiyo.channel.module.recommend.base.bean.i> r2, @NotNull List<com.yy.hiyo.channel.module.recommend.base.bean.i> r3) {
        Intrinsics.checkNotNullParameter(r2, "oldData");
        Intrinsics.checkNotNullParameter(r3, "newData");
        this.a = r2;
        this.b = r3;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areContentsTheSame(int r1, int r2) {
        return true;
    }

    @Override // androidx.recyclerview.widget.h.b
    public boolean areItemsTheSame(int r4, int r5) {
        if (this.a.get(r4).i() != this.b.get(r5).i()) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getNewListSize() {
        return r.t(this.b);
    }

    @Override // androidx.recyclerview.widget.h.b
    public int getOldListSize() {
        return r.t(this.a);
    }
}
