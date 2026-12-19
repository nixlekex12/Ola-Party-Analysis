package com.duowan.hiyo.dress.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.theme3d.FurnitureStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class FurnitureInfo extends FurnitureBase {

    @SerializedName("cur")
    @KvoFieldAnnotation(name = "kvo_cur")
    @Nullable
    private FLevelInfo cur;

    @SerializedName("endTime")
    @KvoFieldAnnotation(name = "kvo_end_time")
    private long endTime;

    @KvoFieldAnnotation(name = "kvo_level_list")
    @NotNull
    private final transient com.yy.base.event.kvo.list.a<FLevelInfo> levelList;

    @SerializedName("name")
    @KvoFieldAnnotation(name = "kvo_name")
    @NotNull
    private String name;

    @SerializedName("next")
    @KvoFieldAnnotation(name = "kvo_next")
    @Nullable
    private FLevelInfo next;

    @SerializedName("preview")
    @Nullable
    private FLevelInfo preview;

    @SerializedName("remainTime")
    @KvoFieldAnnotation(name = "kvo_remain_time")
    private long remainTime;

    @SerializedName("show")
    @KvoFieldAnnotation(name = "kvo_show")
    @Nullable
    private FLevelInfo show;

    @SerializedName("startTime")
    @KvoFieldAnnotation(name = "kvo_start_time")
    private long startTime;

    @SerializedName("status")
    @KvoFieldAnnotation(name = "kvo_furniture_status")
    private int status;

    @SerializedName("totalLevel")
    @KvoFieldAnnotation(name = "total_level")
    private int totalLevel;

    public FurnitureInfo(long r1, int r3) {
        super(r1, r3);
        this.name = "";
        this.status = FurnitureStatus.FURNITURE_STATUS_NONE.getValue();
        this.levelList = new com.yy.base.event.kvo.list.a(this, "kvo_level_list");
    }

    @Nullable
    public final FLevelInfo getCur() {
        return this.cur;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final com.yy.base.event.kvo.list.a<FLevelInfo> getLevelList() {
        return this.levelList;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final FLevelInfo getNext() {
        return this.next;
    }

    @Nullable
    public final FLevelInfo getPreview() {
        return this.preview;
    }

    public final long getRemainTime() {
        return this.remainTime;
    }

    @Nullable
    public final FLevelInfo getShow() {
        return this.show;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getTotalLevel() {
        return this.totalLevel;
    }

    public final void setCur(@Nullable FLevelInfo r2) {
        setValue("kvo_cur", r2);
    }

    public final void setEndTime(long r1) {
        setValue("kvo_end_time", Long.valueOf(r1));
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_name", r2);
    }

    public final void setNext(@Nullable FLevelInfo r2) {
        setValue("kvo_next", r2);
    }

    public final void setPreview(@Nullable FLevelInfo r1) {
        this.preview = r1;
    }

    public final void setRemainTime(long r1) {
        setValue("kvo_remain_time", Long.valueOf(r1));
    }

    public final void setShow(@Nullable FLevelInfo r2) {
        setValue("kvo_show", r2);
    }

    public final void setStartTime(long r1) {
        setValue("kvo_start_time", Long.valueOf(r1));
    }

    public final void setStatus(int r2) {
        setValue("kvo_furniture_status", Integer.valueOf(r2));
    }

    public final void setTotalLevel(int r2) {
        setValue("total_level", Integer.valueOf(r2));
    }

    @NotNull
    public String toString() {
        return "FurnitureInfo{id=" + getId() + ",type=" + getType() + ",totalLevel=" + this.totalLevel + ",name=" + this.name + ",status=" + this.status + ",remainTime=" + this.remainTime + ",themeId=" + getThemeId() + ",startTime=" + this.startTime + ",endTime=" + this.endTime + ",cur=" + this.cur + ",next=" + this.next + ",show=" + this.show + "levelList=" + this.levelList + '}';
    }
}
