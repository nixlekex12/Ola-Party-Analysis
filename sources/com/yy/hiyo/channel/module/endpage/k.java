package com.yy.hiyo.channel.module.endpage;

import android.content.Context;
import com.live.party.R;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k extends b {
    public k(@Nullable Context r1, @Nullable n r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.channel.module.endpage.b
    public int getLayoutId() {
        return R.layout.channel_end_page;
    }

    @Override // com.yy.hiyo.channel.module.endpage.b, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
