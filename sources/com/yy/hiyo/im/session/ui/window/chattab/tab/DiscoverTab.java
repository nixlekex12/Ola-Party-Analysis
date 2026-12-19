package com.yy.hiyo.im.session.ui.window.chattab.tab;

import android.content.Context;
import com.live.party.R;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.base.interfaces.g;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class DiscoverTab extends BaseTab {

    @NotNull
    private final BaseTab.Type type;

    public DiscoverTab() {
        this.type = BaseTab.Type.DISCOVER;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public g createPageView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new DiscoverTabPageProxy(r2);
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    public int getDefaultIconRes() {
        return R.drawable.im_icon_tab_item_discovery;
    }

    @Override // com.yy.hiyo.im.session.base.data.BaseTab
    @NotNull
    public BaseTab.Type getType() {
        return this.type;
    }
}
