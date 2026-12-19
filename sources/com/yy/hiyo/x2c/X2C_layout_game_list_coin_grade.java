package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.x2c.layouts.X2C_Layout_Game_List_Coin_Grade;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_layout_game_list_coin_grade implements IViewCreator {
    public X2C_layout_game_list_coin_grade() {
    }

    @Override // com.yy.hiyo.x2c.IViewCreator
    public View createView(Context r3, ViewGroup r4) {
        X2C_Layout_Game_List_Coin_Grade r0 = new X2C_Layout_Game_List_Coin_Grade();
        r0.needAboveAPI21();
        return r0.createView(r3, r4);
    }
}
