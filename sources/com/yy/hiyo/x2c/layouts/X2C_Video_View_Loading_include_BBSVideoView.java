package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Video_View_Loading_include_BBSVideoView implements IViewGenerator {
    public X2C_Video_View_Loading_include_BBSVideoView() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r2, ViewGroup r3) {
        r2.getResources();
        LoadingStatusLayout r4 = new LoadingStatusLayout(r2);
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(-2, -2);
        r4.setId(R.id.llLoading);
        r4.setVisibility(8);
        r4.setLayoutParams(r5);
        return r4;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
