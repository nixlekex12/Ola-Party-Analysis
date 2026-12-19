package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.x2c.layouts.X2C_Layout_Among_Us_Green_Bubble;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_layout_among_us_green_bubble implements IViewCreator {
    public X2C_layout_among_us_green_bubble() {
    }

    @Override // com.yy.hiyo.x2c.IViewCreator
    public View createView(Context r3, ViewGroup r4) {
        X2C_Layout_Among_Us_Green_Bubble r0 = new X2C_Layout_Among_Us_Green_Bubble();
        r0.needAboveAPI21();
        return r0.createView(r3, r4);
    }
}
