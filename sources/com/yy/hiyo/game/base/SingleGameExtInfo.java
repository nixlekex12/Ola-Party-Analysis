package com.yy.hiyo.game.base;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes8.dex */
public class SingleGameExtInfo {

    @SerializedName("animLeftBottom")
    public String animLeftBottom;

    @SerializedName("animLeftTop")
    public String animLeftTop;

    @SerializedName("animRightCenter")
    public String animRightCenter;

    @SerializedName("bottomColor")
    public String bottomColor;

    @SerializedName("gameDuration")
    public int gameDuration;

    @SerializedName("imBannerUrl")
    public String imBannerUrl;

    @SerializedName("shareBackGroundUrl")
    public String shareBGUrl;

    @SerializedName("tmpBackGroundUrl")
    public String tmpBackGroundUrl;

    @SerializedName("viewColor")
    public String viewColor;

    public SingleGameExtInfo() {
        this.animLeftBottom = "";
        this.animLeftTop = "";
        this.animRightCenter = "";
        this.imBannerUrl = "";
        this.shareBGUrl = "";
        this.viewColor = "";
    }

    public String toString() {
        return "SingleGameExtInfo{animLeftBottom='" + this.animLeftBottom + "', animLeftTop='" + this.animLeftTop + "', animRightCenter='" + this.animRightCenter + "', imBannerUrl='" + this.imBannerUrl + "', shareBGUrl='" + this.shareBGUrl + "', viewColor='" + this.viewColor + "', tmpBackGroundUrl='" + this.tmpBackGroundUrl + "', gameDuration='" + this.gameDuration + "', bottomColor='" + this.bottomColor + "'}";
    }
}
