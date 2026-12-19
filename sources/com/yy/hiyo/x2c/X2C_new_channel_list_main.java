package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.x2c.layouts.X2C_New_Channel_List_Main;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_new_channel_list_main implements IViewCreator {
    public X2C_new_channel_list_main() {
    }

    @Override // com.yy.hiyo.x2c.IViewCreator
    public View createView(Context r3, ViewGroup r4) {
        X2C_New_Channel_List_Main r0 = new X2C_New_Channel_List_Main();
        r0.needAboveAPI21();
        return r0.createView(r3, r4);
    }
}
