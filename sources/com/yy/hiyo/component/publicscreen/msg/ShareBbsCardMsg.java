package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareBbsCardMsg extends BaseImMsg {

    @NotNull
    private String content;

    @NotNull
    private String extra;

    @NotNull
    private String id;

    @NotNull
    private String imgUrl;
    private boolean isShowCircleIcon;

    @NotNull
    private String jumpUrl;

    @NotNull
    private String pluginId;

    @NotNull
    private String reverse;

    @NotNull
    private String smallImageUrl;
    private int source;

    @NotNull
    private String subTitle;

    @NotNull
    private String title;

    @NotNull
    private String type;

    public ShareBbsCardMsg() {
        this.type = "";
        this.id = "";
        this.title = "";
        this.subTitle = "";
        this.content = "";
        this.imgUrl = "";
        this.jumpUrl = "";
        this.pluginId = "";
        this.smallImageUrl = "";
        this.extra = "";
        this.reverse = "";
    }

    public ShareBbsCardMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.type = "";
        this.id = "";
        this.title = "";
        this.subTitle = "";
        this.content = "";
        this.imgUrl = "";
        this.jumpUrl = "";
        this.pluginId = "";
        this.smallImageUrl = "";
        this.extra = "";
        this.reverse = "";
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImgUrl() {
        return this.imgUrl;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getPluginId() {
        return this.pluginId;
    }

    @NotNull
    public final String getReverse() {
        return this.reverse;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return com.yy.hiyo.share.base.utils.a.a.a(this.type) + this.subTitle;
    }

    @NotNull
    public final String getSmallImageUrl() {
        return this.smallImageUrl;
    }

    public final int getSource() {
        return this.source;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final boolean isShowCircleIcon() {
        return this.isShowCircleIcon;
    }

    public final void setContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.content = r2;
    }

    public final void setExtra(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.extra = r2;
    }

    public final void setId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.id = r2;
    }

    public final void setImgUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.imgUrl = r2;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setPluginId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.pluginId = r2;
    }

    public final void setReverse(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.reverse = r2;
    }

    public final void setShowCircleIcon(boolean r1) {
        this.isShowCircleIcon = r1;
    }

    public final void setSmallImageUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.smallImageUrl = r2;
    }

    public final void setSource(int r1) {
        this.source = r1;
    }

    public final void setSubTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.subTitle = r2;
    }

    public final void setTitle(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.title = r2;
    }

    public final void setType(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.type = r2;
    }
}
