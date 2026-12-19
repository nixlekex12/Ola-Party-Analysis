package com.yy.hiyo.wallet.base.pay.bean;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class SuperBeanInfo {
    private final int diamond;
    private final int diamondFrozen;

    @NotNull
    private final String dollar;
    private final int glodCoin;
    private final int goldForzen;
    private final int rate;
    private final int silverCoin;

    @NotNull
    private final String silverDollar;
    private final int silverForzen;
    private final int silverSwitch;
    private final int silverWhitelist;
    private final int transferSilverCnt;

    public SuperBeanInfo() {
        this.silverDollar = "0.00";
        this.dollar = "0.00";
    }

    public final int getDiamond() {
        return this.diamond;
    }

    public final int getDiamondFrozen() {
        return this.diamondFrozen;
    }

    @NotNull
    public final String getDollar() {
        return this.dollar;
    }

    public final int getGlodCoin() {
        return this.glodCoin;
    }

    public final int getGoldForzen() {
        return this.goldForzen;
    }

    public final int getRate() {
        return this.rate;
    }

    public final int getSilverCoin() {
        return this.silverCoin;
    }

    @NotNull
    public final String getSilverDollar() {
        return this.silverDollar;
    }

    public final int getSilverForzen() {
        return this.silverForzen;
    }

    public final int getSilverSwitch() {
        return this.silverSwitch;
    }

    public final int getSilverWhitelist() {
        return this.silverWhitelist;
    }

    public final int getTransferSilverCnt() {
        return this.transferSilverCnt;
    }

    public final boolean isShowSuperBean() {
        if (this.silverSwitch != 1) goto L11;
        int r0 = this.silverWhitelist;
        if (r0 != 1) goto L7;
        return true;
    L7:
        if (r0 != 2) goto L9;
        return true;
    L9:
        if (this.silverCoin <= 0) goto L11;
        return true;
    L11:
        return false;
    }
}
