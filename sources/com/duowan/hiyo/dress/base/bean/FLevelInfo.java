package com.duowan.hiyo.dress.base.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.theme3d.FurnitureStatus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class FLevelInfo extends com.yy.base.event.kvo.e {

    @SerializedName("crystal")
    @KvoFieldAnnotation(name = "kvo_crystal")
    private long crystal;
    private long furId;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @KvoFieldAnnotation(name = "kvo_icon")
    @NotNull
    private String icon;

    @SerializedName("level")
    @KvoFieldAnnotation(name = "kvo_level")
    private int level;

    @SerializedName("resId")
    @KvoFieldAnnotation(name = "kvo_res_id")
    private long resId;

    @SerializedName("resourceUrl")
    @KvoFieldAnnotation(name = "kvo_resource_url")
    @NotNull
    private String resourceUrl;
    private transient long score;

    @SerializedName("status")
    @KvoFieldAnnotation(name = "kvo_level_status")
    private int status;

    @SerializedName("ticket")
    @KvoFieldAnnotation(name = "kvo_ticket")
    private long ticket;

    @SerializedName(CrashHianalyticsData.TIME)
    @KvoFieldAnnotation(name = "kvo_time")
    private long time;

    @SerializedName("unityResourceUrl")
    @KvoFieldAnnotation(name = "kvo_unityResource_url")
    @NotNull
    private String unityResourceUrl;

    public FLevelInfo() {
        this.resourceUrl = "";
        this.unityResourceUrl = "";
        this.icon = "";
        this.status = FurnitureStatus.FURNITURE_STATUS_NONE.getValue();
    }

    public final long getCrystal() {
        return this.crystal;
    }

    public final long getFurId() {
        return this.furId;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getLevel() {
        return this.level;
    }

    public final long getResId() {
        return this.resId;
    }

    @NotNull
    public final String getResourceUrl() {
        return this.resourceUrl;
    }

    public final long getScore() {
        return this.score;
    }

    public final int getStatus() {
        return this.status;
    }

    public final long getTicket() {
        return this.ticket;
    }

    public final long getTime() {
        return this.time;
    }

    @NotNull
    public final String getUnityResourceUrl() {
        return this.unityResourceUrl;
    }

    public final void setCrystal(long r1) {
        setValue("kvo_crystal", Long.valueOf(r1));
    }

    public final void setFurId(long r1) {
        this.furId = r1;
    }

    public final void setIcon(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_icon", r2);
    }

    public final void setLevel(int r2) {
        setValue("kvo_level", Integer.valueOf(r2));
    }

    public final void setResId(long r1) {
        setValue("kvo_res_id", Long.valueOf(r1));
    }

    public final void setResourceUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_resource_url", r2);
    }

    public final void setScore(long r1) {
        this.score = r1;
    }

    public final void setStatus(int r2) {
        setValue("kvo_level_status", Integer.valueOf(r2));
    }

    public final void setTicket(long r1) {
        setValue("kvo_ticket", Long.valueOf(r1));
    }

    public final void setTime(long r1) {
        setValue("kvo_time", Long.valueOf(r1));
    }

    public final void setUnityResourceUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_unityResource_url", r2);
    }

    @NotNull
    public String toString() {
        return "FLeveInfo{resId=" + this.resId + ",level=" + this.level + ",ticket=" + this.ticket + ",time=" + this.time + ",crystal=" + this.crystal + ",resourceUrl=" + this.resourceUrl + ",unityResourceUrl=" + this.unityResourceUrl + ",icon=" + this.icon + ",status=" + this.status + "},score=" + this.score + '}';
    }
}
