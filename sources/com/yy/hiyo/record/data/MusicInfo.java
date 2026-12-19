package com.yy.hiyo.record.data;

import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.r;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.ktv.api.search.BitRateUrl;
import net.ihago.ktv.api.search.Song;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class MusicInfo implements Serializable {

    @NotNull
    public static final a Companion = null;

    @Nullable
    private String albumName;

    @Nullable
    private String artistName;
    private long audioLength;

    @Nullable
    private String audioMd5;

    @Nullable
    private String audioUrl;

    @NotNull
    private LyricClipInfo clipInfo;

    @Nullable
    private String coverImageUrl;
    private long durationInSec;
    private boolean isGetFromOutside;
    private boolean isRequested;

    @Nullable
    private String localLyric;

    @Nullable
    private String localPath;

    @Nullable
    private String lyricUrl;
    private float mBgmVolume;
    private boolean mCanRecordAudio;
    private float mVideoVolume;
    private long playState;

    @Nullable
    private String songId;

    @Nullable
    private String songName;

    @Nullable
    private String uploadBy;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final MusicInfo a(@NotNull Song r4) {
            Intrinsics.checkNotNullParameter(r4, "song");
            MusicInfo r0 = new MusicInfo();
            r0.setSongId(r4.song_id);
            r0.setSongName(r4.song_name);
            r0.setUploadBy(r4.upload_by);
            r0.setAlbumName(r4.album_name);
            r0.setArtistName(r4.artist_name);
            r0.setCoverImageUrl(r4.cover_image_url);
            Long r1 = r4.duration_in_sec;
            Intrinsics.checkNotNullExpressionValue(r1, "song.duration_in_sec");
            r0.setDurationInSec(r1.longValue());
            r0.setAudioUrl(MusicInfo.access$getSmallMusicFile(r0, r4));
            r0.setAudioMd5(r4.instrumental_md5);
            r0.setLyricUrl(r4.lyric_url);
            r0.setRequested(false);
            return r0;
        }

        @NotNull
        public final String b() {
            String r0 = com.yy.base.utils.filestorage.b.l().g("musicDownload", true, false, false, 1).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(r0, "getInstance()\n          …irType.FILE).absolutePath");
            return r0;
        }
    }

    static {
        Companion = new a(null);
    }

    public MusicInfo() {
        this.playState = 3;
        this.mBgmVolume = 1.0f;
        this.clipInfo = new LyricClipInfo();
        this.mCanRecordAudio = true;
    }

    public static final /* synthetic */ String access$getSmallMusicFile(MusicInfo r0, Song r1) {
        return r0.getSmallMusicFile(r1);
    }

    public static /* synthetic */ void getPlayState$annotations() {
    }

    private final String getSmallMusicFile(Song r4) {
        String r0 = r4.instrumental_url;
        List<BitRateUrl> r1 = r4.bitrate_url;
        if (r1 == null) goto L5;
        int r2 = r1.size();
    L6:
        if (r2 <= 0) goto L10;
        String r5 = r4.bitrate_url.get(0).url;
        if (r5 == null) goto L10;
        r0 = r5;
    L10:
        Intrinsics.checkNotNullExpressionValue(r0, "songUrl");
        return r0;
    L5:
        r2 = 0;
        goto L6
    }

    @Nullable
    public final String getAlbumName() {
        return this.albumName;
    }

    @Nullable
    public final String getArtistName() {
        return this.artistName;
    }

    public final long getAudioLength() {
        return this.audioLength;
    }

    @Nullable
    public final String getAudioMd5() {
        return this.audioMd5;
    }

    @Nullable
    public final String getAudioUrl() {
        return this.audioUrl;
    }

    @NotNull
    public final LyricClipInfo getClipInfo() {
        return this.clipInfo;
    }

    @NotNull
    public final String getClipMusicPath() {
        return Companion.b() + '/' + this.songId + "/clip_" + this.audioMd5 + '_' + this.clipInfo.hashCode() + ".mp3";
    }

    @Nullable
    public final String getCoverImageUrl() {
        return this.coverImageUrl;
    }

    @NotNull
    public final String getDownloadLocalLyricUrl() {
        return Companion.b() + '/' + this.songId + "/audioMd5.lyric";
    }

    @NotNull
    public final String getDownloadLocalUrl() {
        return Companion.b() + '/' + this.songId + '/' + this.audioMd5 + ".mp3";
    }

    public final long getDurationInSec() {
        return this.durationInSec;
    }

    @Nullable
    public final String getLocalLyric() {
        return this.localLyric;
    }

    @Nullable
    public final String getLocalPath() {
        return this.localPath;
    }

    @Nullable
    public final String getLyricUrl() {
        return this.lyricUrl;
    }

    public final float getMBgmVolume() {
        return this.mBgmVolume;
    }

    public final boolean getMCanRecordAudio() {
        return this.mCanRecordAudio;
    }

    public final float getMVideoVolume() {
        return this.mVideoVolume;
    }

    public final long getPlayState() {
        return this.playState;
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
    public final String getUploadBy() {
        return this.uploadBy;
    }

    public final boolean hasAudioUrl() {
        return !r.e(this.audioUrl);
    }

    public final boolean isGetFromOutside() {
        return this.isGetFromOutside;
    }

    public final boolean isRequested() {
        return this.isRequested;
    }

    public final void setAlbumName(@Nullable String r1) {
        this.albumName = r1;
    }

    public final void setArtistName(@Nullable String r1) {
        this.artistName = r1;
    }

    public final void setAudioLength(long r1) {
        this.audioLength = r1;
    }

    public final void setAudioMd5(@Nullable String r1) {
        this.audioMd5 = r1;
    }

    public final void setAudioUrl(@Nullable String r1) {
        this.audioUrl = r1;
    }

    public final void setClipInfo(@NotNull LyricClipInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.clipInfo = r2;
    }

    public final void setCoverImageUrl(@Nullable String r1) {
        this.coverImageUrl = r1;
    }

    public final void setDurationInSec(long r1) {
        this.durationInSec = r1;
    }

    public final void setGetFromOutside(boolean r1) {
        this.isGetFromOutside = r1;
    }

    public final void setLocalLyric(@Nullable String r1) {
        this.localLyric = r1;
    }

    public final void setLocalPath(@Nullable String r1) {
        this.localPath = r1;
    }

    public final void setLyricUrl(@Nullable String r1) {
        this.lyricUrl = r1;
    }

    public final void setMBgmVolume(float r1) {
        this.mBgmVolume = r1;
    }

    public final void setMCanRecordAudio(boolean r1) {
        this.mCanRecordAudio = r1;
    }

    public final void setMVideoVolume(float r1) {
        this.mVideoVolume = r1;
    }

    public final void setPlayState(long r1) {
        this.playState = r1;
    }

    public final void setRequested(boolean r1) {
        this.isRequested = r1;
    }

    public final void setSongId(@Nullable String r1) {
        this.songId = r1;
    }

    public final void setSongName(@Nullable String r1) {
        this.songName = r1;
    }

    public final void setUploadBy(@Nullable String r1) {
        this.uploadBy = r1;
    }
}
