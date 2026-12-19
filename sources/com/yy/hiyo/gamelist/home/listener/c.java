package com.yy.hiyo.gamelist.home.listener;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.base.bean.d;
import com.yy.hiyo.gamelist.home.r;
import com.yy.hiyo.gamelist.home.s;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public interface c extends r {
    void enterGameMiddlePage(GameInfo r1, boolean r2, int r3, int r4);

    FragmentActivity getActivity();

    @Nullable
    Pair<List<? extends d>, Boolean> getHomeDataLocal();

    s getMainContainer();

    void onBindViewHolder(com.yy.hiyo.gamelist.home.adapter.c r1, int r2);

    void onCreateViewHolder(com.yy.hiyo.gamelist.home.adapter.c r1);

    void onHomeDataChanged(@Nullable List<? extends d> r1, boolean r2);

    void onHomeMainShow();

    void requestData();

    void scrollByType(String r1, String r2);

    void scrollToTargetModule(long r1);

    void startGame(String r1, GameExtraInfo r2);
}
