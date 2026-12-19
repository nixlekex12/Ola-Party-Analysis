package com.yy.hiyo.gamelist.home;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.hiyo.gamelist.home.adapter.IHomeListAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface u {
    void A2();

    void K();

    void M();

    void N();

    boolean O0(int r1, int r2);

    boolean a(int r1);

    void d0(int r1);

    IHomeListAdapter d2();

    View getGameCollectLayer();

    ViewGroup getHomeAdContainer();

    List<? super com.yy.hiyo.gamelist.base.bean.d> getHomeListData();

    @NonNull
    RecyclerView getRecyclerView();

    void notifyItemRemoved(int r1);

    void onHomeMainShow();

    void setHomeListData(List<? extends com.yy.hiyo.gamelist.base.bean.d> r1);
}
