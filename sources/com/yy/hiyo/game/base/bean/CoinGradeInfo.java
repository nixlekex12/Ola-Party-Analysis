package com.yy.hiyo.game.base.bean;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.rec.srv.home.GoldCoinGradeType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class CoinGradeInfo {

    @NotNull
    private String desc;
    private int gradType;
    private int initialBet;

    @NotNull
    private List<Integer> magnifications;
    private int threshold;
    private int ticket;

    public CoinGradeInfo() {
        this.gradType = GoldCoinGradeType.GOLD_COIN_GRADE_NONE.getValue();
        this.desc = "";
        this.magnifications = new ArrayList();
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    public final int getGradType() {
        return this.gradType;
    }

    public final int getInitialBet() {
        return this.initialBet;
    }

    @NotNull
    public final List<Integer> getMagnifications() {
        return this.magnifications;
    }

    public final int getThreshold() {
        return this.threshold;
    }

    public final int getTicket() {
        return this.ticket;
    }

    public final void setDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.desc = r2;
    }

    public final void setGradType(int r1) {
        this.gradType = r1;
    }

    public final void setInitialBet(int r1) {
        this.initialBet = r1;
    }

    public final void setMagnifications(@NotNull List<Integer> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.magnifications = r2;
    }

    public final void setThreshold(int r1) {
        this.threshold = r1;
    }

    public final void setTicket(int r1) {
        this.ticket = r1;
    }

    @NotNull
    public String toString() {
        return "CoinGradeInfo{gradType=" + this.gradType + ",desc=" + this.desc + ",ticket=" + this.ticket + ",initialBet=" + this.initialBet + ",threshold=" + this.threshold + ",magnifications=" + this.magnifications + '}';
    }
}
