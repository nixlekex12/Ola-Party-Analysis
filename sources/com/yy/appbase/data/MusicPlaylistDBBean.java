package com.yy.appbase.data;

import androidx.annotation.NonNull;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.p1;
import io.objectbox.annotation.Entity;
import io.objectbox.annotation.Id;
import io.objectbox.annotation.Index;
import io.objectbox.annotation.Transient;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
@Entity
public class MusicPlaylistDBBean implements b, Comparable<MusicPlaylistDBBean> {
    private long addTimestamp;

    @Transient
    private String chatThemeTag;
    private String contentUri;
    private long duration;

    @Id
    public long id;
    private boolean isFileExist;

    @Transient
    private boolean isSelected;
    private String musicName;

    @Index
    private String musicPath;
    private String musicSize;
    private String singer;

    public MusicPlaylistDBBean() {
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ boolean canDelete() {
        return a.a(this);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(@NonNull MusicPlaylistDBBean r5) {
        if ((getAddTimestamp() - r5.getAddTimestamp()) <= 0) goto L5;
        return -1;
    L5:
        return 1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull MusicPlaylistDBBean r1) {
        return compareTo2(r1);
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof MusicPlaylistDBBean) == true) goto L5;
        return false;
    L5:
        if (p1.E(this.musicName) == false) goto L7;
        return false;
    L7:
        return this.musicName.equals(((MusicPlaylistDBBean) r2).musicName);
    }

    public long getAddTimestamp() {
        return this.addTimestamp;
    }

    public String getChatThemeTag() {
        return this.chatThemeTag;
    }

    public String getContentUri() {
        return this.contentUri;
    }

    public long getDuration() {
        return this.duration;
    }

    @Override // com.yy.appbase.data.b
    public long getId() {
        return this.id;
    }

    @Override // com.yy.appbase.data.b
    public Object getIndex() {
        return this.musicPath;
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ long getLongIndex() {
        return a.b(this);
    }

    @Override // com.yy.appbase.data.b
    public /* bridge */ /* synthetic */ int getMaxStoreNum() {
        return a.c(this);
    }

    public String getMusicName() {
        return this.musicName;
    }

    public String getMusicPath() {
        String r0 = this.musicPath;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public String getMusicSize() {
        return this.musicSize;
    }

    public String getSinger() {
        return this.singer;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.id), this.musicName});
    }

    public boolean isFileExist() {
        return this.isFileExist;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setAddTimestamp(long r1) {
        this.addTimestamp = r1;
    }

    public void setChatThemeTag(String r1) {
        this.chatThemeTag = r1;
    }

    public void setContentUri(String r1) {
        this.contentUri = r1;
    }

    public void setDuration(long r1) {
        this.duration = r1;
    }

    public void setFileExist(boolean r1) {
        this.isFileExist = r1;
    }

    @Override // com.yy.appbase.data.b
    public void setId(long r1) {
        this.id = r1;
    }

    public void setMusicName(String r1) {
        this.musicName = r1;
    }

    public void setMusicPath(String r1) {
        this.musicPath = r1;
    }

    public void setMusicSize(String r1) {
        this.musicSize = r1;
    }

    public void setSelected(boolean r1) {
        this.isSelected = r1;
    }

    public void setSinger(String r1) {
        this.singer = r1;
    }

    public String toString() {
        return "[musicName=" + this.musicName + ",musicPath=" + this.musicPath + ",musicSize=" + this.musicSize + ",singer=" + this.singer + ",contentUri=" + this.contentUri + "]";
    }
}
