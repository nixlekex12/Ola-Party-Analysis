package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.http.CommonHttpHeader;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class GameReportParam {

    @SerializedName("game_id")
    @Nullable
    private String gameId;

    @Nullable
    private String ip;

    @Nullable
    private String mac;

    @Nullable
    private String memo;

    @SerializedName("report_pictures")
    @Nullable
    private List<String> reportPictures;

    @SerializedName("report_texts")
    @Nullable
    private List<String> reportTexts;

    @SerializedName("report_time")
    private long reportTime;

    @SerializedName("report_user_name")
    @Nullable
    private String reportUserName;

    @SerializedName("reported_avatar_url")
    @Nullable
    private String reportedAvatarUrl;

    @SerializedName("reported_uid")
    private long reportedUid;

    @SerializedName("reported_user_name")
    @Nullable
    private String reportedUserName;

    @SerializedName("sign")
    @NotNull
    private String sign;
    private int type;

    public GameReportParam() {
        this.reportTime = System.currentTimeMillis() / ((long) 1000);
        this.sign = "";
    }

    @Nullable
    public final String getGameId() {
        return this.gameId;
    }

    @Nullable
    public final String getIp() {
        return this.ip;
    }

    @Nullable
    public final String getMac() {
        return this.mac;
    }

    @Nullable
    public final String getMemo() {
        return this.memo;
    }

    @Nullable
    public final List<String> getReportPictures() {
        return this.reportPictures;
    }

    @Nullable
    public final List<String> getReportTexts() {
        return this.reportTexts;
    }

    public final long getReportTime() {
        return this.reportTime;
    }

    @Nullable
    public final String getReportUserName() {
        return this.reportUserName;
    }

    @Nullable
    public final String getReportedAvatarUrl() {
        return this.reportedAvatarUrl;
    }

    public final long getReportedUid() {
        return this.reportedUid;
    }

    @Nullable
    public final String getReportedUserName() {
        return this.reportedUserName;
    }

    @NotNull
    public final String getSign() {
        return this.sign;
    }

    public final int getType() {
        return this.type;
    }

    public final void makeSign() {
        String r0 = com.yy.base.utils.n0.g(CommonHttpHeader.getAuthToken() + this.type + this.reportedUid + this.reportTime + this.reportPictures + this.reportTexts);
        Intrinsics.checkNotNullExpressionValue(r0, "getMD5String(builder.toString())");
        this.sign = r0;
    }

    public final void setGameId(@Nullable String r1) {
        this.gameId = r1;
    }

    public final void setIp(@Nullable String r1) {
        this.ip = r1;
    }

    public final void setMac(@Nullable String r1) {
        this.mac = r1;
    }

    public final void setMemo(@Nullable String r1) {
        this.memo = r1;
    }

    public final void setReportPictures(@Nullable List<String> r1) {
        this.reportPictures = r1;
    }

    public final void setReportTexts(@Nullable List<String> r1) {
        this.reportTexts = r1;
    }

    public final void setReportTime(long r1) {
        this.reportTime = r1;
    }

    public final void setReportUserName(@Nullable String r1) {
        this.reportUserName = r1;
    }

    public final void setReportedAvatarUrl(@Nullable String r1) {
        this.reportedAvatarUrl = r1;
    }

    public final void setReportedUid(long r1) {
        this.reportedUid = r1;
    }

    public final void setReportedUserName(@Nullable String r1) {
        this.reportedUserName = r1;
    }

    public final void setSign(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.sign = r2;
    }

    public final void setType(int r1) {
        this.type = r1;
    }
}
