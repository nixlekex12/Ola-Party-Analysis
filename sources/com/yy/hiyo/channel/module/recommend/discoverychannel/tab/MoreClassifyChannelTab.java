package com.yy.hiyo.channel.module.recommend.discoverychannel.tab;

import android.content.Context;
import com.yy.hiyo.channel.module.recommend.base.bean.BaseClassifyChannelTab;
import com.yy.hiyo.channel.module.recommend.base.bean.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class MoreClassifyChannelTab extends BaseClassifyChannelTab {
    public MoreClassifyChannelTab() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.BaseClassifyChannelTab
    @NotNull
    public z createPageView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        return new b(r2, this);
    }
}
