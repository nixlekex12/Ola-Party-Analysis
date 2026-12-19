package com.yy.hiyo.coins.gamecoins.view;

import android.content.Context;
import android.view.KeyEvent;
import com.live.party.R;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GameCoinGradeBaseView extends c {

    @Nullable
    private AbsCoinGameHistoryView A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private final kotlin.j C;

    @Nullable
    private final GameCoinStateData D;

    @Nullable
    private AbsCoinGameHistoryView z;

    public GameCoinGradeBaseView(@Nullable Context r2) {
        super(r2);
        this.B = kotlin.k.b(new GameCoinGradeBaseView$bettingAmountView$2(this));
        this.C = kotlin.k.b(new GameCoinGradeBaseView$coinGradeDoubleResultView$2(this));
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L7;
        com.yy.hiyo.coins.base.g r4 = (com.yy.hiyo.coins.base.g) r3.U(com.yy.hiyo.coins.base.g.class);
        if (r4 == null) goto L7;
        GameCoinStateData r5 = r4.CL();
    L8:
        this.D = r5;
        return;
    L7:
        r5 = null;
        goto L8
    }

    private final void Jc() {
        GameCoinStateData r0 = this.D;
        boolean r1 = true;
        if (r0 == null) goto L9;
        com.yy.hiyo.coins.base.a r2 = r0.coinWorth;
        if (r2 == null) goto L9;
        if (r2.a() != true) goto L9;
    L10:
        AbsCoinGradeMultipleResultView r3 = getCoinGradeDoubleResultView();
        if (r1 == false) goto L13;
        r3.t3(this.D.coinWorth);
        return;
    L13:
        r3.s3();
        return;
    L9:
        r1 = false;
        goto L10
    }

    private final CoinGradeBettingAmountView getBettingAmountView() {
        return (CoinGradeBettingAmountView) this.B.getValue();
    }

    private final AbsCoinGradeMultipleResultView getCoinGradeDoubleResultView() {
        return (AbsCoinGradeMultipleResultView) this.C.getValue();
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c, com.yy.hiyo.coins.gamecoins.interfaces.d
    public void G4(int r2, @NotNull GameInfo r3, @NotNull com.yy.hiyo.coins.gamecoins.interfaces.c r4) {
        Intrinsics.checkNotNullParameter(r3, "gameInfo");
        Intrinsics.checkNotNullParameter(r4, "callbacks");
        super.G4(r2, r3, r4);
        this.z = (AbsCoinGameHistoryView) findViewById(R.id.cghv_game_history_other);
        this.A = (AbsCoinGameHistoryView) findViewById(R.id.cghv_game_history_self);
        Jc();
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c
    @NotNull
    public com.yy.hiyo.coins.gamecoins.interfaces.a getBettingAmount() {
        KeyEvent.Callback r0 = findViewById(R.id.bav);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById<CoinGradeBettingAmountView>(R.id.bav)");
        return (com.yy.hiyo.coins.gamecoins.interfaces.a) r0;
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.coins.gamecoins.view.c, com.yy.hiyo.coins.gamecoins.interfaces.d
    public void setGameHistory(@NotNull List<? extends GameHistoryBean> r4) {
        Intrinsics.checkNotNullParameter(r4, "list");
        if (com.yy.base.utils.r.t(r4) < 2) goto L17;
        GameHistoryBean r0 = r4.get(0);
        AbsCoinGameHistoryView r1 = this.z;
        if (r1 == null) goto L7;
        r1.setTotal(r0.totalCount);
    L7:
        AbsCoinGameHistoryView r2 = this.z;
        if (r2 == null) goto L10;
        r2.setWin(r0.winCount);
    L10:
        GameHistoryBean r5 = r4.get(1);
        AbsCoinGameHistoryView r3 = this.A;
        if (r3 == null) goto L13;
        r3.setTotal(r5.totalCount);
    L13:
        AbsCoinGameHistoryView r6 = this.A;
        if (r6 == null) goto L18;
        r6.setWin(r5.winCount);
        return;
    L18:
        return;
    }
}
