package com.yy.hiyo.gamelist.home.adapter.item.coingame;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import com.yy.hiyo.gamelist.home.adapter.module.coinnew.CarouselData;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class HomeCoinGameWindow extends DefaultWindow {
    private c a;

    public HomeCoinGameWindow(Context r2, String r3, d r4) {
        super(r2, r4, "HomeCoinGame");
        if (this.a != null) goto L5;
        this.a = new c(r2, r3, r4);
    L5:
        getBaseLayer().addView(this.a);
    }

    public void Ac(int r2, int r3) {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.X3(r2, r3);
        return;
    }

    public void setActivityInfoList(List<CoinActivityInfo> r2) {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.setActivityInfoList(r2);
        return;
    }

    public void setCoinInfo(long r2) {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.setCoinInfo(r2);
        return;
    }

    public void setData(List<CoinGameItemData> r2) {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }

    public void uc() {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.N3();
        return;
    }

    public void wc() {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.P3();
        return;
    }

    public void xc(List<CarouselData> r2) {
        c r0 = this.a;
        if (r0 == null) goto L6;
        r0.M3(r2);
        return;
    }
}
