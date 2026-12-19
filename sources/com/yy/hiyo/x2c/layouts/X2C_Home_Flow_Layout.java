package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.hiyo.x2c.IViewGenerator;
import com.yy.weight.FlowLayout;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_Flow_Layout implements IViewGenerator {
    public X2C_Home_Flow_Layout() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r4, ViewGroup r5) {
        Resources r6 = r4.getResources();
        FlowLayout r0 = new FlowLayout(r4);
        ViewGroup.LayoutParams r7 = new ViewGroup.LayoutParams(-1, -2);
        r0.setId(R.id.flowLayout);
        r0.setLayoutParams(r7);
        r0.setPaddingRelative((int) TypedValue.applyDimension(1, 15.0f, r6.getDisplayMetrics()), 0, (int) TypedValue.applyDimension(1, 15.0f, r6.getDisplayMetrics()), 0);
        return r0;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
