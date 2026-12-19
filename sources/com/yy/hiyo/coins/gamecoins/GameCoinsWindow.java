package com.yy.hiyo.coins.gamecoins;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.yy.appbase.data.GameHistoryBean;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.GoldCoinGradeType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GameCoinsWindow extends DefaultWindow implements com.yy.hiyo.coins.gamecoins.interfaces.d {

    @Nullable
    private com.yy.hiyo.coins.gamecoins.interfaces.d a;

    public GameCoinsWindow(@Nullable Context r5, @Nullable g0 r6, @Nullable String r7, @NotNull GameInfo r8, @Nullable com.yy.hiyo.game.service.bean.a r9) {
        Intrinsics.checkNotNullParameter(r8, "gInfo");
        super(r5, r6, r7);
        CoinGradeInfo r10 = null;
        if (r9 == null) goto L5;
        Object r11 = r9.getExtendValue("coin_grade", null);
    L7:
        if ((r11 instanceof CoinGradeInfo) == false) goto L9;
        r10 = (CoinGradeInfo) r11;
    L9:
        int r0 = 0;
        int r1 = 2;
        if (r8.getScreenDire() != 2) goto L23;
        if (r8.getGameMode() != 1) goto L17;
        if (wc(r10) == false) goto L17;
        r1 = 1;
    L32:
        n r12 = new n();
        Intrinsics.e(r5);
        com.yy.hiyo.coins.gamecoins.interfaces.d r13 = r12.a(r5, r1);
        this.a = r13;
        if ((r13 instanceof ViewGroup) == false) goto L35;
        ViewGroup r14 = getBaseLayer();
        Object r15 = this.a;
        Intrinsics.f(r15, "null cannot be cast to non-null type android.view.ViewGroup");
        r14.addView((ViewGroup) r15);
    L35:
        if (r1 == 1) goto L39;
        if (r1 == 3) goto L39;
        if (r1 == 5) goto L39;
        r0 = 3;
    L39:
        setScreenOrientationType(r0);
        setNeedFullScreen(true);
        setWindowType(115);
        setOnClickListener(new z());
        return;
    L17:
        if (r8.getGameMode() == 1) goto L19;
    L21:
        r1 = 3;
        goto L32
    L19:
        if (wc(r10) == true) goto L21;
        r1 = 5;
        goto L32
    L23:
        if (r8.getGameMode() != 1) goto L28;
        if (wc(r10) == false) goto L28;
        r1 = 0;
    L28:
        if (r8.getGameMode() != 1) goto L32;
        if (wc(r10) == true) goto L32;
        r1 = 4;
        goto L32
    L5:
        r11 = null;
        goto L7
    }

    public static /* synthetic */ void uc(View r0) {
        xc(r0);
    }

    private static final boolean wc(CoinGradeInfo r1) {
        if (r1 != null) goto L4;
    L7:
        return true;
    L4:
        if (r1.getGradType() == GoldCoinGradeType.GOLD_COIN_GRADE_NONE.getValue()) goto L7;
        return false;
    }

    private static final void xc(View r0) {
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void A9(long r2, @NotNull com.yy.hiyo.coins.gamecoins.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, "result");
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.A9(r2, r4);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void Cb(@NotNull List<com.yy.hiyo.coins.gamecoins.bean.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "user");
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.Cb(r2);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void G4(int r2, @NotNull GameInfo r3, @NotNull com.yy.hiyo.coins.gamecoins.interfaces.c r4) {
        Intrinsics.checkNotNullParameter(r3, "gInfo");
        Intrinsics.checkNotNullParameter(r4, "callBack");
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.G4(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void Hb(int r2, int r3, int r4) {
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.Hb(r2, r3, r4);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void J6(boolean r2, long r3, int r5) {
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.J6(r2, r3, r5);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void o7() {
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    protected void onWindowStateChange(byte r2) {
        super.onWindowStateChange(r2);
        if (1 != r2) goto L8;
        com.yy.hiyo.coins.gamecoins.interfaces.d r3 = this.a;
        if (r3 == null) goto L9;
        r3.o7();
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void p5() {
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.p5();
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void setGameHistory(@NotNull List<? extends GameHistoryBean> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.setGameHistory(r2);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void u0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "tips");
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.u0(r2);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void u4(int r7, long r8, long r10) {
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.u4(r7, r8, r10);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void ub(long r2, long r4) {
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.ub(r2, r4);
        return;
    }

    @Override // com.yy.hiyo.coins.gamecoins.interfaces.d
    public void z8(int r2, int r3) {
        com.yy.hiyo.coins.gamecoins.interfaces.d r0 = this.a;
        if (r0 == null) goto L6;
        r0.z8(r2, r3);
        return;
    }
}
