package com.yy.hiyo.wallet.prop.gift.data.bean;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends c {
    private final int a;

    public d(int r1) {
        this.a = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof d) == true) goto L9;
        return false;
    L9:
        if (this.a == ((d) r4).a) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getGiftId() {
        return this.a;
    }

    public int hashCode() {
        return this.a;
    }

    @NotNull
    public String toString() {
        return "GiftPanelShowNotifyInfo(giftId=" + this.a + ')';
    }
}
