package com.yy.hiyo.app.web.preload.config.download;

import com.yy.base.g;
import com.yy.base.utils.DontProguardClass;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class WebIncrementDownloadItem {
    public String name;
    public String oldZipMd5;
    public String patchMd5;
    public String patchUrl;
    public String zipMd5;
    public String zipUrl;

    public WebIncrementDownloadItem() {
    }

    public String toString() {
        if (g.f == false) goto L7;
        return "name:" + this.name + ",oldZipMd5:" + this.oldZipMd5 + ",zipUrl:" + this.zipUrl + ",zipMd5:" + this.zipMd5 + ",patchMd5:" + this.patchMd5 + ", patchUrl:" + this.patchUrl;
    L7:
        return super.toString();
    }
}
