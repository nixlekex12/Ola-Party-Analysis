package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class NoDataCenterStatusLayout extends BaseStatusLayout {
    public NoDataCenterStatusLayout(Context r1) {
        super(r1);
    }

    public NoDataCenterStatusLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public NoDataCenterStatusLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.widget.status.BaseStatusLayout
    protected int getStatusIcon() {
        return R.drawable.default_no_data;
    }

    @Override // com.yy.appbase.ui.widget.status.BaseStatusLayout
    protected String getStatusText() {
        return x0.k(R.string.content_empty_tips);
    }

    @Override // com.yy.appbase.ui.widget.status.BaseStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.appbase.ui.widget.status.BaseStatusLayout
    protected void hc() {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
        if (r0 == null) goto L6;
        r0.gravity = 17;
        this.b.setLayoutParams(r0);
        return;
    }
}
