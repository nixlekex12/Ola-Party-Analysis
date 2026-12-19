package com.yy.hiyo.bbs.bussiness.share;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public class b extends YYFrameLayout {
    public b(Context r1) {
        super(r1);
        initView();
    }

    private void initView() {
        setBackgroundColor(Color.parseColor("#ffffff"));
        View.inflate(getContext(), R.layout.layout_share_list_panel, this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
