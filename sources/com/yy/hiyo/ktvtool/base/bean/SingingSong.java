package com.yy.hiyo.ktvtool.base.bean;

import com.yy.base.event.kvo.KvoFieldAnnotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class SingingSong extends com.yy.base.event.kvo.e {

    @NotNull
    public static final a Companion = null;

    @KvoFieldAnnotation(name = "kvo_clicked_song_res_id")
    @NotNull
    private String clickedSongResId;

    @KvoFieldAnnotation(name = "kvo_cur_singer")
    private long curSinger;

    @KvoFieldAnnotation(name = "kvo_download_progress")
    private long downloadProgress;

    @KvoFieldAnnotation(name = "kvo_download_progress_total")
    private long downloadProgressTotal;
    private boolean isMuted;

    @KvoFieldAnnotation(name = "kvo_lyric_path")
    @NotNull
    private String lyricPath;

    @KvoFieldAnnotation(name = "kvo_rhythm_path")
    @NotNull
    private String rhythmPath;

    @KvoFieldAnnotation(name = "kvo_lyric_progress")
    private int singProgress;

    @KvoFieldAnnotation(name = "kvo_lyric_progress_total")
    private int singProgressTotal;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
    }

    public SingingSong() {
        this.clickedSongResId = "";
        this.lyricPath = "";
        this.rhythmPath = "";
    }

    @NotNull
    public final String getClickedSongResId() {
        return this.clickedSongResId;
    }

    public final long getCurSinger() {
        return this.curSinger;
    }

    public final long getDownloadProgress() {
        return this.downloadProgress;
    }

    public final long getDownloadProgressTotal() {
        return this.downloadProgressTotal;
    }

    @NotNull
    public final String getLyricPath() {
        return this.lyricPath;
    }

    @NotNull
    public final String getRhythmPath() {
        return this.rhythmPath;
    }

    public final int getSingProgress() {
        return this.singProgress;
    }

    public final int getSingProgressTotal() {
        return this.singProgressTotal;
    }

    public final boolean isMuted() {
        return this.isMuted;
    }

    public final boolean isSinger() {
        if (this.curSinger != com.yy.appbase.account.b.n()) goto L5;
        return true;
    L5:
        return false;
    }

    public final void reset() {
        setClickedSongResId("");
        setLyricPath("");
        setRhythmPath("");
        notifyKvoEvent("kvo_lyric_path");
        setDownloadProgress(0);
        setDownloadProgressTotal(0);
        notifyKvoEvent("kvo_download_progress");
        setSingProgress(0);
        setSingProgressTotal(0);
    }

    public final void setClickedSongResId(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_clicked_song_res_id", r2);
    }

    public final void setCurSinger(long r1) {
        setValue("kvo_cur_singer", Long.valueOf(r1));
    }

    public final void setDownloadProgress(long r1) {
        setValue("kvo_download_progress", Long.valueOf(r1));
    }

    public final void setDownloadProgressTotal(long r1) {
        setValue("kvo_download_progress_total", Long.valueOf(r1));
    }

    public final void setLyricPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_lyric_path", r2);
    }

    public final void setMuted(boolean r1) {
        this.isMuted = r1;
    }

    public final void setRhythmPath(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "value");
        setValue("kvo_rhythm_path", r2);
    }

    public final void setSingProgress(int r2) {
        setValue("kvo_lyric_progress", Integer.valueOf(r2));
    }

    public final void setSingProgressTotal(int r2) {
        setValue("kvo_lyric_progress_total", Integer.valueOf(r2));
    }
}
