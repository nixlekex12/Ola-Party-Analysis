package com.yy.hiyo.wallet.base.revenue.gift.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public class GiftBroadcastMessage {
    private String expand;

    @SerializedName(HiAnalyticsConstant.BI_KEY_APP_ID)
    private int mAppId;

    @SerializedName("business_type")
    private int mBusinessType;

    @SerializedName("props_count")
    private int mPropsCount;

    @SerializedName("props_currency_amount")
    private long mPropsCurrencyAmount;

    @SerializedName("props_id")
    private int mPropsId;

    @SerializedName("recv_nick_name")
    private String mRecvNickName;

    @SerializedName("recv_uid")
    private long mRecvUid;

    @SerializedName("recv_yy_num")
    private String mRecvYyNum;

    @SerializedName("used_channel")
    private int mUsedChannel;

    @SerializedName("used_time")
    private long mUsedTime;

    @SerializedName("user_nick_name")
    private String mUserNickName;

    @SerializedName("user_yy_num")
    private String mUserYyNum;
    private long uid;
    private long uri;
    private int version;

    public GiftBroadcastMessage() {
    }

    public int getAppId() {
        return this.mAppId;
    }

    public int getBusinessType() {
        return this.mBusinessType;
    }

    public String getExpand() {
        return this.expand;
    }

    public int getPropsCount() {
        return this.mPropsCount;
    }

    public long getPropsCurrencyAmount() {
        return this.mPropsCurrencyAmount;
    }

    public int getPropsId() {
        return this.mPropsId;
    }

    public String getRecvNickname() {
        return this.mRecvNickName;
    }

    public long getRecvUid() {
        return this.mRecvUid;
    }

    public long getUid() {
        return this.uid;
    }

    public long getUri() {
        return this.uri;
    }

    public int getUsedChannel() {
        return this.mUsedChannel;
    }

    public long getUsedTime() {
        return this.mUsedTime;
    }

    public String getUserNickname() {
        return this.mUserNickName;
    }

    public int getVersion() {
        return this.version;
    }
}
