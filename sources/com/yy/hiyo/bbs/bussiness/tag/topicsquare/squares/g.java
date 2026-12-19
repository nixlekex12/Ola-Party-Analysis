package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.databinding.p2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class g extends BaseItemBinder.ViewHolder<l> {

    @NotNull
    private final p2 b;

    public g(@NotNull p2 r2) {
        Intrinsics.checkNotNullParameter(r2, "itemBinding");
        super(r2.b());
        this.b = r2;
    }

    @NotNull
    public final p2 s() {
        return this.b;
    }
}
