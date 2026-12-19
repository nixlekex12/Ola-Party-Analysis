package com.yy.hiyo.bbs.base.bean;

import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class ChannelPostInfo implements Serializable {

    @Nullable
    private String myChannelId;

    @Nullable
    private Integer myChannelPostOper;

    @Nullable
    private Integer myChannelRole;

    public ChannelPostInfo() {
    }

    @Nullable
    public final String getMyChannelId() {
        return this.myChannelId;
    }

    @Nullable
    public final Integer getMyChannelPostOper() {
        return this.myChannelPostOper;
    }

    @Nullable
    public final Integer getMyChannelRole() {
        return this.myChannelRole;
    }

    public final void setMyChannelId(@Nullable String r1) {
        this.myChannelId = r1;
    }

    public final void setMyChannelPostOper(@Nullable Integer r1) {
        this.myChannelPostOper = r1;
    }

    public final void setMyChannelRole(@Nullable Integer r1) {
        this.myChannelRole = r1;
    }
}
