package com.yy.hiyo.camera.audio;

import android.text.TextUtils;
import com.yy.base.utils.DontProguardClass;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class Music implements Serializable {
    private static final long serialVersionUID = 536871008;
    private String album;
    private long albumId;
    private String artist;
    private String coverPath;

    @NotNull
    private long duration;
    private String fileName;
    private long fileSize;
    private Long id;

    @NotNull
    private String path;
    private long songId;
    private String title;

    @NotNull
    private int type;

    public Music() {
    }

    public Music(Long r4, int r5, long r6, String r8, String r9, String r10, long r11, String r13, long r14, @NotNull String r16, String r17, long r18) {
        this.id = r4;
        this.type = r5;
        this.songId = r6;
        this.title = r8;
        this.artist = r9;
        this.album = r10;
        this.albumId = r11;
        this.coverPath = r13;
        this.duration = r14;
        this.path = r16;
        this.fileName = r17;
        this.fileSize = r18;
    }

    public boolean equals(Object r8) {
        if ((r8 instanceof Music) == true) goto L5;
        return false;
    L5:
        Music r9 = (Music) r8;
        long r2 = r9.songId;
        if (r2 <= 0) goto L11;
        if (r2 != this.songId) goto L11;
        return true;
    L11:
        if (TextUtils.equals(r9.title, this.title) == true) goto L13;
    L19:
        return false;
    L13:
        if (TextUtils.equals(r9.artist, this.artist) == false) goto L19;
        if (TextUtils.equals(r9.album, this.album) == false) goto L19;
        if (r9.duration != this.duration) goto L19;
        return true;
    }

    public String getAlbum() {
        return this.album;
    }

    public long getAlbumId() {
        return this.albumId;
    }

    public String getArtist() {
        return this.artist;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getFileName() {
        return this.fileName;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public Long getId() {
        return this.id;
    }

    public String getPath() {
        return this.path;
    }

    public long getSongId() {
        return this.songId;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setAlbum(String r1) {
        this.album = r1;
    }

    public void setAlbumId(long r1) {
        this.albumId = r1;
    }

    public void setArtist(String r1) {
        this.artist = r1;
    }

    public void setCoverPath(String r1) {
        this.coverPath = r1;
    }

    public void setDuration(long r1) {
        this.duration = r1;
    }

    public void setFileName(String r1) {
        this.fileName = r1;
    }

    public void setFileSize(long r1) {
        this.fileSize = r1;
    }

    public void setId(Long r1) {
        this.id = r1;
    }

    public void setPath(String r1) {
        this.path = r1;
    }

    public void setSongId(long r1) {
        this.songId = r1;
    }

    public void setTitle(String r1) {
        this.title = r1;
    }

    public void setType(int r1) {
        this.type = r1;
    }
}
