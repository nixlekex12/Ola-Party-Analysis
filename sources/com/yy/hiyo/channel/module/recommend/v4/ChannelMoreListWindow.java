package com.yy.hiyo.channel.module.recommend.v4;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class ChannelMoreListWindow extends DefaultWindow {

    @NotNull
    private final kotlin.j a;

    public ChannelMoreListWindow(@NotNull final Context r3, @NotNull final m r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "controller");
        super(r3, r4, "ChannelMoreListWindow");
        this.a = kotlin.k.a(LazyThreadSafetyMode.NONE, new ChannelMoreListWindow$mPage$2(r3, r4));
        getBaseLayer().addView(getMPage());
    }

    private final ChannelMoreListPage getMPage() {
        return (ChannelMoreListPage) this.a.getValue();
    }

    @NotNull
    public final ChannelMoreListPage getPage() {
        return getMPage();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        getPage().onShown();
    }

    public final void uc(@Nullable String r2, boolean r3) {
        getPage().wc(r2, r3);
    }
}
