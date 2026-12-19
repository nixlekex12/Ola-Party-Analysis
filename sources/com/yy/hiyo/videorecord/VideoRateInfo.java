package com.yy.hiyo.videorecord;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class VideoRateInfo {

    @SerializedName("codec")
    @Nullable
    private String encodeType;

    @SerializedName("rate")
    @Nullable
    private String rate;
    private int rateVal;

    @SerializedName(RemoteMessageConst.Notification.URL)
    @Nullable
    private String url;

    public VideoRateInfo() {
        this.rateVal = -1;
    }

    @Nullable
    public final String getEncodeType() {
        return this.encodeType;
    }

    @Nullable
    public final String getRate() {
        return this.rate;
    }

    public final int getRateVal() {
        if (this.rateVal != (-1)) goto L12;
        String r0 = this.rate;
        if (r0 == null) goto L9;
        Integer r1 = kotlin.text.h.n(r0);
        if (r1 == null) goto L9;
        int r2 = r1.intValue();
    L10:
        this.rateVal = r2;
    L9:
        r2 = 0;
    L12:
        return this.rateVal;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final void setEncodeType(@Nullable String r1) {
        this.encodeType = r1;
    }

    public final void setRate(@Nullable String r1) {
        this.rate = r1;
    }

    public final void setRateVal(int r1) {
        this.rateVal = r1;
    }

    public final void setUrl(@Nullable String r1) {
        this.url = r1;
    }

    @NotNull
    public String toString() {
        return "rate = " + this.rate + ", url = " + this.url + " , encodeType = " + this.encodeType;
    }
}
