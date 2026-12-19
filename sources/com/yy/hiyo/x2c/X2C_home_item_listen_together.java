package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.x2c.layouts.X2C_Home_Item_Listen_Together;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_home_item_listen_together implements IViewCreator {
    public X2C_home_item_listen_together() {
    }

    @Override // com.yy.hiyo.x2c.IViewCreator
    public View createView(Context r3, ViewGroup r4) {
        X2C_Home_Item_Listen_Together r0 = new X2C_Home_Item_Listen_Together();
        r0.needAboveAPI21();
        return r0.createView(r3, r4);
    }
}
