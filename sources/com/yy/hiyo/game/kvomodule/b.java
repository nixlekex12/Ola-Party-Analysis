package com.yy.hiyo.game.kvomodule;

import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.http.INetRespCallback;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.j;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes8.dex */
public interface b extends com.yy.appbase.kvomodule.d {
    boolean B(String r1);

    void G(GameInfo r1);

    GamePlayInfoDBBean N();

    List<d> O(List<String> r1, boolean r2, INetRespCallback<List<d>> r3);

    long P(String r1);

    void T(GameInfo r1);

    void X(j r1);

    long c(String r1);

    boolean f(String r1);

    List<GameEmoji> g();

    void h(GameInfo r1);

    void h0(int r1, GameInfoModuleData.a r2);

    void j(long r1, GameInfoModuleData.a r3);

    void l0(GameInfoModuleData.b r1, GameInfoModuleData.a r2);

    GameInfo o(String r1);

    void r0(String r1, GameInfo r2);

    List<GamePlayInfoDBBean> v();

    long y(String r1, @Nonnull String r2);
}
