package com.yy.game.gamemodule.teamgame.teammatch.module.panel.view;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<T> extends CommonStatusLayout {
    protected me.drakeet.multitype.f a;
    private List<T> b;
    protected f c;

    public a(@NonNull Context r4) {
        super(r4);
        YYRecyclerView r0 = new YYRecyclerView(r4, "GameShareBaseView");
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addView(r0);
        LinearLayoutManager r1 = new LinearLayoutManager(r4);
        r1.setOrientation(1);
        r0.setLayoutManager(r1);
        r0.setHasFixedSize(true);
        me.drakeet.multitype.f r5 = new me.drakeet.multitype.f();
        this.a = r5;
        r0.setAdapter(r5);
        gc();
        showLoading();
    }

    protected abstract void gc();

    public List<T> getItems() {
        return this.b;
    }

    @Override // com.yy.appbase.ui.widget.status.CommonStatusLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc(int r3) {
        this.a.notifyItemChanged(r3, "invite");
    }

    public void setItemClick(f r1) {
        this.c = r1;
    }

    public void setItems(List<T> r2) {
        if (r.f(r2) == false) goto L6;
        showNoData();
        return;
    L6:
        hideAllStatus();
        this.b = r2;
        this.a.y(r2);
        this.a.notifyDataSetChanged();
    }
}
