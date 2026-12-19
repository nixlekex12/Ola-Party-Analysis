package com.yy.hiyo.channel.component.seat;

import android.util.Pair;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface h extends com.yy.hiyo.mvp.base.e {

    public interface a {
        void showGameRule(GameInfo r1);
    }

    boolean A5();

    LiveData<Boolean> C0();

    void Ce();

    boolean E8();

    void G9();

    t<List<View>> Ma();

    t<String> S3();

    LiveData<Boolean> S9();

    LiveData<GameInfo> V();

    boolean X6();

    LiveData<Integer> Ya();

    LiveData<Boolean> ke();

    LiveData<Pair<Boolean, String>> md();

    void nb();

    void showGameRule(GameInfo r1);

    int td();

    void ye();
}
