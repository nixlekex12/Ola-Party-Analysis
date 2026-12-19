package com.yy.hiyo.channel.base.bean;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class KTVPlayerInfo implements Serializable {

    @Nullable
    private String lyricUrl;

    @Nullable
    private String singer;

    @Nullable
    private String songCover;

    @Nullable
    private String songId;

    @Nullable
    private String songName;

    @Nullable
    private String songUrl;

    public KTVPlayerInfo() {
        this.songId = "";
        this.songName = "";
        this.singer = "";
        this.lyricUrl = "";
        this.songCover = "";
        this.songUrl = "";
    }

    @Nullable
    public final String getLyricUrl() {
        return this.lyricUrl;
    }

    @Nullable
    public final String getSinger() {
        return this.singer;
    }

    @Nullable
    public final String getSongCover() {
        return this.songCover;
    }

    @Nullable
    public final String getSongId() {
        return this.songId;
    }

    @Nullable
    public final String getSongName() {
        return this.songName;
    }

    @Nullable
    public final String getSongUrl() {
        return this.songUrl;
    }

    public final void setLyricUrl(@Nullable String r1) {
        this.lyricUrl = r1;
    }

    public final void setSinger(@Nullable String r1) {
        this.singer = r1;
    }

    public final void setSongCover(@Nullable String r1) {
        this.songCover = r1;
    }

    public final void setSongId(@Nullable String r1) {
        this.songId = r1;
    }

    public final void setSongName(@Nullable String r1) {
        this.songName = r1;
    }

    public final void setSongUrl(@Nullable String r1) {
        this.songUrl = r1;
    }

    @NotNull
    public String toString() {
        return "KTVPlayerInfo(songId='" + this.songId + "', songName='" + this.songName + "', singer='" + this.singer + "', lyricUrl='" + this.lyricUrl + "', songCover='" + this.songCover + "', songUrl='" + this.songUrl + "')";
    }
}
