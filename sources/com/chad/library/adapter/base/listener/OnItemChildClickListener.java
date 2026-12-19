package com.chad.library.adapter.base.listener;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class OnItemChildClickListener extends SimpleClickListener {
    public OnItemChildClickListener() {
    }

    @Override // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemChildClick(BaseQuickAdapter r1, View r2, int r3) {
        onSimpleItemChildClick(r1, r2, r3);
    }

    @Override // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemChildLongClick(BaseQuickAdapter r1, View r2, int r3) {
    }

    @Override // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemClick(BaseQuickAdapter r1, View r2, int r3) {
    }

    @Override // com.chad.library.adapter.base.listener.SimpleClickListener
    public void onItemLongClick(BaseQuickAdapter r1, View r2, int r3) {
    }

    public abstract void onSimpleItemChildClick(BaseQuickAdapter r1, View r2, int r3);
}
