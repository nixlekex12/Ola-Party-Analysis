package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.x2c.layouts.X2C_Layout_Home_Party_Item_Special;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_layout_home_party_item_special implements IViewCreator {
    public X2C_layout_home_party_item_special() {
    }

    @Override // com.yy.hiyo.x2c.IViewCreator
    public View createView(Context r3, ViewGroup r4) {
        X2C_Layout_Home_Party_Item_Special r0 = new X2C_Layout_Home_Party_Item_Special();
        r0.needAboveAPI21();
        return r0.createView(r3, r4);
    }
}
