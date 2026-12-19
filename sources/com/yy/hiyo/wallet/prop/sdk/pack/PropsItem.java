package com.yy.hiyo.wallet.prop.sdk.pack;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class PropsItem {

    @SerializedName("totalCount")
    private int count;

    @SerializedName("lastExpireCount")
    private int expireCount;

    @SerializedName("lastLeftTime")
    private int expireDate;
    private int propsId;

    public PropsItem() {
    }

    public final int getCount() {
        return this.count;
    }

    public final int getExpireCount() {
        return this.expireCount;
    }

    public final int getExpireDate() {
        return this.expireDate;
    }

    public final int getPropsId() {
        return this.propsId;
    }

    public final void setCount(int r1) {
        this.count = r1;
    }

    public final void setExpireCount(int r1) {
        this.expireCount = r1;
    }

    public final void setExpireDate(int r1) {
        this.expireDate = r1;
    }

    public final void setPropsId(int r1) {
        this.propsId = r1;
    }
}
