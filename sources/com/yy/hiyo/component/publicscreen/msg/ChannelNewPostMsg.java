package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ChannelNewPostMsg extends BaseImMsg {

    @NotNull
    private String channelId;

    @NotNull
    private String postId;
    private long postUid;

    public ChannelNewPostMsg() {
        this.postId = "";
        this.channelId = "";
    }

    public ChannelNewPostMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.postId = "";
        this.channelId = "";
        setValid(false);
    }

    @NotNull
    public final String getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final String getPostId() {
        return this.postId;
    }

    public final long getPostUid() {
        return this.postUid;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    public final void setChannelId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.channelId = r2;
    }

    public final void setPostId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.postId = r2;
    }

    public final void setPostUid(long r1) {
        this.postUid = r1;
    }
}
