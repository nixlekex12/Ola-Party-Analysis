package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class AchorSitDownMsg extends BaseImMsg {

    @NotNull
    private String channelId;

    @NotNull
    private String gid;

    @NotNull
    private String parentId;
    private int pluginType;
    private long sitdownUid;

    public AchorSitDownMsg() {
        this.parentId = "";
        this.channelId = "";
        this.gid = "";
    }

    public AchorSitDownMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.parentId = "";
        this.channelId = "";
        this.gid = "";
        setValid(false);
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final String getGid() {
        return this.gid;
    }

    @NotNull
    public final String getParentId() {
        return this.parentId;
    }

    public final int getPluginType() {
        return this.pluginType;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    public final long getSitdownUid() {
        return this.sitdownUid;
    }

    public final void setChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.channelId = r2;
    }

    public final void setGid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.gid = r2;
    }

    public final void setParentId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.parentId = r2;
    }

    public final void setPluginType(int r1) {
        this.pluginType = r1;
    }

    public final void setSitdownUid(long r1) {
        this.sitdownUid = r1;
    }
}
