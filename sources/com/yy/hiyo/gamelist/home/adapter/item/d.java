package com.yy.hiyo.gamelist.home.adapter.item;

import android.view.View;
import com.yy.hiyo.game.base.GameDataBean;

/* JADX INFO: loaded from: classes8.dex */
public class d extends GameDataBean implements com.yy.hiyo.gamelist.base.bean.d {
    private int a;

    public d() {
    }

    @Override // com.yy.hiyo.game.base.GameDataBean, com.yy.hiyo.gamelist.base.bean.d
    public String getId() {
        return super.getId();
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    public int getItemType() {
        return this.a;
    }

    @Override // com.yy.hiyo.gamelist.base.bean.d
    public /* synthetic */ View getItemView() {
        return com.yy.hiyo.gamelist.base.bean.c.a(this);
    }
}
