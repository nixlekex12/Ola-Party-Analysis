package com.yy.hiyo.channel.plugins.micup.share.view;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes7.dex */
public class ViewerShareCardView extends YYRelativeLayout {
    public ViewerShareCardView(Context r1) {
        super(r1);
        S();
    }

    public ViewerShareCardView(Context r1, AttributeSet r2) {
        super(r1, r2);
        S();
    }

    public ViewerShareCardView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        S();
    }

    private void S() {
        setBackgroundResource(R.drawable.bg_mic_up_viewer_share);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
