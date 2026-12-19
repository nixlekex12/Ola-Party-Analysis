package com.yy.hiyo.game.base.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.utils.DontProguardClass;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class SameScreenGameBean {

    @SerializedName("bannerImgColor")
    public String backgroundColor;

    @SerializedName("bannerImgUrl")
    public String bannerImgUrl;

    @SerializedName("defLang")
    public String defLang;

    @SerializedName("desc")
    public String desc;

    @SerializedName("fixing")
    public boolean fixing;

    @SerializedName("gameBackGroundImgUrl")
    public String gameBackGroundImgUrl;

    @SerializedName("gameMode")
    public int gameMode;

    @SerializedName("gameType")
    public int gameType;

    @SerializedName("iconUrl")
    public String iconUrl;

    @SerializedName("gid")
    public String id;

    @SerializedName("grayEnable")
    public boolean isBetaTest;

    @SerializedName("full")
    public boolean isFull;

    @SerializedName("offline")
    public boolean isWaitingOffline;

    @SerializedName("langList")
    public List<String> langList;

    @SerializedName("minSupportApp")
    public int minSupportApp;

    @SerializedName("moduleGray")
    public boolean moduleGray;

    @SerializedName("modulerMd5")
    public String modulerMd5;

    @SerializedName("modulerUrl")
    public String modulerUrl;

    @SerializedName("modulerVer")
    public String modulerVer;

    @SerializedName("modulerVerName")
    public String modulerVerName;

    @SerializedName("name")
    public String name;

    @SerializedName(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION)
    public int screenDire;

    @SerializedName("socketType")
    public int socketType;

    public SameScreenGameBean() {
    }
}
