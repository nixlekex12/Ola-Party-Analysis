package com.yy.hiyo.component.publicscreen.msg;

import com.yy.base.utils.DontProguardClass;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class FollowGuideMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @Nullable
    private String channeldId;

    @Nullable
    private Long contentType;
    private boolean enableClick;

    @Nullable
    private String followAvater;

    @Nullable
    private String followName;

    @Nullable
    private Integer followSex;

    @Nullable
    private Long followUid;

    public FollowGuideMsg() {
        this.enableClick = true;
    }

    @Nullable
    public final String getChanneldId() {
        return this.channeldId;
    }

    @Nullable
    public final Long getContentType() {
        return this.contentType;
    }

    public final boolean getEnableClick() {
        return this.enableClick;
    }

    @Nullable
    public final String getFollowAvater() {
        return this.followAvater;
    }

    @Nullable
    public final String getFollowName() {
        return this.followName;
    }

    @Nullable
    public final Integer getFollowSex() {
        return this.followSex;
    }

    @Nullable
    public final Long getFollowUid() {
        return this.followUid;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final void setChanneldId(@Nullable String r1) {
        this.channeldId = r1;
    }

    public final void setContentType(@Nullable Long r1) {
        this.contentType = r1;
    }

    public final void setEnableClick(boolean r1) {
        this.enableClick = r1;
    }

    public final void setFollowAvater(@Nullable String r1) {
        this.followAvater = r1;
    }

    public final void setFollowName(@Nullable String r1) {
        this.followName = r1;
    }

    public final void setFollowSex(@Nullable Integer r1) {
        this.followSex = r1;
    }

    public final void setFollowUid(@Nullable Long r1) {
        this.followUid = r1;
    }
}
