package com.yy.game.gamemodule.pkgame.gameresult;

import android.view.View;
import androidx.annotation.Nullable;
import com.yy.hiyo.game.base.GameResultBean;
import java.util.Map;
import net.ihago.money.api.mpl.GetUserVitalityRupeeRes;

/* JADX INFO: loaded from: classes5.dex */
public interface l extends com.yy.game.b {
    String A(int r1);

    void BK();

    void C0();

    View DD();

    boolean E8();

    void I1(long r1);

    void Jp(String r1, Map<String, String> r2);

    com.yy.hiyo.game.service.bean.j K2();

    void PH(boolean r1);

    int a2();

    void bu(com.yy.appbase.callback.b<GetUserVitalityRupeeRes> r1);

    void d0();

    View gc();

    @Nullable
    GameResultBean getResult();

    void i2(String r1);

    void l0(long r1);

    void l4(long r1);

    View sm();

    void tq();

    void vB();

    void xh();
}
