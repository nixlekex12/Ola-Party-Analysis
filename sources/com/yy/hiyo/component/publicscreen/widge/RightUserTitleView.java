package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class RightUserTitleView extends BaseUserTitleView {
    public RightUserTitleView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public RightUserTitleView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView
    protected int getLayoutId() {
        return R.layout.layout_right_user_title_view_channel;
    }

    @Override // com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
