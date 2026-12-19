package com.yy.hiyo.bbs.base.bean.sectioninfo;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class KtvSectionInfo extends b {

    @SerializedName("audio_url")
    @Nullable
    private String mAudioUrl;

    @Nullable
    private String mCoverThumbnail;

    @SerializedName("cover_url")
    @Nullable
    private String mCoverUrl;

    @SerializedName("lyric_url")
    @Nullable
    private String mLyricUrl;

    @SerializedName("singer")
    @Nullable
    private String mOriginSinger;

    @SerializedName("singer_avatar")
    @Nullable
    private String mSingerAvatar;

    @SerializedName("song_id")
    @Nullable
    private String mSongId;

    @SerializedName("song_name")
    @Nullable
    private String mSongName;

    @SerializedName("start_pos")
    @Nullable
    private Long mStartPos;

    @SerializedName("text")
    @Nullable
    private String mText;

    @SerializedName("type")
    @Nullable
    private Integer mType;

    @SerializedName("uid")
    @Nullable
    private Long mUid;

    @SerializedName("video_url")
    @Nullable
    private String mVideoUrl;

    public KtvSectionInfo() {
    }

    @Nullable
    public final String getMAudioUrl() {
        return this.mAudioUrl;
    }

    @Nullable
    public final String getMCoverThumbnail() {
        return this.mCoverThumbnail;
    }

    @Nullable
    public final String getMCoverUrl() {
        return this.mCoverUrl;
    }

    @Nullable
    public final String getMLyricUrl() {
        return this.mLyricUrl;
    }

    @Nullable
    public final String getMOriginSinger() {
        return this.mOriginSinger;
    }

    @Nullable
    public final String getMSingerAvatar() {
        return this.mSingerAvatar;
    }

    @Nullable
    public final String getMSongId() {
        return this.mSongId;
    }

    @Nullable
    public final String getMSongName() {
        return this.mSongName;
    }

    @Nullable
    public final Long getMStartPos() {
        return this.mStartPos;
    }

    @Nullable
    public final String getMText() {
        return this.mText;
    }

    @Nullable
    public final Integer getMType() {
        return this.mType;
    }

    @Nullable
    public final Long getMUid() {
        return this.mUid;
    }

    @Nullable
    public final String getMVideoUrl() {
        return this.mVideoUrl;
    }

    public final void setMAudioUrl(@Nullable String r1) {
        this.mAudioUrl = r1;
    }

    public final void setMCoverThumbnail(@Nullable String r1) {
        this.mCoverThumbnail = r1;
    }

    public final void setMCoverUrl(@Nullable String r1) {
        this.mCoverUrl = r1;
    }

    public final void setMLyricUrl(@Nullable String r1) {
        this.mLyricUrl = r1;
    }

    public final void setMOriginSinger(@Nullable String r1) {
        this.mOriginSinger = r1;
    }

    public final void setMSingerAvatar(@Nullable String r1) {
        this.mSingerAvatar = r1;
    }

    public final void setMSongId(@Nullable String r1) {
        this.mSongId = r1;
    }

    public final void setMSongName(@Nullable String r1) {
        this.mSongName = r1;
    }

    public final void setMStartPos(@Nullable Long r1) {
        this.mStartPos = r1;
    }

    public final void setMText(@Nullable String r1) {
        this.mText = r1;
    }

    public final void setMType(@Nullable Integer r1) {
        this.mType = r1;
    }

    public final void setMUid(@Nullable Long r1) {
        this.mUid = r1;
    }

    public final void setMVideoUrl(@Nullable String r1) {
        this.mVideoUrl = r1;
    }
}
