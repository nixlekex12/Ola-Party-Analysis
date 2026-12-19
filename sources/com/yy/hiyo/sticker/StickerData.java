package com.yy.hiyo.sticker;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public class StickerData {
    private transient androidx.lifecycle.t<Integer> downloadStatus;
    private String expendJson;
    private int id;
    private Boolean isChecked;
    private String md5;
    private String name;
    private String operationType;
    private String resourcePath;
    private String thumb;
    private String tip;
    private String url;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DownStatus {
    }

    public StickerData() {
        this.downloadStatus = new androidx.lifecycle.t();
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (getClass() != r5.getClass()) goto L19;
        StickerData r6 = (StickerData) r5;
        if (this.id == r6.id) goto L13;
    L17:
        return false;
    L13:
        if (this.md5.equals(r6.md5) == false) goto L17;
        if (this.url.equals(r6.url) == false) goto L17;
        return true;
    }

    public androidx.lifecycle.t<Integer> getDownloadStatus() {
        return this.downloadStatus;
    }

    public String getExpendJson() {
        return this.expendJson;
    }

    public int getId() {
        return this.id;
    }

    public Boolean getIsChecked() {
        return this.isChecked;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getName() {
        return this.name;
    }

    public String getOperationType() {
        return this.operationType;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public String getThumb() {
        return this.thumb;
    }

    public String getTip() {
        return this.tip;
    }

    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Integer.valueOf(this.id), this.md5, this.url});
    }

    public void setDownloadStatus(int r2) {
        this.downloadStatus.n(Integer.valueOf(r2));
    }

    public void setExpendJson(String r1) {
        this.expendJson = r1;
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setIsChecked(Boolean r1) {
        this.isChecked = r1;
    }

    public void setMd5(String r1) {
        this.md5 = r1;
    }

    public void setName(String r1) {
        this.name = r1;
    }

    public void setOperationType(String r1) {
        this.operationType = r1;
    }

    public void setResourcePath(String r1) {
        this.resourcePath = r1;
    }

    public void setThumb(String r1) {
        this.thumb = r1;
    }

    public void setTip(String r1) {
        this.tip = r1;
    }

    public void setUrl(String r1) {
        this.url = r1;
    }

    public String toString() {
        return "StickerData{id=" + this.id + ", operationType='" + this.operationType + "', name='" + this.name + "', md5='" + this.md5 + "', tip='" + this.tip + "', url='" + this.url + "', thumb='" + this.thumb + "', resourcePath='" + this.resourcePath + "', expendJson='" + this.expendJson + "', isChecked=" + this.isChecked;
    }
}
