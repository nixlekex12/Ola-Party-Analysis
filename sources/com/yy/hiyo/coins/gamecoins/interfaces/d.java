package com.yy.hiyo.coins.gamecoins.interfaces;

import com.yy.appbase.data.GameHistoryBean;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface d {

    public static final class a {
        public static void a(@NotNull d r0, @NotNull List<? extends GameHistoryBean> r1) {
            Intrinsics.checkNotNullParameter(r1, "list");
        }
    }

    void A9(long r1, @NotNull com.yy.hiyo.coins.gamecoins.bean.a r3);

    void Cb(@NotNull List<com.yy.hiyo.coins.gamecoins.bean.b> r1);

    void G4(int r1, @NotNull GameInfo r2, @NotNull c r3);

    void Hb(int r1, int r2, int r3);

    void J6(boolean r1, long r2, int r4);

    void o7();

    void p5();

    void setGameHistory(@NotNull List<? extends GameHistoryBean> r1);

    void u0(@NotNull String r1);

    void u4(int r1, long r2, long r4);

    void ub(long r1, long r3);

    void z8(int r1, int r2);
}
