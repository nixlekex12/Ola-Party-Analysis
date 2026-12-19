package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Home_List_Space_Item implements IViewGenerator {
    public X2C_Home_List_Space_Item() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r3, ViewGroup r4) {
        r3.getResources();
        Space r5 = new Space(r3);
        ViewGroup.LayoutParams r6 = new ViewGroup.LayoutParams(-1, -2);
        r5.setBackgroundDrawable(null);
        r5.setLayoutParams(r6);
        return r5;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
