package com.yy.hiyo.component.publicscreen.msg;

import com.live.party.R;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ShareSmallCardMsg extends BaseImMsg {

    @NotNull
    private String content;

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
    private String smallImageUrl;
    private int source;

    @NotNull
    private String subTitle;

    @NotNull
    private String title;

    @NotNull
    private String type;

    public ShareSmallCardMsg() {
        this.type = "";
        this.id = "";
        this.title = "";
        this.subTitle = "";
        this.content = "";
        this.imgUrl = "";
        this.jumpUrl = "";
        this.pluginId = "";
        this.smallImageUrl = "";
    }

    public ShareSmallCardMsg(@Nullable BaseImMsg r1) {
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
    }

    @NotNull
    public final String getContent() {
        return this.content;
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

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        String r0 = this.type;
        int r1 = r0.hashCode();
        if (r1 == (-1530663951)) goto L18;
        if (r1 == 138064630) goto L14;
        if (r1 != 573843632) goto L23;
        if (r0.equals("live_channel") == false) goto L23;
        String r2 = x0.k(R.string.subtitle_im_session_invitation_live_mode);
        String r3 = "getString(R.string.subti…ion_invitation_live_mode)";
    L21:
        Intrinsics.checkNotNullExpressionValue(r2, r3);
        return r2;
    L23:
        return com.yy.hiyo.share.base.utils.a.a.a(this.type) + this.subTitle;
    L14:
        if (r0.equals("voice_channel") == false) goto L23;
        r2 = x0.k(R.string.subtitle_im_session_invitation_voice_mode);
        r3 = "getString(R.string.subti…on_invitation_voice_mode)";
        goto L21
    L18:
        if (r0.equals("text_channel") == false) goto L23;
        r2 = x0.k(R.string.subtitle_im_session_invitation_base_mode);
        r3 = "getString(R.string.subti…ion_invitation_base_mode)";
        goto L21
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
