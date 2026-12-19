package com.yy.hiyo.gamelist.home.adapter;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface IHomeListAdapter {

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterTriggerType {
    }

    void d(e<c> r1);

    void e(RecyclerView r1);

    RecyclerView.Adapter<? extends c> g();

    List<? super com.yy.hiyo.gamelist.base.bean.d> getData();

    int getItemCount();

    void l(RecyclerView r1, int r2);

    void notifyItemRemoved(int r1);

    void setData(List<? extends com.yy.hiyo.gamelist.base.bean.d> r1);
}
