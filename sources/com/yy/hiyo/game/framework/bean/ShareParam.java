package com.yy.hiyo.game.framework.bean;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ShareParam {

    @NotNull
    private String bgSoundPath;

    @NotNull
    private String comPath;

    @NotNull
    private String coverPath;

    @NotNull
    private final String gameId;

    @NotNull
    private final String hagoShareParam;

    @NotNull
    private final String innerJumpLink;
    private final int innerMode;
    private final long otherUid;

    @NotNull
    private final String outerJumpLink;

    @NotNull
    private String preViewPath;
    private final int score;
    private final int star;

    @NotNull
    private final String tagId;

    @NotNull
    private String webUrl;

    public ShareParam() {
        this.preViewPath = "";
        this.comPath = "";
        this.coverPath = "";
        this.gameId = "";
        this.innerMode = -1;
        this.innerJumpLink = "";
        this.tagId = "";
        this.webUrl = "";
        this.outerJumpLink = "";
        this.hagoShareParam = "";
        this.bgSoundPath = "";
    }

    @NotNull
    public final String getBgSoundPath() {
        return this.bgSoundPath;
    }

    @NotNull
    public final String getComPath() {
        return this.comPath;
    }

    @NotNull
    public final String getCoverPath() {
        return this.coverPath;
    }

    @NotNull
    public final String getGameId() {
        return this.gameId;
    }

    @NotNull
    public final String getHagoShareParam() {
        return this.hagoShareParam;
    }

    @NotNull
    public final String getInnerJumpLink() {
        return this.innerJumpLink;
    }

    public final int getInnerMode() {
        return this.innerMode;
    }

    public final long getOtherUid() {
        return this.otherUid;
    }

    @NotNull
    public final String getOuterJumpLink() {
        return this.outerJumpLink;
    }

    @NotNull
    public final String getPreViewPath() {
        return this.preViewPath;
    }

    public final int getScore() {
        return this.score;
    }

    public final int getStar() {
        return this.star;
    }

    @NotNull
    public final String getTagId() {
        return this.tagId;
    }

    @NotNull
    public final String getWebUrl() {
        return this.webUrl;
    }

    public final void setBgSoundPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.bgSoundPath = r2;
    }

    public final void setComPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.comPath = r2;
    }

    public final void setCoverPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.coverPath = r2;
    }

    public final void setPreViewPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.preViewPath = r2;
    }

    public final void setWebUrl(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.webUrl = r2;
    }
}
