package com.yy.hiyo.x2c;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.hiyo.x2c.layouts.X2C_Item_Room_Game_Match_Home;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_item_room_game_match_home implements IViewCreator {
    public X2C_item_room_game_match_home() {
    }

    @Override // com.yy.hiyo.x2c.IViewCreator
    public View createView(Context r3, ViewGroup r4) {
        X2C_Item_Room_Game_Match_Home r0 = new X2C_Item_Room_Game_Match_Home();
        r0.needAboveAPI21();
        return r0.createView(r3, r4);
    }
}
