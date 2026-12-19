package com.yy.hiyo.component.publicscreen.widge;

import android.content.Context;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class BaseBasicUserTitleView extends BaseUserTitleView {
    public BaseBasicUserTitleView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public BaseBasicUserTitleView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView
    protected int getIconSize() {
        return x0.d(R.dimen.basic_pc_icon_size);
    }

    @Override // com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView
    protected int getLayoutId() {
        return R.layout.layout_channel_title_basic_view;
    }

    @Override // com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
