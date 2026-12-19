package com.yy.game.gamemodule.teamgame.teammatch.ui.base;

import android.view.View;
import com.yy.appbase.kvo.UserInfoKS;

/* JADX INFO: loaded from: classes5.dex */
public interface b {

    public interface a {
        void U1(int r1);
    }

    int getSeatItemWidth();

    View getView();

    void setNameShow(boolean r1);

    void setSeatMatching(int r1);

    void setSeatNone(int r1);

    void setUiCallback(a r1);

    void setVisibility(int r1);

    void tb(int r1, UserInfoKS r2);

    void x5(int r1, int r2);
}
