package com.yy.hiyo.channel.base.bean;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public final class ChannelActivityBean {

    @SerializedName("act_id")
    @NotNull
    private String actId;

    @SerializedName("cid")
    @NotNull
    private String cid;

    @SerializedName("cover")
    @NotNull
    private String cover;

    @SerializedName("desc")
    @NotNull
    private String desc;

    @SerializedName("end_at")
    private long endTime;

    @SerializedName("jump_url")
    private long jumpUrl;

    @SerializedName("name")
    @NotNull
    private String name;

    @SerializedName("start_at")
    private long startTime;

    @SerializedName("status")
    private int status;

    @SerializedName("uid")
    @NotNull
    private String uid;

    public ChannelActivityBean() {
        this.actId = "";
        this.cid = "";
        this.uid = "";
        this.name = "";
        this.desc = "";
        this.cover = "";
    }

    @NotNull
    public final String getActId() {
        return this.actId;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }

    @NotNull
    public final String getCover() {
        return this.cover;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final long getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public final void setActId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.actId = r2;
    }

    public final void setCid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cid = r2;
    }

    public final void setCover(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.cover = r2;
    }

    public final void setDesc(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.desc = r2;
    }

    public final void setEndTime(long r1) {
        this.endTime = r1;
    }

    public final void setJumpUrl(long r1) {
        this.jumpUrl = r1;
    }

    public final void setName(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.name = r2;
    }

    public final void setStartTime(long r1) {
        this.startTime = r1;
    }

    public final void setStatus(int r1) {
        this.status = r1;
    }

    public final void setUid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.uid = r2;
    }
}
