package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.x2c.layouts.X2C_Layout_Login_Select_Page;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_layout_login_select_page implements IViewCreator {
    public X2C_layout_login_select_page() {
    }

    @Override // com.yy.hiyo.x2c.IViewCreator
    public View createView(Context r3, ViewGroup r4) {
        X2C_Layout_Login_Select_Page r0 = new X2C_Layout_Login_Select_Page();
        r0.needAboveAPI21();
        return r0.createView(r3, r4);
    }
}
