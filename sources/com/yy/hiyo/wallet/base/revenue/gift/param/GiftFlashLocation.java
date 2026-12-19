package com.yy.hiyo.wallet.base.revenue.gift.param;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import com.yy.base.event.kvo.e;

/* JADX INFO: loaded from: classes9.dex */
public class GiftFlashLocation extends e {
    private int enterType;
    private int marginLeft;
    private int marginTop;

    @KvoFieldAnnotation(name = "updateFlag")
    private boolean updateFlag;

    public GiftFlashLocation() {
    }

    public int getEnterType() {
        return this.enterType;
    }

    public int getMarginTop() {
        return this.marginTop;
    }

    public void notifyLocationChanged() {
        setValue("updateFlag", Boolean.valueOf(!this.updateFlag));
    }

    public void setEnterType(int r1) {
        this.enterType = r1;
    }

    public void setMarginLeft(int r1) {
        this.marginLeft = r1;
    }

    public void setMarginTop(int r1) {
        this.marginTop = r1;
    }

    public String toString() {
        return "{marginLeft=" + this.marginLeft + ", marginTop=" + this.marginTop + '}';
    }
}
