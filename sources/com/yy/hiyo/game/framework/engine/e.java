package com.yy.hiyo.game.framework.engine;

import android.view.ViewGroup;
import com.yy.hiyo.game.base.gamemode.IGameDownloadInterface;
import com.yy.hiyo.game.base.gamemode.IGameMessageInterface;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface e {
    void b(int r1);

    void c(String r1, String[] r2);

    com.yy.hiyo.game.service.bean.c o2();

    void onDestroy();

    void onLowMemory();

    void onPause();

    void onResume();

    @Nullable
    IGameMessageInterface p2();

    void q2(g r1);

    void r();

    void r2(ViewGroup r1);

    @Nullable
    IGameDownloadInterface s2();
}
