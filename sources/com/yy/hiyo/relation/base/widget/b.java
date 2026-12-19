package com.yy.hiyo.relation.base.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public class b extends BaseItemBinder.ViewHolder<com.yy.hiyo.relation.base.follow.bean.a> {

    class a extends BaseItemBinder<com.yy.hiyo.relation.base.follow.bean.a, BaseItemBinder.ViewHolder<com.yy.hiyo.relation.base.follow.bean.a>> {
        a() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        @NonNull
        protected /* bridge */ /* synthetic */ RecyclerView.a0 f(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
            return n(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        @NonNull
        protected BaseItemBinder.ViewHolder<com.yy.hiyo.relation.base.follow.bean.a> n(@NonNull LayoutInflater r2, @NonNull ViewGroup r3) {
            return new b(new YYView(r2.getContext()));
        }
    }

    public b(View r1) {
        super(r1);
    }

    public static BaseItemBinder s() {
        return new a();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.relation.base.follow.bean.a r1) {
        t(r1);
    }

    public void t(com.yy.hiyo.relation.base.follow.bean.a r4) {
        super.setData(r4);
        RecyclerView.LayoutParams r0 = new RecyclerView.LayoutParams(r4.c(), r4.b());
        this.itemView.setLayoutParams(r0);
        this.itemView.setBackgroundColor(r4.a());
    }
}
