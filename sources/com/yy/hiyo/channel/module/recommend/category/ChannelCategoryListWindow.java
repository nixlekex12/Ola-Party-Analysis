package com.yy.hiyo.channel.module.recommend.category;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelCategoryListWindow extends DefaultWindow {

    @NotNull
    private final kotlin.j a;

    public ChannelCategoryListWindow(@NotNull final Context r3, final int r4, @NotNull final String r5, @NotNull final j r6) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r5, "topEntranceGid");
        Intrinsics.checkNotNullParameter(r6, "callbacks");
        super(r3, r6, "ChannelCategoryList");
        this.a = k.a(LazyThreadSafetyMode.NONE, new ChannelCategoryListWindow$mPage$2(r3, r4, r5, r6));
        getBaseLayer().addView(getMPage());
    }

    private final ChannelCategoryListPage getMPage() {
        return (ChannelCategoryListPage) this.a.getValue();
    }

    @NotNull
    public final ChannelCategoryListPage getPage() {
        return getMPage();
    }
}
