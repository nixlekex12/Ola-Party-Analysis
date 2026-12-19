package com.yy.hiyo.gamelist.home.adapter.module.coinnew;

import androidx.annotation.Keep;
import net.ihago.act.api.goldcoingame.ExchangeLog;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class CarouselData {
    private String headUrl;
    private String infoText;

    public CarouselData() {
    }

    public static CarouselData parseExchangeLog(ExchangeLog r2) {
        CarouselData r0 = new CarouselData();
        r0.setHeadUrl(r2.head_url);
        r0.setInfoText(r2.txt);
        return r0;
    }

    public String getHeadUrl() {
        return this.headUrl;
    }

    public String getInfoText() {
        return this.infoText;
    }

    public void setHeadUrl(String r1) {
        this.headUrl = r1;
    }

    public void setInfoText(String r1) {
        this.infoText = r1;
    }
}
