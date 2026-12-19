package com.yy.hiyo.channel.component.bottombar.v2.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.base.memoryrecycle.views.e;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ActBanner extends Banner {
    public ActBanner(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public ActBanner(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.banner.Banner
    protected void Kc(@Nullable Context r2, @Nullable AttributeSet r3) {
        this.n = R.layout.layout_room_bottom_act_channel;
        super.Kc(r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.banner.Banner, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
