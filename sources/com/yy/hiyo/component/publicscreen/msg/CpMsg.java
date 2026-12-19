package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CpMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @NotNull
    private String content;

    @NotNull
    private String jumpUrl;

    @NotNull
    private String leftAvatar;
    private long propIdUid;

    @NotNull
    private String rightAvatar;

    public CpMsg() {
        this.leftAvatar = "";
        this.content = "";
        this.rightAvatar = "";
        this.jumpUrl = "";
    }

    public CpMsg(@Nullable BaseImMsg r1) {
        super(r1);
        this.leftAvatar = "";
        this.content = "";
        this.rightAvatar = "";
        this.jumpUrl = "";
        setValid(false);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @NotNull
    public final String getLeftAvatar() {
        return this.leftAvatar;
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    public final long getPropIdUid() {
        return this.propIdUid;
    }

    @NotNull
    public final String getRightAvatar() {
        return this.rightAvatar;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @NotNull
    public CharSequence getSessionTips() {
        return "";
    }

    public final void setContent(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.content = r2;
    }

    public final void setJumpUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.jumpUrl = r2;
    }

    public final void setLeftAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.leftAvatar = r2;
    }

    public final void setPropIdUid(long r1) {
        this.propIdUid = r1;
    }

    public final void setRightAvatar(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.rightAvatar = r2;
    }
}
