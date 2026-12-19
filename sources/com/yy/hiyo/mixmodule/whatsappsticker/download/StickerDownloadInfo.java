package com.yy.hiyo.mixmodule.whatsappsticker.download;

import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public class StickerDownloadInfo {
    public boolean headIcon;
    public String name;
    public String url;

    public StickerDownloadInfo(String r1, String r2, boolean r3) {
        this.name = r1;
        this.url = r2;
        this.headIcon = r3;
    }

    public String toString() {
        return "StickerDownloadInfo{name='" + this.name + "', url='" + this.url + "', headIcon=" + this.headIcon + '}';
    }
}
