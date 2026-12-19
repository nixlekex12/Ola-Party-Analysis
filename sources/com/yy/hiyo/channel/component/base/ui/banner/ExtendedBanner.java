package com.yy.hiyo.channel.component.base.ui.banner;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
public class ExtendedBanner extends Banner {
    public ExtendedBanner(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public ExtendedBanner(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.banner.Banner
    protected void Kc(Context r2, AttributeSet r3) {
        this.n = R.layout.layout_room_right_banner_channel;
        super.Kc(r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.banner.Banner, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
