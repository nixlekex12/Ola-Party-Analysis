package com.yy.appbase.ui.widget.status;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class NoDataStatusLayout extends BaseStatusLayout {
    public NoDataStatusLayout(Context r1) {
        super(r1);
    }

    public NoDataStatusLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public NoDataStatusLayout(Context r1, AttributeSet r2, int r3) {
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

    public void setStatusDesc(String r1) {
        setStatusText(r1);
    }
}
